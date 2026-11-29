# ADR-0007 — Reproducible Android build toolchain

- **Status:** Accepted for A3.1
- **Decision class:** Build / Toolchain
- **Recorded:** 2026-11-29
- **Authority:** A3.1 implementation under the frozen A3 ledger

## Context

A2 found no Gradle project, wrapper, Android source, tests, or CI. A3.1 requires a reproducible, pinned Android build foundation targeting API 37, with a no-cost CI workflow and no deployment behavior.

## Decision

Pin the initial build to:

- Android Gradle Plugin 9.6.0.
- Gradle Wrapper 9.8.2.
- JDK 17.
- AGP built-in Kotlin 2.4.20.
- Kotlin Compose Compiler Gradle plugin 2.4.20.
- Jetpack Compose BOM 2026.11.01.
- Activity Compose 1.13.0.
- `compileSdk = 37`, `targetSdk = 37`, provisional `minSdk = 29`.

Use one Gradle application module (`:app`) and Gradle Kotlin DSL. Commit the wrapper scripts, wrapper JAR, and distribution checksum. Use a Gradle version catalog to pin plugins and libraries.

Use GitHub Actions with read-only repository permissions to run `testDebugUnitTest` and `assembleDebug`. The workflow must not upload, publish, distribute, install, or deploy artifacts.

Use `com.aki.home` as a provisional namespace/application ID for the initial build. This does not approve it as a final public distribution identity.

## Rationale

AGP 9.6 is documented to support API 37, require Gradle 9.8.2, and use JDK 17. Android's API 37 Cinnamon Bun SDK package is currently distributed through the preview channel under package identifier `platforms;android-37.0`; CI explicitly requests sdkmanager channel 3 and that exact package identifier. Its built-in Kotlin default is 2.4.20. The Compose compiler plugin must match the Kotlin version. The Compose BOM centralizes Compose library versions. A pinned wrapper distribution checksum protects against an unexpected or corrupted Gradle download.

A single application module keeps the initial build simple while package boundaries remain available for later separation if justified by implementation complexity.

## Alternatives considered

- AGP 8.x / Gradle 8.x: rejected for the API 37 target because the current official compatibility matrix identifies AGP 9.6 as supporting API 37.
- Unpinned Gradle/system Gradle: rejected because builds would depend on local machine state.
- CI artifact publication or deployment: excluded by the A3/A4/A5 governance gate.
- Multiple Gradle modules at project inception: deferred to avoid unnecessary build complexity.

## Security and privacy consequences

- No INTERNET permission or network SDK is added.
- No broad package visibility or privileged permission is added.
- CI token permissions are `contents: read`.
- Wrapper distribution URL and SHA-256 are pinned.
- No signing key or secret is required for debug build/test CI.

## Validation

- Official AGP 9.6 compatibility: https://developer.android.com/build/releases/agp-9-6-0-release-notes
- Built-in Kotlin behavior: https://developer.android.com/build/migrate-to-built-in-kotlin
- Compose compiler setup: https://developer.android.com/develop/ui/compose/setup-compose-dependencies-and-compiler
- Gradle release checksums: https://gradle.org/release-checksums/
- Exact build/test and CI results: pending exact-SHA evidence.

## Consequences and open items

- The package namespace is provisional.
- Minimum API 29 remains provisional until compatibility testing.
- The chosen toolchain is pinned but not considered verified until GitHub Actions reports success on the exact commit.
- Future dependency/toolchain upgrades require a new decision record and exact-SHA verification.


## Supersession notice — 2026-11-29

The AGP 9.6.0 version pin in this decision was not published as a stable Maven plugin and failed exact-SHA CI dependency resolution. It is superseded by [ADR-0008](0008-stable-agp-correction.md). The other ADR-0007 decisions remain unchanged.
