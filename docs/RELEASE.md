# Release procedure / 发布流程

**Source publication is separate from binary releases.** This document does not authorize tags, APK distribution, key replacement, or third-party announcements. 源码公开不等于 APK 发布，本文不授权打标签、分发安装包、更换签名或对外发帖。

1. Audit the authoritative Git history first. Confirm authorship, MIT copyright holder and explicit permission to publish, agree on package ownership and a private security contact, and preserve all history. If a prior history contains a secret, stop and involve the owner; do not rewrite by default. MIT allows downstream commercial redistribution, while “Free forever. No ads. No tracking.” is an upstream product commitment, not a new restriction on MIT.
2. Complete [device acceptance](TESTING.md). Approve a verified profile, build provenance, final device captures and the support matrix. Accompany distributed APKs with [third-party notices](../THIRD_PARTY_NOTICES.md) and license texts.
3. Build a clean unsigned artifact with the committed wrapper and reviewed inputs. Optional public CI only tests, lints, and uploads unsigned validation output; it never signs or deploys. Do not use the CI APK for installation.
4. Use only the owner-approved existing signing path. Compare the signing-certificate SHA-256 against the owner-approved baseline and test upgrading in place. Keep the production key offline or in the local encrypted keystore held by the owner. Never put secrets in Git or CI. If a key change is needed, stop and get explicit owner approval for migration.
5. Verify `apksigner verify --verbose --print-certs <apk>`, record the certificate hash and generate `sha256sum <apk> > SHA256SUMS.txt` (or equivalent). Check the signed artifact on a second download before publishing. File SHA and signing-cert SHA are different checks.
6. Use SemVer for release-facing names; increase Android versionCode monotonically, keep `applicationId` unchanged, and tag only an approved source commit with the matching name. Record hardware limitations, actual tests, configuration and commit provenance. Internal suffixes such as `-events` are not new public versions. Sign subsequent versions with the same owner-held release key.

发布前：确认真实 Git 历史与权利人，签署 MIT 决定，补齐真机和素材；用固定 Wrapper 构建，保持包名和既有签名，核验证书和 APK 校验值、验证覆盖安装，随 APK 附第三方许可证。发布号按 SemVer 管理，Android versionCode 只增不减。现有签名在本轮不动；如不宜作为公开签名，须单独由权利人决定。只有明确同意后才建立仓库、推送、打标签或发布。
