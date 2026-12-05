# Contributing / 贡献指南

Read [build instructions](README.md) and [device test matrix](docs/TESTING.md) before sending a change. Keep PRs focused. Describe what changed and why, attach the exact host test and build result, and distinguish real device runs from simulations. For a device report include model, One UI version, build identifier if appropriate, FlipFull version, and exact reproducible steps. Do not post serials, private app lists, full window logs, Samsung binaries, signing files or secrets.

Treat existing event-driven behavior, permission scope and the current UI as intentional. Do not add polling, networking, advertising, analytics, or support claims without evidence. Changes to Samsung integration require separate device review. New dependencies need a licensing and permissions review. Include only changes you have the right to contribute; the project MIT license is a candidate until the rights holder approves it.

请先看[构建](README.zh-CN.md)和[真机测试表](docs/TESTING.md)。小步提交，说明原因、测试结果和未测范围。真机报告需要型号、One UI 版本、必要的系统构建号、应用版本和复现步骤；不要附序列号、私人应用列表、全量日志、三星二进制或签名密钥。保持事件触发、权限最小化和既有 UI，不加轮询、网络、广告或追踪。新依赖须审查许可；三星适配必须真机验证。仅提交你有权贡献的内容。
