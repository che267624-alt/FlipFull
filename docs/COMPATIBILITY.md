# Compatibility / 兼容性

| Device / 机型 | System / 系统 | Evidence / 证据 |
|---|---|---|
| Galaxy Z Flip7 SM-F766U | One UI 9, exact originally validated firmware / 仅原来匹配的精确固件 | User accepted 0.2.2 on one physical phone; broad lifecycle, battery and soak tests are unmeasured / 一台真机用户验收，完整生命周期、续航、长测未验。 |
| Any other Flip7 variant or firmware; any Flip8/6/5/FE or other brand | Any / 不限 | **Unverified / 未验证.** Do not label as supported. |

The OS version and model alone cannot identify the vendor integration. The app requires the permitted Shizuku shell identity, exact model, and an exact framework digest before any setting write. An update can change the internal transaction, display ID, event delivery, or window metadata; a mismatch intentionally disables writes. The Samsung integration is unsupported by the vendor, with no compatibility warranty. The public-source candidate excludes Samsung files, device-specific build records and unreleased production signing material.

**Verified builds only:** Maintainers may supply the `flipFullVerifiedFrameworkSha256` Gradle build property only after independently validating the matching firmware and device. Do not add unknown values to bypass the guard. Public CI builds without this value. Publish the approved profile and provenance separately if the owner decides to support independently built enabled APKs.

仅机型、地区和 One UI 版本不足以判定兼容。使用三星未公开的窗口配置接口，系统更新可能改变接口、外屏编号、事件投递和窗口元数据。应用必须核对 Shizuku shell 身份、机型和系统框架校验值；不匹配时停止，不写设置。只有经过独立真机验证的固件才可录入构建资料。公开 CI 默认不启用设备写入，请勿用陌生校验值绕过此保护。
