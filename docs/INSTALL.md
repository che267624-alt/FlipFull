# Installation, Shizuku and FAQ / 安装、Shizuku 与常见问题

## English
1. Check [compatibility](COMPATIBILITY.md). Download the signed APK and checksum from [GitHub Releases](https://github.com/che267624-alt/FlipFull/releases/tag/v0.2.3). Verify the exact filename and SHA-256 over a trusted channel:
   - Windows: `Get-FileHash .\FlipFull-0.2.3.apk -Algorithm SHA256`
   - Linux: `sha256sum FlipFull-0.2.3.apk`
   - macOS: `shasum -a 256 FlipFull-0.2.3.apk`.
2. If you already installed the private pilot, uninstall it once first. This clears its settings. Install the signed release with Android's installer if permitted. Do not override an unfamiliar signature mismatch or disable device security policies. If you previously installed another independently signed build, verify the proper package and signature with the maintainer before changing installations. An independently built **unsigned** candidate cannot be installed.
3. Follow [Shizuku's official wireless-debugging guide](https://shizuku.rikka.app/guide/setup/). Start Shizuku, open FlipFull, tap the authorization button and grant only FlipFull's request. Root mode is not supported.
4. Enable **FlipFull 窗口监听** in Android Accessibility settings. Android may restrict sensitive settings for sideloaded apps. If it is blocked, do not circumvent system or organization controls; verify the APK source and seek an approved installation route. Return to FlipFull and enable **开启自动全屏**.
5. Close the device, open an app from the native cover tray, return to the tray and reopen it. Stop any previous aShell FlipFull script before testing to isolate the current APK.

**Nothing switched?** Verify the three status indicators, confirm the native cover tray and supported firmware, then reopen FlipFull to read the on-device result. Android does not guarantee identical cover-window events across firmware. Do not force the compatibility guard open.

**It was slow.** The visible transition includes launch, the window event, then Samsung redraw time. The displayed processing duration excludes the animation and the time before the event. No battery saving or fixed latency is promised.

**After reboot?** Restart Shizuku if necessary; open FlipFull and enable automatic fullscreen again. This version does not enable itself at boot.

**How to turn it off?** Use the FlipFull switch. To remove the permissions as well, disable its Accessibility service and revoke it in Shizuku. The already open window may remain full-sized until another launch.

## 简体中文
1. 核对[兼容性](COMPATIBILITY.md)。在 [发布页](https://github.com/che267624-alt/FlipFull/releases/tag/v0.2.3) 下载 **FlipFull-0.2.3.apk** 和 **SHA256SUMS.txt**，在 Windows 用 Get-FileHash 或在 Linux 用 sha256sum 核对。
2. 如已安装旧测试版，先卸载一次（设置会清除），然后使用 Android 安装程序安装正式版。不要为未知来源的安装包关闭设备安全策略。
3. 按 [Shizuku 官方说明](https://shizuku.rikka.app/zh-hans/guide/setup/)用无线调试启动服务。打开 FlipFull，授权给 FlipFull；本版不支持 Root 模式。
4. 在系统无障碍设置中开启「FlipFull 窗口监听」，回到应用点击「开启自动全屏」。遇到侧载限制时，核实来源并使用受支持的安装途径，不绕过设备管理限制。
5. 先停止旧 aShell 脚本。合盖从三星原生外屏托盘打开应用，再返回托盘重开一次。

**没触发：** 看三项状态、是否使用原生托盘及固件是否匹配。回到 FlipFull 查看结果。不要强行打开未验证固件。  
**感觉慢：** 可见延迟还包括安卓发出通知前的时间和三星重绘；应用里显示的数字不含这两部分。没有承诺耗电百分比。  
**重启：** 重新启动 Shizuku，再打开 FlipFull 手动启用，不会开机自启。  
**停用：** 关 FlipFull 开关；需要撤权时关闭窗口监听并在 Shizuku 撤销授权。停用不会立即改变已经打开的窗口。
