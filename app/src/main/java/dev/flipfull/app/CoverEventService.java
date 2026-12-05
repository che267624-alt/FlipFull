package dev.flipfull.app;

import android.accessibilityservice.AccessibilityService;
import android.content.ComponentName;
import android.content.ServiceConnection;
import android.content.pm.PackageManager;
import android.hardware.display.DisplayManager;
import android.os.IBinder;
import android.os.Handler;
import android.os.Looper;
import android.view.Display;
import android.view.accessibility.AccessibilityEvent;
import rikka.shizuku.Shizuku;

public final class CoverEventService extends AccessibilityService {
    private IFullscreenService remote;
    private Shizuku.UserServiceArgs args;
    private boolean bound;
    private final CoverEventPolicy.LaunchGate launches = new CoverEventPolicy.LaunchGate();
    private final Handler ui = new Handler(Looper.getMainLooper());
    private Runnable dispatch;
    private DisplayManager displays;
    private final DisplayManager.DisplayListener displayChanges=new DisplayManager.DisplayListener() {
        @Override public void onDisplayAdded(int id) { if(id==1) reset(); }
        @Override public void onDisplayRemoved(int id) { if(id==1) reset(); }
        @Override public void onDisplayChanged(int id) {
            if(id==1 && displays!=null) {
                Display d=displays.getDisplay(1);
                if(d==null || d.getState()!=Display.STATE_ON) reset();
            }
        }
    };
    private void reset() {
        launches.reset();
        if(dispatch!=null) ui.removeCallbacks(dispatch);
    }
    private final Shizuku.OnBinderReceivedListener binderReceived = this::connect;
    private final Shizuku.OnBinderDeadListener binderDead = () -> { remote=null; bound=false; };
    private final Shizuku.OnRequestPermissionResultListener permission = (request,result) -> {
        if(result==PackageManager.PERMISSION_GRANTED) connect();
    };
    private final ServiceConnection listener = new ServiceConnection() {
        @Override public void onServiceConnected(ComponentName n, IBinder b) { remote=IFullscreenService.Stub.asInterface(b); }
        @Override public void onServiceDisconnected(ComponentName n) { remote=null; bound=false; }
    };
    @Override protected void onServiceConnected() {
        args = new Shizuku.UserServiceArgs(new ComponentName(this,FullscreenService.class))
            .processNameSuffix("flipfull").tag("flipfull").daemon(true).version(BuildConfig.VERSION_CODE);
        displays=getSystemService(DisplayManager.class);
        if(displays!=null) displays.registerDisplayListener(displayChanges,ui);
        Shizuku.addBinderReceivedListenerSticky(binderReceived);
        Shizuku.addBinderDeadListener(binderDead);
        Shizuku.addRequestPermissionResultListener(permission);
        connect();
    }
    private void connect() {
        if(bound || args==null) return;
        try {
            if(!Shizuku.pingBinder() || Shizuku.checkSelfPermission()!=PackageManager.PERMISSION_GRANTED) return;
            bound=true; Shizuku.bindUserService(args,listener);
        } catch(RuntimeException e){ bound=false; }
    }
    @Override public void onAccessibilityEvent(AccessibilityEvent e) {
        if(e.getEventType()!=AccessibilityEvent.TYPE_WINDOW_STATE_CHANGED || e.getPackageName()==null) return;
        String pkg=e.getPackageName().toString();
        String cls=e.getClassName()==null?"":e.getClassName().toString();
        if(CoverEventPolicy.launcher(pkg,cls)) { reset(); return; }
        if(!CoverEventPolicy.eligible(pkg) || launches.current(pkg)) return;
        if(e.getContentChangeTypes()!=0) return; // Pane updates are not app launches.
        Display cover=displays==null?null:displays.getDisplay(1);
        Display inner=displays==null?null:displays.getDisplay(Display.DEFAULT_DISPLAY);
        if(cover!=null && (cover.getState()==Display.STATE_OFF || cover.getState()==Display.STATE_DOZE ||
                cover.getState()==Display.STATE_DOZE_SUSPEND)) return;
        if(cover==null && inner!=null && inner.getState()==Display.STATE_ON) return;
        if(remote==null){ connect(); return; }
        if(!launches.enter(pkg)) return;
        if(dispatch!=null) ui.removeCallbacks(dispatch);
        // One event, one attempt. This pause lets Samsung settle the new window.
        dispatch=() -> {
            if(remote==null || !launches.current(pkg)) return;
            try { remote.windowChanged(pkg); }
            catch(android.os.RemoteException e1){ remote=null; bound=false; reset(); }
        };
        ui.postDelayed(dispatch,40L);
    }
    @Override public void onInterrupt() {}
    @Override public void onDestroy() {
        reset();
        if(displays!=null) displays.unregisterDisplayListener(displayChanges);
        Shizuku.removeBinderReceivedListener(binderReceived);
        Shizuku.removeBinderDeadListener(binderDead);
        Shizuku.removeRequestPermissionResultListener(permission);
        if(bound && args!=null && Shizuku.pingBinder()) try{Shizuku.unbindUserService(args,listener,false);}catch(RuntimeException ignored){}
        super.onDestroy();
    }
}
