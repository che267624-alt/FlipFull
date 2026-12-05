# Privacy policy / 隐私政策
Draft, version 0.2.2 source review / 0.2.2 源码审阅稿 · 2026-12-05

**Data and use.** FlipFull does not request INTERNET, accounts, advertising IDs, location, contacts or media access. There are no ads, analytics, tracking SDKs, crash-upload services or developer-operated servers in the reviewed app. Android may still handle app installation and system diagnostics under its own settings; Shizuku is a separate app with its own behavior.

The opted-in accessibility service subscribes to window-state changes only. The app uses package/class identifiers and the event type to filter candidate launches, without retrieving window content, inspecting text, or taking screenshots. Shizuku's explicitly authorized Android shell is used to check the verified firmware, the cover display and foreground window metadata, and request the display-ratio adjustment. Shell command output is processed locally in memory. A short operational status is displayed in the app; no history of launched apps is saved or sent by FlipFull. No user registration or remote database exists.

Turn off automatic fullscreen, disable the FlipFull accessibility service, revoke FlipFull in Shizuku, or uninstall it to stop its processing. The optional public issue tracker is separate from the app; never post sensitive logs or device identifiers. A verified maintainer contact must be added before publication (see [security](SECURITY.md)).

**数据与用途。** 审阅版本没有网络权限、账号、广告、统计、追踪 SDK 或崩溃上传。Android 系统和独立的 Shizuku 应用不由 FlipFull 控制。窗口监听需用户主动开启，仅使用应用包名、窗口类名等标识过滤通知，不检索窗口内容、不读取文字、不截图。Shizuku 在获得授权后使用 Android shell 核验固件、外屏及前台窗口状态并切换比例。输出仅在设备内存中处理；界面显示简短运行状态，不保存或上传应用历史。关闭开关、关闭无障碍、撤销 Shizuku 授权或卸载均可停止相应操作。发布前须填入可核实的维护者联系渠道；不要在公开问题中粘贴敏感日志。
