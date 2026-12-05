# Changelog / 更新记录

## 0.2.3 (2026-12-05)
- First publicly distributed APK, signed with the maintainer's long-term key. No runtime logic or UI change from the accepted pilot.
- Owner tested the signed build on one Galaxy Z Flip7 SM-F766U firmware running One UI 9. Other firmware, Flip8, battery and long-run stability remain unverified.
- 首个使用维护者长期签名的公开 APK。核心逻辑和界面不变；通过一台 Galaxy Z Flip7（SM-F766U、One UI 9）的用户验收，不扩大兼容范围。


## 0.2.2-events · 2026-12-05 · private pilot / 私测
- Adaptive launcher icon, gray-green status cards and cover artwork. Kept launch-event handling without polling. Shorter event debounce and parallel read-only window/display checks. User accepted this build on the tested firmware.
- 灰绿状态卡片、桌面图标和封面。保留事件触发，不加轮询；缩短事件延时，确认窗口和外屏时并行读取。原机用户验收。

## Earlier private pilots / 较早私测
- **0.2.1**: update firmware-check status without UI polling / 核验状态即时返回界面。
- **0.2.0**: window-event mode without timer polling / 改为窗口事件触发。
- **0.1.2–0.1.3**: solved first-launch-only stop and explored shorter polling intervals; superseded by event mode / 修正首次后停止，尝试加速轮询，后被事件模式取代。
