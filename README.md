# Aki Home

**An independent, offline-first Android home-screen launcher built for deep personalization, useful app discovery, and privacy-respecting local control.**

Aki Home is a native Android launcher project. It provides a customizable home screen and app-launching experience; it is not an operating-system replacement and does not claim privileged control over Android or Samsung system surfaces.

## Product direction

- Futuristic, adaptive, highly customizable launcher experience.
- Offline-first and local-only by default.
- Multiple home layouts, smart local app search, themes, icon customization, widgets, and configurable gestures.
- Local privacy features with clearly documented Android security boundaries.
- User-controlled local backup and restore.
- No cloud accounts, cloud sync, remote AI, telemetry, advertising, or mandatory network access in v1.

## Platform and architecture

- Native Android; Kotlin and Jetpack Compose.
- Single Android app module initially, with clear MVVM/repository package boundaries.
- Local persistence selected by need; Room/DataStore are candidate tools, not mandatory dependencies.
- Android PackageManager for launcher activity discovery.
- AppWidgetHost for Android widgets.
- Android Keystore and BiometricPrompt for supported local protection flows.
- System document picker for user-directed backup and restore.
- Provisional minimum API 29; compile/target API 37. Pinned build stack: AGP 9.5.1, Gradle 9.8.2, JDK 17, Kotlin 2.4.20, Compose BOM 2026.09.00.

## Project governance

The project follows gated delivery:

1. **A1 — Assessment and specification:** define scope, constraints, and decisions.
2. **A2 — Read-only reconciliation:** inspect the repository, environment, dependencies, and implementation baseline; freeze the implementation ledger.
3. **A3 — Implementation:** implement only authorized, frozen scope.
4. **A4 — Exact-SHA verification:** build, test, inspect, and record evidence against the exact commit.
5. **A5 — Deployment/release:** separate explicit gate. No deployment, installation, publication, or release is authorized by the current project instruction.

Every material product, architecture, security, UX, and delivery decision must be recorded in `docs/decisions/` and indexed in `docs/decision-log.md`. Superseded decisions remain in history; changes require a new decision record rather than silently rewriting history.

## Current status

- A1 product direction: established from the project specification.
- A2 read-only repository reconciliation: complete; findings recorded in [A2 report](docs/a2-reconciliation.md).
- A3.1 build foundation: verified on exact source SHA `155e419e120dcf17b348d6ca5aad28e34f7b555b`; workflow run [46261452640](https://github.com/akefadaka-git/aki-home/actions/runs/46261452640) passed unit tests and debug assembly.
- A3.2 HOME intent registration and explicit default-home selection: implemented; exact-SHA CI and emulator instrumentation verification pending.
- A3.1 CI: workflow run [46261452640](https://github.com/akefadaka-git/aki-home/actions/runs/46261452640) passed unit tests and debug assembly.
- A5 deployment/release: prohibited until separately authorized.

See:
- [Product charter](docs/decisions/0001-product-charter.md)
- [Architecture decisions](docs/decisions/0002-platform-architecture.md)
- [UX and behavior decisions](docs/decisions/0003-ux-and-interaction.md)
- [Security and privacy decisions](docs/decisions/0004-security-privacy-and-backup.md)
- [Project governance](docs/decisions/0005-project-governance.md)
- [A2 reconciliation](docs/a2-reconciliation.md)
- [A3 implementation ledger](docs/a3-implementation-ledger.md)
- [A2 platform/build decision](docs/decisions/0006-a2-platform-and-build-baseline.md)
- [Initial A3.1 build-toolchain decision](docs/decisions/0007-build-toolchain.md)
- [Stable AGP correction](docs/decisions/0008-stable-agp-correction.md)
- [Compose/API 37.0 compatibility correction](docs/decisions/0009-compose-bom-api-compatibility.md)
- [A3.1 build foundation](docs/build-foundation.md)
- [Roadmap and acceptance criteria](docs/roadmap.md)
- [Decision register](docs/decision-log.md)

## Non-goals for v1

Replacing Android, the lock screen, notification shade, or privileged system UI; root access; cloud synchronization; user accounts; remote administration; online theme stores; advertising/tracking; and remote AI services.

## Status discipline

Do not describe a feature as implemented, tested, secure, or production-ready without repository evidence and an exact commit SHA. Do not claim a build or device test passed unless the corresponding run/device evidence is recorded.
