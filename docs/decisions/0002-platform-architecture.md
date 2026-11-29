# ADR-0002 — Android platform and architecture

- **Status:** Accepted direction; detailed choices provisional pending A2
- **Decision class:** Technical architecture
- **Recorded:** 2026-11-29

## Platform

- Native Android application.
- Kotlin language.
- Jetpack Compose UI.
- Modular MVVM/repository architecture.
- Provisional minimum SDK: API 29.
- Provisional compile/target SDK: API 36.
- Primary reference device: Samsung SM-A165F/DS running Android 17 / One UI 9 (device compatibility must be verified, not assumed).

SDK levels and dependency versions are not frozen until A2 dependency and build reconciliation.

## Proposed module boundaries

The following are logical boundaries; A2 must determine whether each should be a separate Gradle module or a package within a smaller module structure.

- `launcher-shell`: HOME activity, lifecycle, system integration.
- `home-engine`: page model, grid, placement, and layout state.
- `app-catalog`: installed launcher activities and app metadata.
- `app-drawer`: app browsing and sorting.
- `search-engine`: local query, aliases, and fuzzy matching.
- `theme-engine`: colors, typography, surfaces, and theme state.
- `icon-engine`: icon packs and per-app icon overrides.
- `widget-host`: AppWidgetHost integration and widget lifecycle.
- `gesture-engine`: configurable gestures and action dispatch.
- `privacy-engine`: launcher-level hiding and optional local access gates.
- `backup-engine`: export, validation, preview, and restore.
- `settings-center`: user configuration.
- `core-data`: Room/DataStore abstractions and repositories.
- `platform-android`: Android-specific adapters and capability checks.

Avoid premature module proliferation. A2 should choose the smallest maintainable module layout that preserves these boundaries.

## Local persistence

- Room is the proposed store for structured launcher data.
- DataStore is the proposed store for preferences.
- Android Keystore may protect cryptographic keys where supported.
- No remote database or cloud storage is required.

## Android integration

- Use PackageManager launcher intent queries for app discovery.
- Use AppWidgetHost/AppWidgetHostView for supported widgets.
- Use ShortcutManager and supported launcher shortcuts where appropriate.
- Use BiometricPrompt only for explicit local authentication flows.
- Use Android's system document picker for user-selected backup destinations and sources.

## Package visibility

Do not add `QUERY_ALL_PACKAGES` by default. Use narrowly scoped launcher intent queries and validate behavior against current Android package-visibility rules and Play policy requirements before any distribution decision.

## Network boundary

No mandatory network access. No cloud API, remote AI endpoint, telemetry endpoint, or analytics SDK is part of the approved v1 direction. Any future network capability requires a new decision, threat/privacy assessment, and explicit scope approval.

## Provisional performance goals

Design for ordinary Android devices, including lower-memory devices. Avoid expensive continuous background work and unnecessary recomposition. Numeric performance budgets, memory ceilings, startup targets, and test devices remain open for A2 measurement and approval.
