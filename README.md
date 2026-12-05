# FlipFull

[简体中文](README.zh-CN.md)

**Free forever. Open source. No ads. No tracking.**  
Private release-preparation candidate. The source license and public release are pending rights-holder approval.

![FlipFull cover graphic](docs/media/cover.png)

FlipFull expands an eligible app across the cover screen when it opens from the Samsung cover launcher. It reacts to Android window notifications rather than polling in the background. It neither reads page contents nor simulates screen taps. The current pilot was accepted on one Galaxy Z Flip7 (SM-F766U, One UI 9, exact tested firmware). No other firmware or model has verified support.

## Install and use
1. Obtain the authorized existing pilot from its maintainer, and verify its published checksum before installation. This source package does not ship a signed release.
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
