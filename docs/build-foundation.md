# A3.1 — Reproducible Android build foundation

- **Status:** Verified — unit tests and debug assembly passed
- **Branch:** `main`
- **A2 baseline:** `1ecb38ab7cde5e71c5778f0665970283f944d2d8`
- **Package namespace/application ID:** `com.aki.home` (provisional; not a distribution identity approval)

## Pinned toolchain

| Component | Version / setting |
|---|---|
| Android Gradle Plugin | 9.5.1 |
| Gradle Wrapper | 9.8.2 |
| Gradle distribution | `gradle-9.8.2-bin.zip` |
| Distribution SHA-256 | `21bd5da2de49b642904077f38c0efdc7778e92b3ed0889392dca61b97e389607` |
| Gradle Wrapper JAR SHA-256 | `3b8a25775a69158b5ad2b1d17a80a88dc7b40a352a73eb27d06c612a7ce68e98` |
| JDK | 17 (Temurin in CI) |
| Kotlin | 2.4.20 via AGP built-in Kotlin |
| Compose Compiler Gradle plugin | 2.4.20 |
| Compose BOM | 2026.09.00 |
| Activity Compose | 1.13.0 |
| compileSdk / targetSdk | 37 / 37 |
| minSdk | 29 (provisional) |

The Gradle distribution URL is pinned to the official HTTPS distribution host and the official published SHA-256 is configured in `gradle-wrapper.properties`. The wrapper JAR is sourced from the Gradle v9.8.2 source tag and its checksum is recorded from Gradle's official checksum reference.

AGP 9.5.1 supports API 37, requires at least Gradle 9.6.0, and uses JDK 17. Gradle 9.8.2 is pinned as the distribution. Kotlin 2.4.20 is aligned through the Compose compiler Gradle plugin; the Compose compiler plugin is pinned to the matching Kotlin version. The Compose BOM and Activity Compose versions are pinned in the version catalog. Compose BOM 2026.09.00 maps core Compose UI/foundation/animation/runtime to stable 1.12.1, compatible with API 37.0.

## Foundation contents

- One Gradle Android application module: `:app`.
- Kotlin + Jetpack Compose minimal application shell and dark theme.
- Android manifest with only the normal launcher activity intent filter.
- No `INTERNET`, `QUERY_ALL_PACKAGES`, device-admin, accessibility-service, or usage-access permission.
- No remote SDK, telemetry, advertising, cloud service, or network dependency.
- Root `.gitignore`, Gradle properties, version catalog, wrapper scripts, wrapper JAR, and checksum-pinned wrapper properties.
- GitHub Actions workflow that runs unit tests and assembles a debug APK; it does not publish artifacts, install to a device, or deploy.

## Verification command

```bash
./gradlew --no-daemon --stacktrace testDebugUnitTest assembleDebug
```

CI installs Android SDK package `platforms;android-37.0` from the Android Cinnamon Bun Preview channel (channel 3) and Build Tools 36.0.0, then runs the command above on JDK 17. The `.0` suffix is part of the preview package identifier; the Gradle `compileSdk` and `targetSdk` values remain 37.

## Evidence

- Initial toolchain failure: run 46261085863 (AGP 9.6.0 plugin not found; that version was not published as stable).
- Compose AAR metadata failure: run 46261264405 (Compose 1.13.0 requires compile API 37.1; project is frozen at API 37.0).
- Compose BOM correction: [ADR-0009](decisions/0009-compose-bom-api-compatibility.md).
- Corrected toolchain decision: [ADR-0008](decisions/0008-stable-agp-correction.md).
- Source commit SHA: `155e419e120dcf17b348d6ca5aad28e34f7b555b`.
- GitHub Actions run ID/result: `46261452640` — passed.
- Unit test result: passed.
- Debug APK build result: passed.
- Manifest permission audit: passed by source inspection; no permissions declared.
- No physical-device installation or deployment performed.

## Scope boundary

This is A3.1 only. HOME role/default-launcher behavior, app catalog, home layout, search, widgets, gestures, settings, privacy controls, and backup/restore remain later A3 work items.
