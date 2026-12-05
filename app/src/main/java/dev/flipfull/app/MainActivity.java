package dev.flipfull.app;

import android.app.Activity;
import android.content.*;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.content.res.ColorStateList;
import android.view.Gravity;
import android.view.WindowInsets;
import android.os.*;
import android.view.View;
import android.widget.*;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import rikka.shizuku.Shizuku;

public final class MainActivity extends Activity {
    private static final int PERMISSION_CODE = 17;
    private final Handler ui = new Handler(Looper.getMainLooper());
    private final ExecutorService jobs = Executors.newSingleThreadExecutor();
    private IFullscreenService service;
    private Shizuku.UserServiceArgs args;
    private boolean attached, connecting, busy;
    private static final int PAPER=0xfff2f5ee, INK=0xff18382f, SUB=0xff526760,
        DARK=0xff173e34, WHITE=0xfffafff6, ACCENT=0xffc9edaf, LINE=0xffd9e4d7;
    private TextView workStatus, shizukuBadge, eventBadge, modeBadge;
    private boolean isOn;
    private Button action, toggle, events;
    private final Shizuku.OnBinderReceivedListener received = () -> ui.post(this::connectAuthorized);
    private final Shizuku.OnBinderDeadListener dead = () -> ui.post(() -> { service=null; connecting=false; attached=false; paint("Shizuku 已断开"); });
    private final Shizuku.OnRequestPermissionResultListener permission = (request, result) -> {
        if(request == PERMISSION_CODE) ui.post(() -> {
            if(result == PackageManager.PERMISSION_GRANTED) connectAuthorized(); else paint("未授权，不会修改任何设置");
        });
    };
    private final ServiceConnection connection = new ServiceConnection() {
        @Override public void onServiceConnected(ComponentName name, IBinder binder) {
            ui.post(() -> { connecting=false; service=IFullscreenService.Stub.asInterface(binder); publish(); });
        }
        @Override public void onServiceDisconnected(ComponentName name) {
            ui.post(() -> { connecting=false; attached=false; service=null; paint("后台服务已断开"); });
        }
    };

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        args = new Shizuku.UserServiceArgs(new ComponentName(this, FullscreenService.class))
            .processNameSuffix("flipfull").tag("flipfull").daemon(true).version(BuildConfig.VERSION_CODE);
        ScrollView scroll=new ScrollView(this);
        scroll.setFillViewport(true);
        scroll.setBackgroundColor(PAPER);
        scroll.setOnApplyWindowInsetsListener((v,wi)->{
            android.graphics.Insets bars=wi.getInsets(WindowInsets.Type.systemBars()|WindowInsets.Type.displayCutout());
            v.setPadding(bars.left,bars.top,bars.right,bars.bottom);
            return WindowInsets.CONSUMED;
        });
        LinearLayout page=column(); page.setPadding(dp(20),dp(18),dp(20),dp(24));
        scroll.addView(page); setContentView(scroll);
        scroll.requestApplyInsets();

        LinearLayout hero=column(); hero.setPadding(dp(20),dp(18),dp(20),dp(20));
        hero.setBackground(bg(DARK,26,0)); addTo(page,hero,0,-2);
        LinearLayout brand=new LinearLayout(this); brand.setGravity(Gravity.CENTER_VERTICAL); addTo(hero,brand,0,-2);
        ImageView icon=new ImageView(this); icon.setImageResource(R.drawable.flip_icon); icon.setImportantForAccessibility(View.IMPORTANT_FOR_ACCESSIBILITY_NO);
        brand.addView(icon,new LinearLayout.LayoutParams(dp(58),dp(58)));
        LinearLayout wordmark=column();
        LinearLayout.LayoutParams wp=new LinearLayout.LayoutParams(0,-2,1f); wp.leftMargin=dp(12); brand.addView(wordmark,wp);
        addTo(wordmark,label("FlipFull",30,WHITE,true),0,-2);
        addTo(wordmark,label("Galaxy Z Flip  ·  事件版",13,ACCENT,false),2,-2);
        addTo(hero,label("外屏自动全屏",23,WHITE,true),12,-2);
        addTo(hero,label("只在打开应用时触发，不定时检查。",14,0xffdae8d8,false),5,-2);

        LinearLayout setup=card(); addTo(page,setup,14,-2);
        addTo(setup,label("连接与权限",17,INK,true),0,-2);
        shizukuBadge=row(setup,"Shizuku",9); eventBadge=row(setup,"窗口监听",7);
        action=button("连接 / 授权 Shizuku",false); addTo(setup,action,9,48);
        events=button("开启窗口监听",false); addTo(setup,events,7,48);
        events.setOnClickListener(v -> startActivity(new Intent(android.provider.Settings.ACTION_ACCESSIBILITY_SETTINGS)));

        LinearLayout controls=card(); addTo(page,controls,12,-2);
        modeBadge=row(controls,"自动全屏",0);
        workStatus=label("等待 Shizuku…",14,SUB,false); workStatus.setTextIsSelectable(true);
        workStatus.setAccessibilityLiveRegion(View.ACCESSIBILITY_LIVE_REGION_POLITE);
        addTo(controls,workStatus,6,-2);
        toggle=button("开启自动全屏",true); addTo(controls,toggle,11,52);
        addTo(page,label("只接收窗口变化通知，不读页面内容。不匹配的固件不会启用。",13,SUB,false),15,-2);
        addTo(page,label(Build.MODEL+"  ·  v"+BuildConfig.VERSION_NAME,12,SUB,false),8,-2);
        action.setOnClickListener(v -> requestOrConnect());
        toggle.setOnClickListener(v -> {
            IFullscreenService remote=service;
            if(remote!=null && !busy) {
                boolean on=!isOn;
                busy=true; toggle.setEnabled(false);
                if(on) workStatus.setText("正在核验固件…");
                jobs.execute(() -> {
                    String s;
                    try { s=remote.setEnabled(on); } catch(Exception e) { s="后台服务不可用"; }
                    final String result=s;
                    ui.post(() -> { busy=false; if(service==remote) paint(result); });
                });
            }
        });
        Shizuku.addBinderReceivedListenerSticky(received);
        Shizuku.addBinderDeadListener(dead);
        Shizuku.addRequestPermissionResultListener(permission);
        paint("等待 Shizuku…");
    }

    @Override protected void onResume(){ super.onResume(); if(service!=null) publish(); }
    @Override protected void onDestroy(){
        ui.removeCallbacksAndMessages(null);
        Shizuku.removeBinderReceivedListener(received); Shizuku.removeBinderDeadListener(dead);
        Shizuku.removeRequestPermissionResultListener(permission);
        if(attached && Shizuku.pingBinder()) try{Shizuku.unbindUserService(args,connection,false);}catch(RuntimeException ignored){}
        jobs.shutdownNow(); super.onDestroy();
    }

    private void requestOrConnect() {
        try {
            if(!Shizuku.pingBinder()) { paint("先打开 Shizuku，启动无线调试服务"); return; }
            if(Shizuku.checkSelfPermission()!=PackageManager.PERMISSION_GRANTED) {
                if(Shizuku.shouldShowRequestPermissionRationale()) { paint("请在 Shizuku 的授权管理中允许 FlipFull"); return; }
                Shizuku.requestPermission(PERMISSION_CODE);
            }
            else connectAuthorized();
        } catch(RuntimeException e) { paint("暂时无法连接 Shizuku"); }
    }
    private void connectAuthorized() {
        if(service!=null || connecting) return;
        try {
            if(!Shizuku.pingBinder()) return;
            if(Shizuku.checkSelfPermission()!=PackageManager.PERMISSION_GRANTED) { paint("等待 Shizuku 授权"); return; }
            connecting=true; attached=true;
            Shizuku.bindUserService(args,connection);
            paint("正在连接后台服务…");
            ui.postDelayed(() -> { if(connecting && service==null) {connecting=false; paint("连接超时，可点击重新连接");} },8000);
        } catch(RuntimeException e){ connecting=false; attached=false; paint("连接失败，未改动设置"); }
    }
    private void publish() {
        IFullscreenService remote=service;
        if(remote==null || busy || jobs.isShutdown()) return;
        busy=true;
        jobs.execute(() -> {
            String s;
            try { s=remote.status(); } catch(Exception e) { s="后台服务不可用"; }
            final String result=s; ui.post(() -> { busy=false; if(service==remote) paint(result); });
        });
    }
    private void paint(String state) {
        boolean shizuku=Shizuku.pingBinder();
        boolean hasEvents=hasWindowListener();
        boolean on=state.startsWith("正在核验")||state.startsWith("运行中");
        isOn=on;
        badge(shizukuBadge,service!=null?"已连接":shizuku?"待授权 / 连接":"未启动",service!=null);
        badge(eventBadge,hasEvents?"已启用":"未开启",hasEvents);
        badge(modeBadge,on&&hasEvents?"已开启":"未开启",on&&hasEvents);
        workStatus.setText(on&&!hasEvents?"窗口监听已关闭，当前不会触发。":state);
        action.setVisibility(service==null?View.VISIBLE:View.GONE);
        events.setVisibility(hasEvents?View.GONE:View.VISIBLE);
        toggle.setText(on?"关闭自动全屏":BuildConfig.VERIFIED_FRAMEWORK_SHA256.isEmpty()?"检查固件":"开启自动全屏");
        toggle.setEnabled(service!=null && !busy && (on || hasEvents));
        toggle.setAlpha(toggle.isEnabled()?1f:0.55f);
    }
    private boolean hasWindowListener() {
        android.view.accessibility.AccessibilityManager manager = getSystemService(android.view.accessibility.AccessibilityManager.class);
        if (manager==null) return false;
        for (android.accessibilityservice.AccessibilityServiceInfo info : manager.getEnabledAccessibilityServiceList(android.accessibilityservice.AccessibilityServiceInfo.FEEDBACK_ALL_MASK)) {
            android.content.pm.ServiceInfo svc=info.getResolveInfo().serviceInfo;
            if (getPackageName().equals(svc.packageName) && CoverEventService.class.getName().equals(svc.name)) return true;
        }
        return false;
    }
    private int dp(int n){ return Math.round(n*getResources().getDisplayMetrics().density); }
    private LinearLayout column(){ LinearLayout l=new LinearLayout(this); l.setOrientation(LinearLayout.VERTICAL); return l; }
    private LinearLayout card(){ LinearLayout l=column(); l.setPadding(dp(16),dp(13),dp(16),dp(13)); l.setBackground(bg(WHITE,20,LINE)); return l; }
    private GradientDrawable bg(int color,int radius,int border){
        GradientDrawable d=new GradientDrawable(); d.setColor(color); d.setCornerRadius(dp(radius)); if(border!=0)d.setStroke(dp(1),border); return d;
    }
    private TextView label(String value,int sp,int color,boolean heavy){
        TextView v=new TextView(this); v.setText(value); v.setTextColor(color); v.setTextSize(sp);
        v.setTypeface(Typeface.create(heavy?"sans-serif-medium":"sans-serif",Typeface.NORMAL)); return v;
    }
    private void addTo(LinearLayout parent, View v, int top, int height){
        LinearLayout.LayoutParams p=new LinearLayout.LayoutParams(-1,height<0?height:dp(height));
        p.topMargin=dp(top); parent.addView(v,p);
    }
    private TextView row(LinearLayout parent,String key,int top) {
        LinearLayout line=new LinearLayout(this); line.setGravity(Gravity.CENTER_VERTICAL);
        TextView l=label(key,16,INK,true); line.addView(l,new LinearLayout.LayoutParams(0,-2,1f));
        TextView v=label("",13,SUB,false); v.setPadding(dp(11),dp(4),dp(11),dp(4));
        line.addView(v,new LinearLayout.LayoutParams(-2,-2)); addTo(parent,line,top,-2); return v;
    }
    private void badge(TextView v,String state,boolean good){
        v.setText(state); v.setTextColor(good?DARK:SUB); v.setBackground(bg(good?0xffe0f1d5:0xffebf0e9,14,0));
    }
    private Button button(String text,boolean main){
        Button b=new Button(this); b.setText(text); b.setTextSize(15); b.setAllCaps(false);
        b.setTextColor(main?WHITE:DARK); b.setPadding(dp(12),0,dp(12),0); b.setStateListAnimator(null);
        b.setBackground(new android.graphics.drawable.RippleDrawable(ColorStateList.valueOf(main?0x2effffff:0x20365443), bg(main?DARK:0xffe6efe1,15,0), null));
        return b;
    }
}
