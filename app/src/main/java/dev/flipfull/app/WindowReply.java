package dev.flipfull.app;

import java.util.regex.*;

final class WindowReply {
    enum Kind { OK, EMPTY, REJECTED }
    private static final Pattern HEADER = Pattern.compile("^Result:\\s*Parcel\\((.*)\\)\\s*$", Pattern.DOTALL);
    private static final Pattern FIRST_WORD = Pattern.compile("^(?:(?:0x)?00000000\\s*:\\s*)?(?:0x)?([0-9a-fA-F]{8})(?:\\b|$)");
    static Kind classify(String value) {
        Matcher header=HEADER.matcher(value.trim());
        if(!header.matches()) return Kind.REJECTED;
        String payload=header.group(1).trim();
        if(payload.isEmpty() || payload.equalsIgnoreCase("NULL") || payload.equalsIgnoreCase("empty")) return Kind.EMPTY;
        Matcher first=FIRST_WORD.matcher(payload);
        return first.find() && first.group(1).equals("00000000") ? Kind.OK : Kind.REJECTED;
    }
    private WindowReply() {}
}
