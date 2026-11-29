# Aki Home roadmap

## A1 — Assessment and product direction

**Status: Established**

- Independent native Android launcher.
- Offline-first/local-only baseline.
- Customizable home, app drawer, local search, themes/icons, widgets, gestures, local privacy features, and backup/restore.
- Explicit exclusions and security boundaries documented.

## A2 — Read-only repository and implementation reconciliation

**Status: Complete**

Inspect and record:
- Repository tree, default branch, commit history, and current baseline SHA.
- Existing build scripts, Gradle wrapper, plugin/dependency versions, SDK configuration, and CI.
- Manifest declarations, package visibility, HOME/LAUNCHER intent handling, and Android compatibility.
- Existing source implementation versus product requirements.
- License, README, contribution/security documentation, and repository metadata.
- Build/test reproducibility and any existing failures.

Output: [A2 reconciliation report](a2-reconciliation.md), [ADR-0006](decisions/0006-a2-platform-and-build-baseline.md), and the frozen [A3 implementation ledger](a3-implementation-ledger.md). No application source/build files were changed during inspection.

## A3 — Implementation

**Status: A3.1 verified; A3.2 implementation committed, verification pending**

Frozen implementation sequence: see [A3 implementation ledger](a3-implementation-ledger.md). A3.1 source foundation is committed; see [build foundation](build-foundation.md).
1. Stable launcher entry point and correct HOME role behavior — implemented on `main`; explicit RoleManager request and system settings path; instrumentation pending.
2. App catalog with activity-level launcher entries and real app icons.
3. Home layout model, grid, dock, and persistence.
4. App drawer and local search.
5. Theme system and icon customization.
6. Widget host lifecycle and resize/configuration behavior.
7. Gesture mapping and settings.
8. Privacy controls with accurate limits.
9. Versioned encrypted local backup/restore.
10. Accessibility, performance, and resilience polish.

## A4 — Exact-SHA verification

**Status: No evidence yet**

Required evidence:
- Exact candidate SHA.
- Reproducible Gradle build result.
- Unit and instrumented test results where applicable.
- Manifest and permission audit.
- Package visibility/app discovery tests.
- Launcher role and HOME intent tests.
- Widget and gesture tests on supported API/device targets.
- Backup/restore and malformed-file tests.
- APK identity and checksum if an artifact is produced.

A test is not passed until its actual result is recorded.

## A5 — Deployment/release

**Status: Prohibited; separate authorization required**

No installation on the user's phone, public release, distribution, production deployment, or release publication is authorized by the current instruction. A4 completion does not automatically authorize A5.


## A2 baseline evidence

- Inspected `main` baseline: `dcde73a6dbe5c6f4ba8b2faedcc38f89e7aa701a`
- A2 report: [a2-reconciliation.md](a2-reconciliation.md)
- Frozen A3 ledger: [a3-implementation-ledger.md](a3-implementation-ledger.md)
- A3.1 verified at source SHA `155e419e120dcf17b348d6ca5aad28e34f7b555b`; workflow run `46261452640` passed unit tests and debug assembly. A3.2+ not started. Deployment/release remains prohibited.
