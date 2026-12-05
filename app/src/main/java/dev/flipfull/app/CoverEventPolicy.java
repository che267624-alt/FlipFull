package dev.flipfull.app;

final class CoverEventPolicy {
    private static final java.util.regex.Pattern PACKAGE =
        java.util.regex.Pattern.compile("[A-Za-z][A-Za-z0-9_]*(?:\\.[A-Za-z0-9_]+)+");
    static boolean eligible(String app) {
        return app!=null && app.length()<=220 && PACKAGE.matcher(app).matches()
            && !app.startsWith("com.android.") && !app.equals("com.sec.android.app.launcher")
            && !app.startsWith("com.samsung.android.app.cover") && !app.equals("com.samsung.android.app.aodservice")
            && !app.equals("com.samsung.android.app.launcher") && !app.equals("com.samsung.android.app.multistar")
            && !app.equals("com.samsung.android.honeyboard") && !app.equals("dev.flipfull.app");
    }
    static boolean eligibleForCover(boolean lit, String eventApp, String actualApp) {
        return lit && eligible(eventApp) && eventApp.equals(actualApp);
    }
    static boolean launcher(String pkg, String cls) {
        return pkg.startsWith("com.samsung.android.app.cover") ||
            pkg.equals("com.sec.android.app.launcher") || pkg.equals("com.samsung.android.app.launcher") ||
            (pkg.equals("com.android.systemui") &&
             (cls.toLowerCase(java.util.Locale.ROOT).contains("coverlauncher") ||
              cls.toLowerCase(java.util.Locale.ROOT).contains("coverhome")));
    }
    static final class LaunchGate {
        private String foreground = "";
        boolean enter(String app) {
            if(!eligible(app) || foreground.equals(app)) return false;
            foreground=app;
            return true;
        }
        boolean current(String app) { return foreground.equals(app); }
        void reset() { foreground=""; }
    }
    private CoverEventPolicy(){}
}
