# ADR-0006 — A2 Android platform and build baseline

- **Status:** Accepted for the A3 implementation baseline; minimum SDK and package namespace remain provisional
- **Decision class:** Architecture / Build / Platform compatibility
- **Recorded:** 2026-11-29
- **Authority:** A2 repository reconciliation and current official Android platform documentation
- **Inspected repository baseline:** `dcde73a6dbe5c6f4ba8b2faedcc38f89e7aa701a`

## Context

The repository has no Android app source, Gradle project, wrapper, tests, or CI. The prior architecture note named API 36 as a provisional compile/target level. Official Android documentation now identifies Android 17 as API 37, and Android 17 is the reference device's platform generation.

## Decisions

1. **Compile/target baseline:** Use `compileSdk = 37` and `targetSdk = 37` for the initial A3 Android build, subject to toolchain availability and build verification.
2. **Minimum SDK:** Retain `minSdk = 29` as a provisional compatibility floor. Do not claim API 29 device support until API 29 behavior is tested.
3. **Initial module structure:** Start with one Android application module, `:app`, and clear package/layer boundaries. Do not create a large set of Gradle modules before code complexity demonstrates a need.
4. **Language/UI/build:** Kotlin, Jetpack Compose, Gradle Kotlin DSL, and a committed Gradle wrapper. Select mutually compatible stable Gradle, Android Gradle Plugin, Kotlin, Compose, and JDK versions in A3; pin them in repository configuration.
5. **Network boundary:** No `INTERNET` permission or network SDK in the v1 baseline.
6. **Package visibility:** Use narrowly scoped launcher intent queries. Do not add `QUERY_ALL_PACKAGES` by default.
7. **Launcher discovery:** Model launchable activities, not merely one item per package. Retain component identity so multiple launcher activities from one package can be represented and launched correctly.
8. **CI:** Add a no-cost GitHub Actions workflow for build and automated tests. CI is verification only; it must not publish, distribute, install to a physical device, or deploy.
9. **Branch:** Continue on the existing `main` branch. No new branch is authorized by this decision.

## Rationale

A single-module starting point reduces Gradle and dependency overhead for a new, currently empty repository while preserving internal separation between launcher shell, app catalog, home layout, search, settings, widgets, themes, privacy, and backup.

API 37 matches the stable Android 17 API level and avoids carrying forward the now-obsolete provisional API 36 target. A minimum API of 29 remains provisional to retain the earlier compatibility intent, but support must be demonstrated by tests.

## Required technical boundaries

- The home activity must expose Android's supported HOME intent behavior and must not silently replace the user's current default launcher.
- Provide an explicit, user-controlled path to select Aki Home as the default home app using supported Android system behavior.
- App discovery must honor Android package visibility and work without broad package enumeration permission.
- Exclude Aki Home's own launcher activity from the app list where appropriate.
- Use activity-level app identity and real app icons/labels.
- Persist user layout/preferences locally; add persistence dependencies only when their use is justified.
- Widgets must use supported AppWidgetHost lifecycle and binding/configuration flows.
- Launcher-level hiding or PIN gates must never be represented as OS-level app enforcement.
- Backup cryptography must not be improvised. Final algorithms, KDF parameters, nonce handling, integrity checks, and malformed-input handling require a dedicated security decision before implementation is claimed secure.

## Open items

- Final application ID/namespace: provisional until uniqueness and owner confirmation.
- License: no license is selected; do not add one without owner approval.
- Minimum SDK 29 support matrix and older-device testing.
- Exact Gradle/AGP/Kotlin/Compose/JDK versions after compatibility validation.
- UI tokens, final launcher icon, and default layout details.
- Backup cryptographic construction and recovery behavior.
- Branch protection policy.

## Validation and evidence

- Official Android API level table: https://developer.android.com/guide/topics/manifest/uses-sdk-element.html
- Android 17 release information: https://developer.android.com/blog/topics/android-17
- Repository inspection: `docs/a2-reconciliation.md`
- Implementation verification: pending A3/A4. This decision is not evidence of a successful build or device test.

## Consequences

A3 begins with a clean Android project foundation and a reproducible toolchain. No prior code is carried forward because none exists. API 37 compatibility and min API 29 support must be verified with CI/emulator and physical-device evidence before release readiness can be claimed.
