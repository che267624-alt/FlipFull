# FlipFull

[English](README.md)

**永久免费、开源、无广告、无追踪。**  
源码采用 [MIT 许可证](LICENSE)。 [下载已签名 APK](https://github.com/che267624-alt/FlipFull/releases/tag/v0.2.3)。

One UI 9 外屏应用重开时可能不再铺满。FlipFull 在打开应用时恢复全屏，不做后台轮询。目前仅在一种 Galaxy Z Flip7 固件上实测。

![FlipFull 项目封面](docs/media/cover.png)

One UI 9 上，从外屏打开应用时，显示比例可能反复重置：上次已经手动切成全屏，退出后再开，摄像头旁边的黑边又回来了。同一个应用也要重新切一次。

FlipFull 在你从三星原生外屏托盘打开应用时，尝试把它铺满外屏。它等待 Android 的窗口通知、确认应用确实在外屏后才切换，不轮询、不模拟点击，也不读取页面内容。需要启动 Shizuku 并主动启用窗口监听，不需要 Root。

目前仅在一台 Galaxy Z Flip7（SM-F766U、One UI 9、精确测试固件）上验证；其他 Flip7 固件和 Flip8 尚未验证。

## 使用
1. 在 [GitHub Releases](https://github.com/che267624-alt/FlipFull/releases/tag/v0.2.3) 下载 **FlipFull-0.2.3.apk**，对照 **SHA256SUMS.txt** 核对。旧测试版签名不同，需先卸载一次，原设置会清除。
2. 用无线调试模式启动 [Shizuku](https://shizuku.rikka.app/guide/setup/)，打开 FlipFull 并授权。
3. 在系统无障碍设置中开启「FlipFull 窗口监听」，回到应用点「开启自动全屏」。
4. 合盖，从原生外屏托盘打开应用。重启后需重新启动 Shizuku，并重新启用 FlipFull。不要同时运行旧 aShell 脚本。

详见[安装与常见问题](docs/INSTALL.md)、[兼容性](docs/COMPATIBILITY.md)、[隐私](PRIVACY.md)、[更新记录](CHANGELOG.md)。

## 从源码构建
准备 JDK 17、Android SDK Platform 35、Build Tools 35.0.0，通过 SDK Manager 按需接受 SDK 许可。可在 Android Studio 指定 SDK，或设置 ANDROID_HOME。使用固定了分发包 SHA-256 的 Gradle 8.10.2 Wrapper，AGP 为 8.7.3。首次需下载依赖；未验证跨机位级一致性。

```powershell
powershell -NoProfile -File .\scripts\test-host.ps1
.\gradlew.bat :app:assembleRelease :app:lintRelease
```
```bash
bash scripts/test-host.sh
./gradlew :app:assembleRelease :app:lintRelease
```

默认产物为 `app/build/outputs/apk/release/app-release-unsigned.apk`，未签名，不可直接安装；默认构建也不会允许系统比例写入。要独立构建可开启的试用包，另需获得维护者确认的已验证固件 SHA-256 构建输入（见[兼容性](docs/COMPATIBILITY.md)）并本地签名。自行签名不能覆盖已有签名的试用版。

[贡献指南](CONTRIBUTING.md) · [安全](SECURITY.md) · [第三方声明](THIRD_PARTY_NOTICES.md) · [发布流程](docs/RELEASE.md)
