# ADR-0008 — Stable Android Gradle plugin correction

- **Status:** Accepted; supersedes the AGP version selection in ADR-0007
- **Decision class:** Build / Toolchain correction
- **Recorded:** 2026-11-29
- **Authority:** A3.1 CI evidence and official Android release/version records
- **Supersedes:** ADR-0007's AGP 9.6.0 pin only; the other ADR-0007 decisions remain unless explicitly changed here

## Context

The A3.1 workflow run `46261085863`, on commit `b89d9fbf43af21fb3ab8e19fd9cd31ba0adf7eb1`, successfully installed Android SDK API 37 and launched Gradle 9.8.2, but dependency resolution failed with:

`Plugin [id: 'com.android.application', version: '9.6.0'] was not found`.

The official Android API reference and Maven version listings show AGP 9.6.0 is still in alpha (latest indexed preview alpha04), not a published stable plugin. The AGP 9.5 line has stable 9.5.0 and patch 9.5.1, and supports API level 37.

## Decision

Use the following stable/compatible baseline:

- Android Gradle Plugin: **9.5.1**.
- Gradle Wrapper: **9.8.2** (AGP 9.5 requires at least Gradle 9.6.0; 9.8.2 is the pinned, checksum-verified distribution).
- JDK: **17**.
- Kotlin: **2.4.20**, selected through the Kotlin Compose compiler Gradle plugin; AGP built-in Kotlin aligns to the declared Kotlin plugin version.
- Kotlin Compose Compiler Gradle plugin: **2.4.20**.
- Compose BOM: **2026.11.01**.
- Activity Compose: **1.13.0**.
- `compileSdk = 37`, `targetSdk = 37`, provisional `minSdk = 29`.
- CI installs `platforms;android-37.0` from the Android Cinnamon Bun Preview channel (channel 3). It installs Build Tools 36.0.0, matching AGP 9.5's documented default.

All other ADR-0007 constraints remain: one `:app` module, Gradle Kotlin DSL, committed checksum-pinned wrapper, read-only CI permissions, build/unit tests only, and no publication/deployment.

## Rationale

AGP 9.5 is the published stable line and officially supports API 37. Its documented minimum Gradle version is 9.6.0 and JDK requirement is 17. The 9.5.1 patch is listed in the AGP 9.5 release notes and Google Maven version index. This corrects the unsupported 9.6.0 stable pin without lowering the API 37 compile/target requirement.

## Validation evidence

- Failed plugin resolution: workflow run [46261085863](https://github.com/akefadaka-git/aki-home/actions/runs/46261085863), commit `b89d9fbf43af21fb3ab8e19fd9cd31ba0adf7eb1`.
- AGP 9.5 release notes: https://developer.android.com/build/releases/agp-9-5-0-release-notes
- AGP 9.5 compatibility: API 37, Gradle 9.6.0 minimum, JDK 17.
- AGP 9.6.0 Maven publication was not found as a stable version; official API reference lists it among preview releases.
- Verification of corrected 9.5.1 build: passed in workflow run [46261452640](https://github.com/akefadaka-git/aki-home/actions/runs/46261452640), source SHA `155e419e120dcf17b348d6ca5aad28e34f7b555b`.

## Consequences

- ADR-0007 remains in history as the initial A3.1 toolchain decision; its AGP 9.6.0 version is superseded.
- No application source changes are required for this correction.
- The API 37 compile/target decision remains unchanged.
- A3.1 remains unverified until the corrected exact-SHA CI run passes both unit tests and debug assembly.


## Supersession notice — 2026-11-29

The Compose BOM 2026.11.01 pin in this decision resolved Compose 1.13.0 artifacts requiring compile API 37.1, while the frozen A2 compile API is 37.0. That BOM pin is superseded by [ADR-0009](0009-compose-bom-api-compatibility.md); all other ADR-0008 decisions remain unchanged.
