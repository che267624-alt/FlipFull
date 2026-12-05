# Changelog / 更新记录

## [Unreleased] · release preparation / 开源准备
- Bilingual documentation, third-party notices, build checks, and hands-on test checklist. No runtime, UI, package ID or signing changes.
- 双语文档、第三方声明、构建检查和实机清单。运行逻辑、UI、包名和签名不变。

## 0.2.2-events · 2026-12-05 · private pilot / 私测
- Adaptive launcher icon, gray-green status cards and cover artwork. Kept launch-event handling without polling. Shorter event debounce and parallel read-only window/display checks. User accepted this build on the tested firmware.
- 灰绿状态卡片、桌面图标和封面。保留事件触发，不加轮询；缩短事件延时，确认窗口和外屏时并行读取。原机用户验收。

## Earlier private pilots / 较早私测
- **0.2.1**: update firmware-check status without UI polling / 核验状态即时返回界面。
- **0.2.0**: window-event mode without timer polling / 改为窗口事件触发。
- **0.1.2–0.1.3**: solved first-launch-only stop and explored shorter polling intervals; superseded by event mode / 修正首次后停止，尝试加速轮询，后被事件模式取代。
