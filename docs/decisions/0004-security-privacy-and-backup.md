# ADR-0004 — Security, privacy, and local backup

- **Status:** Accepted boundaries; implementation design pending A2
- **Decision class:** Security/privacy
- **Recorded:** 2026-11-29

## Privacy baseline

- Offline-first, local-only by default.
- No mandatory INTERNET permission.
- No telemetry, advertising, tracking, cloud account, or remote administration in v1.
- Request permissions only when a user enables a feature that needs them.
- Explain why a permission is needed and what local data it exposes.

## Launcher-level protection boundaries

- Hiding an app only removes it from Aki Home's launcher presentation. It does not uninstall the app or prevent launching it through Android settings, another launcher, deep links, or other system surfaces.
- A launcher PIN or protected folder is not equivalent to OS-level application sandbox enforcement.
- Do not claim antivirus, anti-theft, device-admin, firewall, or system-wide malware protection.
- Do not request device-admin, accessibility, usage access, or broad package visibility unless a separately approved feature has a documented necessity and threat assessment.

## Authentication and cryptography

Android Keystore and BiometricPrompt are candidate platform facilities for local protection. Their exact use, fallback behavior, lockout behavior, and key lifecycle require a separate threat model and A2 technical assessment. Do not invent a recovery path that silently bypasses user-controlled protection.

## Backup and restore

- Backups are local and user-initiated.
- Use a versioned format.
- Encrypt backup content using a user-controlled passphrase and an established cryptographic construction selected after security review.
- Verify integrity before restore.
- Preview restore contents and conflicts before applying changes.
- Do not export reusable authentication secrets.
- Widget configuration/state may not be portable across devices or widget providers; disclose this limitation.
- Use the system document picker rather than broad filesystem access.

## Security acceptance requirements

Before claiming backup security, document algorithms, key derivation parameters, nonce/IV handling, authentication/integrity, versioning, malformed-input handling, rollback behavior, and test vectors. Before claiming launcher protection, test bypass paths and state precisely what is and is not protected.
