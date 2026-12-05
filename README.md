# FlipFull

[简体中文](README.zh-CN.md)

**Free forever. Open source. No ads. No tracking.**  
Source code under the [MIT License](LICENSE). [Get the signed APK](https://github.com/che267624-alt/FlipFull/releases/tag/v0.2.3).

On One UI 9, apps can reopen on the cover screen without filling it. FlipFull restores fullscreen when an app opens. Tested on one Galaxy Z Flip7 firmware; no background polling.

![FlipFull cover graphic](docs/media/cover.png)

## About FlipFull

On One UI 9, a cover-screen app can forget its fullscreen setting. You switch it to fullscreen, close it, and the next time you open it from Samsung’s cover-screen app tray, the unused strip around the cameras is back. You have to switch the display ratio again, even though it’s the same app.

FlipFull restores fullscreen when you open an app from the native cover-screen tray. It reacts to Android’s window notifications and checks that the app is actually on the cover screen. It doesn’t keep checking while you’re using the app or while the phone is idle, and it doesn’t simulate taps or read page contents. It uses Shizuku and an opt-in window listener; no root is required.

This has been tested on one Galaxy Z Flip7 (SM-F766U) firmware running One UI 9. Other Flip7 firmware and the Flip8 are not yet verified.

## Install and use
1. Download **FlipFull-0.2.3.apk** from [GitHub Releases](https://github.com/che267624-alt/FlipFull/releases/tag/v0.2.3) and verify it against **SHA256SUMS.txt**. The old private pilot uses a different signing key; uninstall it once before installing this release. This clears its settings.
2. Start [Shizuku](https://shizuku.rikka.app/guide/setup/) on the phone in wireless-debugging mode. Open FlipFull and grant it access.
3. In Android Accessibility settings, enable **FlipFull 窗口监听**. Return to FlipFull and turn on **开启自动全屏**.
4. Close the phone and open an eligible app from the native cover tray. After a phone reboot, start Shizuku and enable FlipFull again. Do not run the old aShell script at the same time.

See [installation and FAQ](docs/INSTALL.md), [compatibility](docs/COMPATIBILITY.md), [privacy](PRIVACY.md), and [changes](CHANGELOG.md).

## Build from source
Use JDK 17, Android SDK Platform 35 and Build Tools 35.0.0. Install Android SDK licenses through the SDK Manager and set ANDROID_HOME, or configure the SDK in Android Studio. The checked-in Gradle wrapper uses Gradle 8.10.2 and a pinned distribution SHA-256; AGP is 8.7.3. The first build needs dependency downloads. This is not a claim of byte-for-byte reproducibility.

```bash
bash scripts/test-host.sh
./gradlew :app:assembleRelease :app:lintRelease
```
```powershell
powershell -NoProfile -File .\scripts\test-host.ps1
.\gradlew.bat :app:assembleRelease :app:lintRelease
```

The default unsigned output is `app/build/outputs/apk/release/app-release-unsigned.apk`. It is not installable and cannot enable the fullscreen operation by default. Independently building an enabled test APK also requires the maintainer-approved, previously verified framework SHA-256 build input (see [compatibility](docs/COMPATIBILITY.md)) and local signing. A locally signed install does not replace the existing signed pilot in place. Do not use a review-only APK as a public update.

[Contributing](CONTRIBUTING.md) · [Security](SECURITY.md) · [Third-party notices](THIRD_PARTY_NOTICES.md) · [Release procedure](docs/RELEASE.md)
