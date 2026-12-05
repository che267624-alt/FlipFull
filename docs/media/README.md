# Media / 素材

- `cover.png`: the existing, user-approved design. It is artwork, not a device capture. SVG source: [art/FlipFull-cover.svg](../../art/FlipFull-cover.svg).
- Before launch, capture the actual 0.2.2+ phone with connection, listener and enable-state cards in view. Use the OS screen recorder or a second camera for a real outer-screen before/after. Crop status bar, profiles, notifications and device IDs.
- Suggested filenames: `01-status.png`, `02-window-listener.png`, and `cover-launch.gif`. Keep private raw files outside Git. From an already-redacted local clip, convert with FFmpeg if desired:
  `ffmpeg -i clean-demo.mp4 -vf "fps=12,scale=720:-1:flags=lanczos" -an cover-launch.gif`.
- Current package does not include a fabricated screenshot or demo GIF.

现有封面是设计图，不是真机截图。发布前请拍最新版主界面、窗口监听设置和外屏打开应用前后，把通知、账号和设备识别信息裁掉。原始录像不要进入 Git。
