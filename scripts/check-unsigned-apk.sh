#!/usr/bin/env bash
set -euo pipefail
apk="${1:?Usage: scripts/check-unsigned-apk.sh APK}"
sdk="${ANDROID_HOME:-${ANDROID_SDK_ROOT:-}}"
test -n "$sdk"
t="$sdk/build-tools/35.0.0"
badging="$("$t/aapt" dump badging "$apk")"
grep -q "^package: name='dev.flipfull.app'" <<<"$badging"
grep -q "^sdkVersion:'30'" <<<"$badging"
grep -q "^targetSdkVersion:'35'" <<<"$badging"
permissions="$(awk '/^uses-permission: / {print}' <<<"$badging")"
test "$permissions" = "uses-permission: name='moe.shizuku.manager.permission.API_V23'"
resources="$("$t/aapt2" dump resources "$apk")"
entry="$(awk '/xml\/cover_events/ {found=1; next} found && /\(file\)/ {print $3; exit}' <<<"$resources")"
test -n "$entry"
config="$("$t/aapt" dump xmltree "$apk" "$entry")"
grep -q 'accessibilityEventTypes.*0x20$' <<<"$config"
grep -q 'canRetrieveWindowContent.*0x0$' <<<"$config"
manifest="$("$t/aapt" dump xmltree "$apk" AndroidManifest.xml)"
grep -q 'android.permission.BIND_ACCESSIBILITY_SERVICE' <<<"$manifest"
grep -q 'android.permission.INTERACT_ACROSS_USERS_FULL' <<<"$manifest"
if "$t/apksigner" verify "$apk" > /dev/null 2>&1; then
    echo 'Expected unsigned validation artifact' >&2
    exit 1
fi
echo 'Unsigned candidate: SDK, app ID, minimal permissions and window-event privacy gates verified'
