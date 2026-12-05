# Testing matrix / 验收矩阵

**Status vocabulary / 状态：** Report exact build, phone and scenario. “User accepted” is not a measurement. Record pass/fail + evidence per row. No cross-device extrapolation. 不能把用户总体认可当作逐项实测。

| Scenario / 场景 | How / 方法 | Evidence status / 当前证据 |
|---|---|---|
| Open from the cover tray / 从原生外屏托盘打开 | Enable only FlipFull; open WeChat and a second eligible app; record starting ratio, final ratio and result after return/reopen. | 0.2.2 accepted on one SM-F766U. This formal multipath run pending / 用户已认可，正式逐项待补。 |
| Window events and no polling / 事件、无轮询 | Confirm launch triggers once; stay on a page, navigate, open a dialog, return to tray and reopen. Capture only non-sensitive counters; compare idle and active periods. | Source and host predicates checked; capture pending / 源码及主机检查完成，真机计数待补。 |
| Permission states / 授权 | Start with Shizuku off, decline grant, grant, close service, revoke and regrant; confirm no writes while unavailable and visible state is accurate. | Normal grant implied by use; full matrix pending / 正常路径有使用反馈，其余待测。 |
| Repeated use / 连续开关 | Ten same-app return/reopens, ten switches across two apps, rapid close/reopen, manual adjustment during use, and turn FlipFull off. | Regression predicates tested; final repeated matrix pending / 逻辑通过，实机待补。 |
| Lock, unlock and hinge / 锁屏与开合 | Lock while an app is open; unlock, fold, unfold, unlock on inner screen and open an inner app; confirm no unwanted inner-screen ratio change. | Pending / 待测。 |
| Restart and recovery / 重启 | Reboot normally, confirm no automatic operation, start Shizuku and reenable FlipFull, repeat two launches. | Expected behavior documented; pending / 已记录预期，待实测。 |
| Stability / 稳定性 | Use for a day with at least 20 launches, idle/active transitions and Shizuku disconnect. Record missed/extra triggers, crashes and recovery. | Pending / 待测。 |
| Battery / 耗电 | Matched A/B periods with Shizuku running in both, FlipFull off/on; same brightness, network, starting charge and launch workload. Separate screen-off idle and scripted active use. Record duration, percentage or Battery Historian power where available, and repeat to account for noise. Do not publish precise savings without paired evidence. | No measurements / 未实测。 |
| Other models / 其他机型 | Repeat matrix and record OS/build and approved fingerprint provenance on each supported firmware. | None verified / 均未验证。 |

Use the cover and UI media checklist in [media](media/README.md). Do not attach raw Android bug reports to public issues. 主机测试不验证三星的专有接口或耗电。
