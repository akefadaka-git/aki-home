# ADR-0010 — Android HOME intent and user-controlled default selection

- **Status:** Accepted
- **Date:** 2026-11-29
- **Scope:** A3.2 Android launcher entry and default-home selection
- **Authority:** Owner's explicit A3.2 instruction

## Context

Aki Home must be discoverable by Android as a home-screen launcher while preserving the user's current launcher unless the user explicitly chooses Aki Home. Merely installing or opening Aki Home must not modify Android's default-home role.

## Decision

1. Register the exported `MainActivity` for `ACTION_MAIN` with `CATEGORY_HOME` and `CATEGORY_DEFAULT`, while retaining a separate `CATEGORY_LAUNCHER` filter for the app icon.
2. Query `RoleManager.ROLE_HOME` to report whether Aki Home currently holds the default-home role.
3. Request the HOME role only in response to the user's explicit **Choose Aki Home as default** button press, using `RoleManager.createRequestRoleIntent`.
4. Provide a separate **Manage default home app** action that opens Android's HOME settings, with the system default-app settings page as fallback.
5. Refresh role state after the system flow returns and whenever the activity resumes.
6. Do not add privileged permissions, broad package visibility, network access, or background role changes.

## Safety and UX invariants

- Install, first launch, and ordinary HOME activity startup never request or acquire the role.
- A user cancellation or denial leaves the existing default launcher unchanged.
- Aki Home reports role ownership from Android's `RoleManager`; it does not infer selection from local preferences.
- The user can return to Android settings and choose another launcher at any time.

## Verification plan

- Resolve an implicit `ACTION_MAIN` + `CATEGORY_HOME` + `CATEGORY_DEFAULT` intent to `MainActivity`.
- Launch `MainActivity` and assert the app's HOME role state is unchanged by opening it.
- Run unit tests, debug assembly, and Android instrumentation tests on an emulator.
- Inspect the final manifest for only the normal HOME and LAUNCHER intent filters and no new permissions.

## Implementation evidence

Implementation is committed on `main`. Exact candidate SHA and CI result are pending; no physical-device installation, default-launcher change, deployment, or release is authorized.
