# Aki Home roadmap

## A1 — Assessment and product direction

<badge>Established</badge>

- Independent native Android launcher.
- Offline-first/local-only baseline.
- Customizable home, app drawer, local search, themes/icons, widgets, gestures, local privacy features, and backup/restore.
- Explicit exclusions and security boundaries documented.

## A2 — Read-only repository and implementation reconciliation

<badge color="warning">Pending</badge>

Inspect and record:
- Repository tree, default branch, commit history, and current baseline SHA.
- Existing build scripts, Gradle wrapper, plugin/dependency versions, SDK configuration, and CI.
- Manifest declarations, package visibility, HOME/LAUNCHER intent handling, and Android compatibility.
- Existing source implementation versus product requirements.
- License, README, contribution/security documentation, and repository metadata.
- Build/test reproducibility and any existing failures.

Output: an A2 reconciliation ledger with exact paths, evidence, gaps, risks, and a frozen implementation sequence. No implementation changes during A2.

## A3 — Implementation

<badge color="warning">Not started / gated by A2</badge>

Candidate implementation sequence, subject to A2 freeze:
1. Stable launcher entry point and correct HOME role behavior.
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

<badge color="warning">No evidence yet</badge>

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

<badge color="danger">Prohibited — separate authorization required</badge>

No installation on the user's phone, public release, distribution, production deployment, or release publication is authorized by the current instruction. A4 completion does not automatically authorize A5.
