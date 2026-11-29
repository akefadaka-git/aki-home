# A3 implementation ledger — frozen scope

- **Status:** Frozen for A3 entry
- **Freeze date:** 2026-11-29
- **Repository:** `akefadaka-git/aki-home`
- **Inspected A2 baseline SHA:** `dcde73a6dbe5c6f4ba8b2faedcc38f89e7aa701a`
- **A2 report:** [Read-only reconciliation](a2-reconciliation.md)
- **Architecture decision:** [ADR-0006](decisions/0006-a2-platform-and-build-baseline.md)
- **Branch:** Existing `main` only
- **Deployment/release:** Prohibited; separate A5 authorization required

This ledger freezes the authorized implementation scope derived from A1 and A2. It is not evidence that any implementation item is complete. Changes to scope, package identity, permissions, network behavior, security model, or delivery gates require a new decision record.

## 1. Frozen product constraints

- Product: Aki Home, an independent native Android launcher.
- Branding: Aki Home / Aki Digital Studio. IROKA must not appear as end-user branding or be a required runtime dependency.
- Offline-first/local-only. No cloud account, sync, remote AI, telemetry, analytics, advertising, or mandatory network.
- No `INTERNET` permission in v1.
- No root, device-admin, accessibility-service, usage-access, or broad package visibility permissions in the baseline.
- No replacement of Android/Samsung lock screen, notification shade, or privileged system UI.
- Launcher-level hide/PIN features must disclose their limits and must not claim OS-level enforcement.
- User-controlled local backup/restore; no reusable authentication secrets in backups.
- Accessibility, reduced motion, readable contrast, system font scaling, and lower-memory device behavior are acceptance requirements.
- No paid service or paid CI dependency.
- No deployment, device installation, publication, or release during A3/A4.

## 2. Frozen build and repository foundation

1. Establish a single Gradle Android application module `:app`.
2. Use Kotlin, Jetpack Compose, Gradle Kotlin DSL, and a committed Gradle wrapper.
3. Use `compileSdk = 37`, `targetSdk = 37`, and provisional `minSdk = 29`.
4. Pin compatible stable Gradle, Android Gradle Plugin, Kotlin, Compose, and JDK versions; document the selected matrix.
5. Add a root `.gitignore` for Android/Gradle/IDE/build outputs and local secrets.
6. Add free GitHub Actions CI for build and tests. It must not publish or deploy.
7. Keep the current `main` branch; do not create a branch.
8. Use a provisional namespace only if required to bootstrap the app; do not treat it as final package identity until uniqueness and owner confirmation.
9. Do not add a LICENSE file until the owner selects a license.

## 3. Frozen implementation sequence and acceptance criteria

### A3.1 — Build foundation

**Work**
- Create Gradle settings, root build configuration, version catalog, app module build configuration, wrapper, and Android manifest.
- Create minimal Compose activity and application theme.
- Establish reproducible debug build and CI.

**Implementation status:** Verified on exact source SHA `155e419e120dcf17b348d6ca5aad28e34f7b555b`; workflow run `46261452640` passed. See [A3.1 build foundation](build-foundation.md), [ADR-0007](decisions/0007-build-toolchain.md), and [ADR-0008](decisions/0008-stable-agp-correction.md), and [ADR-0009](decisions/0009-compose-bom-api-compatibility.md).

**Pinned toolchain:** AGP 9.5.1; Gradle 9.8.2; JDK 17; Kotlin/Compose compiler 2.4.20; Compose BOM 2026.09.00; Activity Compose 1.13.0. See [ADR-0008](decisions/0008-stable-agp-correction.md).

**Acceptance**
- Wrapper invokes the pinned Gradle 9.8.2 distribution and validates the configured SHA-256.
- `:app:assembleDebug` succeeds in CI (run `46261452640`).
- Kotlin compilation and Compose setup succeed (run `46261452640`).
- Manifest contains no INTERNET permission, no QUERY_ALL_PACKAGES, and no unapproved privileged permissions.
- Build configuration exposes API 37 target and API 29 provisional minimum.
- `:app:testDebugUnitTest` passes in CI (run `46261452640`).
- CI performs build/test only; no artifact publication or deployment.

### A3.2 — Launcher entry and default-home flow

**Work**
- Implement the HOME activity and supported HOME intent filter.
- Provide an explicit user-controlled default-home selection path.
- Preserve normal Android navigation and lifecycle behavior.

**Acceptance**
- Android resolves Aki Home as an eligible HOME app.
- User can select and later leave Aki Home using supported system settings/role flows.
- App never silently changes the default launcher.
- HOME launch and fallback behavior are instrumented.

### A3.3 — Activity-level app catalog and app drawer

**Work**
- Query launchable activities through narrowly scoped PackageManager intent queries.
- Store component/activity identity, package identity, label, and icon.
- Exclude Aki Home's own entry where appropriate.
- Build app drawer browsing, sorting, and launch handling.

**Acceptance**
- Multiple launchable activities from one package are not collapsed incorrectly.
- App labels/icons render from Android metadata.
- Launch invokes the selected component.
- Empty, unavailable, disabled, and profile-restricted entries are handled without crashing.
- No broad package enumeration permission is added.

### A3.4 — Home layout engine and persistence

**Work**
- Implement pages, grid placement, dock, drag/reorder, and layout presets.
- Start with Classic, Minimal, Dashboard, Futuristic, and Freeform preset concepts.
- Support provisional columns 3–10, rows 4–12, dock items 0–10.
- Persist layout and preferences locally.

**Acceptance**
- User can add, move, remove, and reorder launcher items.
- Layout survives process restart and device reboot.
- Invalid/out-of-bounds placement is rejected or safely normalized.
- Grid and dock adapt to display size, density, and font scaling.

### A3.5 — Search and settings

**Work**
- Local app search with case-insensitive matching, aliases, and fuzzy matching.
- Settings center for layout, theme, icon, gesture, widget, privacy, and backup controls.
- File search remains out of baseline unless separately permissioned and approved.

**Acceptance**
- Search is local, deterministic, responsive, and works offline.
- No remote request or analytics event is generated.
- Settings reflect persisted values and expose clear validation/error states.

### A3.6 — Visual system, themes, and icons

**Work**
- Implement midnight/AMOLED foundation and candidate electric-blue, neon-violet, and cyber-teal accents.
- Add theme state, icon customization, and a polished launcher home/app drawer.
- Implement reduced-motion and accessibility behavior.

**Acceptance**
- Text and controls remain legible at system font scales.
- Contrast, touch targets, and semantic descriptions are validated.
- Motion can be reduced/disabled.
- UI is dynamic and interactive, not static placeholder text.

### A3.7 — Gestures and shortcuts

**Work**
- Add user-configurable gestures and supported launcher shortcuts.
- Resolve conflicts with Android system edge gestures.

**Acceptance**
- Gesture-to-action mappings are visible and editable.
- Destructive or privacy-sensitive actions require appropriate confirmation/authentication.
- System navigation remains usable.

### A3.8 — Widget host

**Work**
- Integrate AppWidgetHost and AppWidgetHostView.
- Handle provider discovery, binding permission, configuration, resize, host lifecycle, and removal.

**Acceptance**
- Widgets bind only through supported Android flows.
- Widget IDs and placement survive relaunch.
- Missing provider, revoked permission, configuration cancellation, and widget crash states are handled.
- Widget state portability limitations are disclosed.

### A3.9 — Privacy controls and local backup/restore

**Work**
- Implement only launcher-level hiding/optional gates with explicit disclosure.
- Design and record backup cryptography before coding encrypted backup.
- Implement versioned user-initiated local backup, integrity verification, preview, and restore using the system document picker.

**Acceptance**
- No claim of OS-level enforcement or antivirus/anti-theft capability.
- Backup excludes reusable authentication secrets.
- Wrong passphrase, tampering, malformed input, unsupported versions, partial writes, and restore conflicts fail safely.
- Security test vectors and algorithm/KDF/nonce/integrity decisions are recorded.

### A3.10 — Resilience and performance

**Work**
- Add unit and instrumented coverage, crash-safe state handling, performance profiling, accessibility checks, and device compatibility fixes.

**Acceptance**
- No known crash in core launch, app discovery, search, layout, settings, or widget lifecycle.
- Startup, memory, scrolling, and recomposition are measured rather than guessed.
- API 29 compatibility and Android 17/API 37 behavior are tested.
- Samsung SM-A165F/DS physical-device evidence is collected only when the user explicitly authorizes device installation/testing.

## 4. Required test coverage

- Unit tests for app catalog mapping, search ranking, layout constraints, persistence serialization, and backup parser.
- Instrumented tests for HOME intent resolution, default-home flow, PackageManager discovery, component launch, widget lifecycle, and activity recreation.
- Manifest/permission audit.
- Offline test with network disabled.
- Accessibility and font-scale checks.
- API 29 minimum compatibility test and API 37 target test.
- Physical Samsung test evidence when separately authorized.

## 5. Explicitly deferred

- Final package/application ID until uniqueness and owner confirmation.
- License selection.
- Exact visual tokens, final logo/launcher icon, and detailed onboarding.
- Numeric performance budgets until measured.
- Backup algorithms, KDF parameters, and recovery semantics until dedicated security ADR.
- Any network feature or broad permission.
- Cloud sync, remote AI, ads, analytics, remote admin, root, lock-screen/shade replacement.
- Public release, installation, distribution, and deployment.

## 6. A3 change control

- Implement in the order above unless a dependency requires a documented reorder.
- Keep changes narrowly scoped and commit each coherent unit.
- Update the decision register for material decisions.
- Do not fabricate test evidence.
- If a frozen acceptance criterion proves infeasible, stop that item, document evidence and alternatives, and obtain a new decision before changing scope.
- No independent review during A2/A3/A4; independent review belongs immediately before A5 only if required by the release gate.

## 7. Phase status

- A2 read-only inspection: complete.
- A2 findings: recorded in `docs/a2-reconciliation.md`.
- A3 ledger: frozen by this document.
- A3.1 build foundation: verified; workflow run `46261452640` passed unit tests and debug assembly.
- A3.2 HOME entry/default-home selection: implemented; exact-SHA CI and instrumentation result pending.
- A3.2 and later implementation: not started.
- A4 verification: pending A3.1 exact-SHA CI evidence and later feature-level verification.
- A5 deployment/release: prohibited.
