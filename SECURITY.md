# Security / 安全

There is no public support channel yet. Before publishing, enable GitHub private vulnerability reporting and verify the maintainer can receive it; never use a public issue for suspected vulnerabilities. Until that channel exists, notify the maintainer through an already established private contact. Provide FlipFull version, device and OS build, reproducible steps and impact, with data redacted. Do not send logs with app usage, screenshots containing notifications, firmware dumps or secrets. No fixed SLA is promised.

Only the exact verified Flip7 firmware is in scope. Do not enable unknown firmware, bypass Android permission prompts, change carrier or lock settings, or supply production signing keys to CI. Stop the app and revoke Shizuku access if unexpected behavior occurs. Report signing or supply-chain discrepancies privately and stop distribution.

目前没有公开安全渠道。公开前启用并实测 GitHub 私密漏洞报告；在此之前沿已有私密渠道联系维护者，不发公开 Issue。只提供必要、脱敏的版本号、机型、系统、复现步骤和影响。未知固件不得启用，不绕过权限弹窗，不修改锁屏、运营商锁或固件，不将签名密钥交给 CI。发现异常先关闭功能并撤销 Shizuku 授权；签名或供应链出现异常时停止分发。
