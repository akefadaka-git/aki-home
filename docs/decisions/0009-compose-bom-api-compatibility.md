# ADR-0009 — Compose BOM compatibility with API 37.0

- **Status:** Accepted; supersedes the Compose BOM version in ADR-0008
- **Decision class:** Build / Dependency compatibility
- **Recorded:** 2026-11-29
- **Authority:** Exact-SHA GitHub Actions AAR metadata failure
- **Supersedes:** ADR-0008's Compose BOM 2026.11.01 pin only

## Context

The A3.1 workflow run `46261264405`, on commit `5b8eea0b0c894dc26bd6c72ce3b8e354c147b67c`, resolved the AGP plugin and SDK packages, then failed at `:app:checkDebugAarMetadata`.

The resolved Compose 1.13.0 artifacts reported that they require compile API 37.1 or later, while the frozen A2 build baseline is compile API 37.0. The failure listed Compose animation, foundation, foundation-layout, UI, and tooling artifacts.

## Decision

Use **Compose BOM 2026.09.00** for A3.1. It maps core Compose UI, foundation, animation, and runtime to stable version 1.12.1 and Material 3 to 1.4.0. Compose 1.12.1 release notes identify compileSdk API 37, matching the frozen `compileSdk = 37` baseline.

Keep unchanged:
- `compileSdk = 37`
- `targetSdk = 37`
- AGP 9.5.1
- Gradle 9.8.2
- JDK 17
- Kotlin / Compose compiler plugin 2.4.20
- Activity Compose 1.13.0
- provisional `minSdk = 29)

Do not raise compileSdk to 37.1 as part of A3.1; that would change the frozen A2 platform decision and requires a separate decision.

## Rationale

The latest Compose BOM 2026.11.01 resolves Compose 1.13.0, and CI demonstrated that those artifacts require API 37.1. The 2026.09.00 BOM resolves stable Compose 1.12.1, whose official release notes state that it compiles against API 37. This keeps the build within the already-frozen API 37.0 platform while retaining stable Compose libraries.

## Validation evidence

- AAR metadata failure: workflow run [46261264405](https://github.com/akefadaka-git/aki-home/actions/runs/46261264405), commit `5b8eea0b0c894dc26bd6c72ce3b8e354c147b67c`.
- Compose UI 1.12 release notes: https://developer.android.com/jetpack/androidx/releases/compose-ui
- Compose BOM 2026.09.00 mapping: https://developer.android.com/develop/ui/compose/bom/bom-mapping
- Corrected build verification: passed in workflow run [46261452640](https://github.com/akefadaka-git/aki-home/actions/runs/46261452640), source SHA `155e419e120dcf17b348d6ca5aad28e34f7b555b`; both `testDebugUnitTest` and `assembleDebug` succeeded.

## Consequences

- ADR-0008 remains in history; only its Compose BOM pin is superseded.
- The frozen API 37.0 compile/target values remain unchanged.
- A3.1 is not verified until corrected CI passes unit tests and debug assembly.
