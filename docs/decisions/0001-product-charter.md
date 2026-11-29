# ADR-0001 — Aki Home product charter

- **Status:** Accepted as A1 product direction
- **Decision class:** Product scope
- **Recorded:** 2026-11-29
- **Authority:** User-approved project direction in conversation
- **Implementation status:** Not evidence of implementation

## Decision

Aki Home is an independent native Android launcher/home-screen environment. Its purpose is to provide a customizable, adaptive, futuristic Android home experience with local app discovery, widgets, gestures, privacy-conscious local controls, and user-controlled backup/restore.

The product is a launcher application, not a replacement operating system.

## Product principles

1. Offline-first and local-only by default.
2. User control over layout, appearance, navigation, and launcher behavior.
3. Useful local discovery without remote search dependencies.
4. Privacy by minimization: request only permissions needed for a feature the user enables.
5. Honest security boundaries: launcher-level hiding or gating must not be represented as OS-level enforcement.
6. Accessibility, responsiveness, and performance on ordinary Android devices.
7. No paid service dependency as a project requirement.

## Included v1 capability areas

- Home screen and multiple layout presets.
- App drawer and local app catalog.
- Local smart application search, aliases, and fuzzy matching.
- Themes and icon customization.
- Android widgets through supported host APIs.
- Configurable gestures and shortcuts.
- Launcher settings center.
- Local privacy features with explicit limitations.
- Versioned local backup and restore.

## Excluded v1 capability areas

- Cloud accounts or synchronization.
- Remote AI or network-dependent assistant functions.
- Online theme marketplace.
- Advertising, tracking, or telemetry.
- Remote administration.
- Root-dependent functionality.
- Replacing the Android/Samsung lock screen, notification shade, or privileged system UI.

## Product identity

The product name is **Aki Home**. It is an Aki Digital Studio product. IROKA is not a user-facing product identity, branding element, or required runtime dependency for Aki Home.

## Acceptance direction

A1 is considered established for product direction. Detailed implementation requirements, Android API compatibility, permissions, package visibility, performance, and device behavior must be reconciled in A2 before they are frozen for implementation.

## Consequences

- Features must work without a network connection unless a future, separately approved decision changes scope.
- No INTERNET permission is expected for the v1 baseline.
- Android platform limitations must be documented rather than hidden behind marketing claims.
- Any material scope change must be recorded as a new decision with rationale and impact.
