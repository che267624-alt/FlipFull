package dev.flipfull.app;

import android.os.Build;
import android.os.Process;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.*;

public final class FullscreenService extends IFullscreenService.Stub {
    private static final String KEY = "cover_launcher_app_compat_mode";
    private static final Pattern SHA = Pattern.compile("^([0-9a-f]{64})\\s");
    private final ExecutorService worker = Executors.newSingleThreadExecutor();
    private final ExecutorService focusReads = Executors.newSingleThreadExecutor();
    private final AtomicInteger generation = new AtomicInteger();
    private final java.util.concurrent.atomic.AtomicBoolean draining = new java.util.concurrent.atomic.AtomicBoolean();
    private final java.util.concurrent.atomic.AtomicReference<String> pending = new java.util.concurrent.atomic.AtomicReference<>();
    private volatile boolean enabled, validated;
    private int attempts;
    private volatile String status = "已连接，未开启";
    private volatile String observedHash = "";
    private final java.util.Set<java.lang.Process> runningCommands = ConcurrentHashMap.newKeySet();

    public FullscreenService() { }

    @Override public String status() { return status; }

    @Override public synchronized String setEnabled(boolean on) {
        if (on == enabled) return status;
        int request = generation.incrementAndGet();
        enabled = on;
        validated = false;
        pending.set(null);
        attempts = 0;
        if (!on) {
            for (java.lang.Process p : runningCommands) p.destroyForcibly();
            return status = "已关闭";
        }
        status = "正在核验固件…";
        // The activity invokes this on its executor. Return the final outcome
        // instead of making the UI poll for completion.
        validate(request);
        return status;
    }

    private void validate(int request) {
        try {
            if (Process.myUid() != 2000) throw new IOException("仅支持 Shizuku 无线调试模式，不使用 Root。");
            if (!VerifiedBuild.supportedDevice(Build.MANUFACTURER, Build.MODEL)) throw new IOException("未验证此机型：" + Build.MODEL);
            Matcher hit = SHA.matcher(run(request, "/system/bin/sha256sum", "/system/framework/services.jar"));
            if (!hit.find()) throw new IOException("未能读取系统框架校验值。");
            observedHash = hit.group(1);
            if (!VerifiedBuild.matches(BuildConfig.VERIFIED_FRAMEWORK_SHA256, observedHash)) {
                throw new IOException("此固件未列入已验证清单，未改动任何设置。\n固件校验值：" + observedHash);
            }
            synchronized (this) {
                if (active(request)) {
                    validated = true;
                    status = "运行中 · 等待外屏窗口事件 · 不轮询";
                }
            }
        } catch (Exception e) {
            synchronized (this) {
                if (active(request)) {
                    enabled = false;
                    status = "已停止：" + (e.getMessage() == null ? "操作中断" : e.getMessage());
                }
            }
        }
    }

    @Override public void windowChanged(String app) {
        if (!enabled || !validated || !CoverEventPolicy.eligible(app)) return;
        pending.set(app);
        scheduleDrain();
    }

    private void scheduleDrain() {
        if (enabled && validated && draining.compareAndSet(false,true)) worker.execute(this::drainEvents);
    }

    private void drainEvents() {
        int request = generation.get();
        try {
            String app;
            while (active(request) && validated && (app=pending.getAndSet(null))!=null) handleWindow(request, app);
        } catch (Exception e) {
            synchronized(this) {
                if (active(request)) {
                    enabled=false; validated=false; pending.set(null);
                    status="已停止：" + (e.getMessage()==null?"窗口处理异常":e.getMessage());
                }
            }
        } finally {
            draining.set(false);
            if (pending.get()!=null) scheduleDrain();
        }
    }

    private void handleWindow(int request, String app) throws Exception {
        if(pending.get()!=null || !active(request)) return;
        final long started=android.os.SystemClock.elapsedRealtime();
        Future<String> focus=focusReads.submit(() -> CoverState.focusedApp(
            run(request,"/system/bin/dumpsys","window","displays")));
        try {
            boolean lit=CoverState.coverOn(run(request,"/system/bin/cmd","display","get-displays"));
            if(!lit || !CoverEventPolicy.eligibleForCover(true,app,focus.get(3500,TimeUnit.MILLISECONDS))) return;
        } finally {
            if(!focus.isDone()) focus.cancel(true);
        }
        if (CoverState.shouldApply(run(request,"/system/bin/settings","get","system",KEY))
                && CoverState.coverOn(run(request,"/system/bin/cmd","display","get-displays"))) {
            if (pending.get()!=null) return;
            WindowReply.Kind result=apply(request);
            attempts++;
            publish(request,"运行中 · 已处理 " + attempts + " 次\n最近一次处理：" +
                (android.os.SystemClock.elapsedRealtime()-started) + " ms（不含系统绘制）"
                + (result==WindowReply.Kind.EMPTY?"。系统未返回内容。":""));
        }
    }

    private synchronized WindowReply.Kind apply(int request) throws Exception {
        if (!active(request)) throw new InterruptedIOException("已停止");
        run(request,"/system/bin/settings","put","system",KEY,"fullscreen");
        try {
            String response = run(request,"/system/bin/service","call","activity_task","29");
            WindowReply.Kind kind = WindowReply.classify(response);
            if (kind == WindowReply.Kind.REJECTED) {
                String summary = response.trim().replaceAll("\\s+", " ");
                if (summary.length() > 90) summary = summary.substring(0,90);
                throw new IOException("窗口服务返回异常：" + (summary.isEmpty() ? "无输出" : summary));
            }
            if (kind == WindowReply.Kind.EMPTY &&
                !run(request,"/system/bin/settings","get","system",KEY).trim().equals("fullscreen")) {
                throw new IOException("窗口服务未回报结果，且外屏设置未保留。");
            }
            return kind;
        } catch (Exception failure) {
            try {
                if (run(request,"/system/bin/settings","get","system",KEY).trim().equals("fullscreen")) {
                    run(request,"/system/bin/settings","put","system",KEY,"landscape");
                }
            } catch (Exception ignored) { throw new IOException("窗口服务返回异常，未能确认恢复原显示比例。"); }
            throw failure;
        }
    }

    private boolean active(int request) { return enabled && generation.get() == request; }
    private synchronized void publish(int request, String value) { if (active(request)) status = value; }

    private String run(int request, String... command) throws Exception {
        if (!active(request)) throw new InterruptedIOException("已停止");
        java.lang.Process p = new ProcessBuilder(command).redirectErrorStream(true).start();
        runningCommands.add(p);
        if (!active(request)) { p.destroyForcibly(); runningCommands.remove(p); throw new InterruptedIOException("已停止"); }
        FutureTask<String> read = new FutureTask<>(() -> {
            try (InputStream in=p.getInputStream(); ByteArrayOutputStream out=new ByteArrayOutputStream()) {
                byte[] bytes=new byte[4096]; int n;
                while ((n=in.read(bytes))!=-1) {
                    if (out.size()+n>1_048_576) throw new IOException("系统返回超出上限");
                    out.write(bytes,0,n);
                }
                return out.toString(StandardCharsets.UTF_8.name());
            }
        });
        Thread reader=new Thread(read,"flip-output");
        reader.setDaemon(true); reader.start();
        try {
            if (!p.waitFor(2,TimeUnit.SECONDS)) throw new IOException("系统操作超时");
            String out=read.get(1,TimeUnit.SECONDS);
            if (p.exitValue()!=0) throw new IOException("系统操作被拒绝：" + command[0]);
            return out;
        } finally { if (p.isAlive()) p.destroyForcibly(); runningCommands.remove(p); }
    }

    @Override public void destroy() {
        setEnabled(false);
        worker.shutdownNow();
        focusReads.shutdownNow();
        System.exit(0);
    }
}
