# ADR-0003 — UX, visual system, and interaction

- **Status:** Accepted design direction; detailed tokens and flows provisional
- **Decision class:** UX/product behavior
- **Recorded:** 2026-11-29

## Visual direction

- Futuristic, adaptive, customizable.
- AMOLED-friendly midnight/dark foundation.
- Electric blue, neon violet, and cyber teal as candidate accent colors.
- Glass-like surfaces used selectively; preserve legibility and performance.
- Motion should be purposeful and configurable, with a reduced-motion option.

Exact color tokens, typography, spacing, iconography, and animation durations remain open for A2/A3 design specification.

## Home layout presets

Initial preset concepts:

1. Classic
2. Minimal
3. Dashboard
4. Futuristic
5. Freeform

Provisional configuration ranges:
- Columns: 3–10.
- Rows: 4–12.
- Dock items: 0–10.

These are design targets, not verified device limits. Validate screen sizes, density, font scaling, and widget constraints before freezing.

## App discovery and search

Search should operate locally over launcher-visible applications and supported settings shortcuts. Support aliases and fuzzy matching. Optional file search must be separately permissioned and user-enabled. No remote search service.

## Widgets and gestures

Widgets use Android's supported AppWidgetHost APIs. Gestures are user-configurable and must expose clear action mappings, avoid accidental destructive actions, and respect Android system gesture conflicts.

## Accessibility and usability

- Support system font scaling and adequate touch targets.
- Maintain contrast and readable labels.
- Provide clear empty, loading, permission-denied, and error states.
- Do not rely on color alone to convey state.
- Provide reduced-motion behavior.
- Preserve a usable experience when widgets or icon packs are unavailable.

## Open UX decisions

Detailed onboarding, default layout, search placement, app drawer navigation, edit-mode affordances, gesture defaults, icon pack compatibility, and widget resizing behavior must be specified and validated before their implementation is treated as frozen.
