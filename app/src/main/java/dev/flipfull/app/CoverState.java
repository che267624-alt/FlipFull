package dev.flipfull.app;
import java.util.regex.*;
final class CoverState {
    private static final Pattern DISPLAY = Pattern.compile("(?m)^\\s*Display:\\s*mDisplayId=(\\d+)\\b");
    private static final Pattern FOCUS = Pattern.compile("(?m)^\\s*mCurrentFocus=Window\\{[^\\n]*?\\b([a-zA-Z][a-zA-Z0-9_]*(?:\\.[a-zA-Z0-9_]+)+)/");
    private static final Pattern ON = Pattern.compile("(?m)^\\s*Display id 1:.*\\bstate ON\\b");
    static String focusedApp(String text) {
        Matcher m = DISPLAY.matcher(text);
        while (m.find()) {
            if (!m.group(1).equals("1")) continue;
            int start = m.end(), end = m.find() ? m.start() : text.length();
            Matcher f = FOCUS.matcher(text.substring(start, end));
            if (!f.find()) return "";
            String p = f.group(1);
            return p.equals("com.android.systemui") || p.startsWith("com.android.") ||
                p.equals("com.sec.android.app.launcher") || p.startsWith("com.samsung.android.app.cover") ||
                p.equals("com.samsung.android.app.launcher") || p.equals("com.samsung.android.app.aodservice") ||
                p.equals("com.samsung.android.app.multistar") || p.equals("com.samsung.android.honeyboard") ||
                p.equals("dev.flipfull.app") ? "" : p;
        }
        return "";
    }
    static boolean coverOn(String text) { return ON.matcher(text).find(); }
    static boolean shouldApply(String mode) { return "landscape".equals(mode.trim()); }
}
