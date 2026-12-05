# Third-party notices / 第三方声明

These licenses apply to the listed components regardless of the candidate license for original FlipFull code. / 以下依赖继续遵循各自许可证，不受 FlipFull 原创代码候选许可影响。

| Component / 组件 | Scope / 范围 | License / 许可 + evidence |
|---|---|---|
| Shizuku API, provider, shared and aidl **13.1.5** | APK runtime / 打入 APK | MIT, © 2021 RikkaW. [Upstream license](https://github.com/RikkaApps/Shizuku-API/blob/master/LICENSE); Maven POMs: [api](https://repo.maven.apache.org/maven2/dev/rikka/shizuku/api/13.1.5/api-13.1.5.pom), [provider](https://repo.maven.apache.org/maven2/dev/rikka/shizuku/provider/13.1.5/provider-13.1.5.pom), [shared](https://repo.maven.apache.org/maven2/dev/rikka/shizuku/shared/13.1.5/shared-13.1.5.pom), [aidl](https://repo.maven.apache.org/maven2/dev/rikka/shizuku/aidl/13.1.5/aidl-13.1.5.pom). [Preserved notice](licenses/Shizuku-API-MIT.txt). |
| AndroidX Annotation **1.3.0** | Transitive runtime input / 传递运行时输入 | Apache-2.0, Android Open Source Project. [Artifact POM](https://dl.google.com/dl/android/maven2/androidx/annotation/annotation/1.3.0/annotation-1.3.0.pom) · [License](licenses/Apache-2.0.txt). |
| Gradle Wrapper **8.10.2** | Build/source only / 仅工程与构建 | Apache-2.0; [distribution LICENSE](licenses/Gradle-8.10.2-LICENSE.txt) and [NOTICE](licenses/Gradle-8.10.2-NOTICE.txt) retained, including upstream bundled-tool notices. |
| Android Gradle Plugin **8.7.3**, Android SDK **35**, JDK **17** | External build tools / 外部构建工具 | Not redistributed in source or APK. Install from respective official sources and review their terms. [AGP](https://developer.android.com/build/releases/past-releases/agp-8-7-0-release-notes) · [Android SDK terms](https://developer.android.com/studio/terms). |
| GitHub Actions: checkout 4.2.2, setup-java 4.7.1, upload-artifact 4.6.2 | Build automation only / 仅 CI 引用 | MIT upstream: [checkout](https://github.com/actions/checkout/blob/v4.2.2/LICENSE), [setup-java](https://github.com/actions/setup-java/blob/v4.7.1/LICENSE), [upload-artifact](https://github.com/actions/upload-artifact/blob/v4.6.2/LICENSE). None vendored. |

The standalone Shizuku app is not bundled. No Samsung APK/JAR, Samsung code, logo, capture from proprietary firmware, or private signing entitlement is distributed in this source candidate. Galaxy, Samsung and One UI are used only to identify compatibility. This project is not affiliated with Samsung or Shizuku.
