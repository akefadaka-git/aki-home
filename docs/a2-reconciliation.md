# A2 — Read-only repository reconciliation

- **Status:** Complete
- **Inspection date:** 2026-11-29
- **Repository:** `akefadaka-git/aki-home`
- **Default branch:** `main`
- **Inspected baseline SHA:** `dcde73a6dbe5c6f4ba8b2faedcc38f89e7aa701a`
- **Scope:** Read-only inspection of GitHub repository metadata, branch/ref, recursive Git tree, commit history, existing documents, workflows, issues, pull requests, tags, releases, and available branch protection metadata.
- **Code mutation during inspection:** None. This report is a documentation artifact recording the inspected baseline.

## 1. Repository identity and settings

| Property | Observed value |
|---|---|
| Full name | `akefadaka-git/aki-home` |
| Visibility | Public |
| Default branch | `main` |
| Branches observed | `main` only |
| Branch protection metadata | `protected: false` |
| Repository description | Set to the Aki Home offline-first Android launcher description |
| Repository archived/disabled | No / No |
| Issues enabled | Yes |
| Pull requests enabled | Yes |
| License metadata | None |
| Homepage | None |
| Topics | None |

The GitHub branch-protection detail endpoint was not readable by the connected integration. The branch listing itself reports `protected: false`; no rulesets were returned. Do not infer settings that were not visible.

## 2. Git history and tree

The inspected `main` head was `dcde73a6dbe5c6f4ba8b2faedcc38f89e7aa701a`. The repository history contained 12 commits: the initial README commit followed by project overview and decision-document commits.

The recursive tree was complete (`truncated: false`) and contained 11 tree entries: 9 files and 2 directories.

Tracked files at the inspected baseline:

- `README.md`
- `docs/decision-log.md`
- `docs/decision-template.md`
- `docs/roadmap.md`
- `docs/decisions/0001-product-charter.md`
- `docs/decisions/0002-platform-architecture.md`
- `docs/decisions/0003-ux-and-interaction.md`
- `docs/decisions/0004-security-privacy-and-backup.md`
- `docs/decisions/0005-project-governance.md`

The initial commit created only a one-line README. No Android source or build implementation exists in the inspected history.

## 3. Implementation inventory

| Area | Observed state | Reconciliation result |
|---|---|---|
| Android app module | Absent | Must be created in A3 |
| Kotlin source | Absent | Must be created in A3 |
| Android manifest | Absent | Must be created in A3 |
| Gradle settings/build files | Absent | Must be created in A3 |
| Gradle wrapper | Absent | Must be generated and committed in A3 |
| Version catalog | Absent | Must be created in A3 |
| Resources, icons, themes | Absent | Must be created in A3 |
| Unit tests | Absent | Must be created with implementation |
| Instrumented tests | Absent | Must be created with platform integration |
| `.gitignore` | Absent | Add in A3 foundation |
| `.github/workflows/` | Absent | Add free GitHub Actions CI in A3 |
| LICENSE | Absent | Owner decision remains open; do not invent a license |
| CONTRIBUTING / SECURITY policy | Absent | Add when project contribution and disclosure process is defined |

There is no existing application behavior, build configuration, dependency graph, manifest permission set, or test suite to reconcile. No build or test was attempted because the repository does not contain a Gradle project or Android source.

## 4. GitHub automation and collaboration inventory

- Workflow run query returned zero workflow runs.
- No workflow files were present in the complete tree.
- No tags or releases were returned.
- Issue query returned an empty list.
- Pull request query returned an empty list.
- Only `main` was listed; no feature branch was created.
- Branch metadata reported `protected: false`.

Consequences:
- CI must be established as part of the A3 foundation.
- There is no existing test or release pipeline to preserve.
- Main-branch protection is a known repository governance gap. It was not changed during A2.
- No deployment/release configuration was found or invoked.

## 5. A1 decision reconciliation

The inspected decision documents consistently describe Aki Home as:
- An independent native Android launcher, not an OS replacement.
- Offline-first and local-only by default.
- A customizable launcher with app discovery/search, layouts, themes/icons, widgets, gestures, local privacy features, and local backup/restore.
- Not dependent on cloud accounts, remote AI, telemetry, advertising, or mandatory network access.
- Separate from IROKA as a product identity and required runtime dependency.

The architecture ADR's API 36 target was explicitly provisional. Current Android platform documentation identifies Android 17 as API level 37, so the A3 build baseline is updated by ADR-0006 to compile/target API 37. Minimum API 29 remains a provisional compatibility floor and must be tested before it is treated as a supported-device commitment.

## 6. A2 findings and risks

1. **No implementation baseline:** A3 is a greenfield Android foundation, not a continuation or repair of existing app code.
2. **No reproducible build:** No Gradle wrapper, build scripts, dependency versions, or SDK declarations exist.
3. **No automated verification:** No tests or GitHub Actions workflow exist.
4. **No license decision:** The public repository has no license file or license metadata. Do not add a license without owner approval.
5. **No package namespace decision:** The Android application ID/namespace has not yet been committed. A3 may use a clearly marked provisional namespace until the owner confirms it before any external distribution.
6. **No branch protection:** The main branch is reported unprotected. No settings were changed during A2.
7. **Platform compatibility unverified:** API 29 minimum support, Android 17/API 37 behavior, and Samsung-specific launcher/widget behavior require build and device evidence.
8. **Security features not designed:** Local authentication, encryption, backup key derivation, restore validation, and launcher-level hiding need dedicated threat and implementation review before being represented as protective controls.

## 7. A2 exit criteria

| Criterion | Result |
|---|---|
| Repository identity/default branch confirmed | Pass |
| Baseline SHA recorded | Pass |
| Complete recursive tree inspected | Pass |
| Commit history inspected | Pass |
| Existing app/build/test/CI inventory completed | Pass |
| Existing docs reconciled against A1 | Pass |
| Open risks and decisions identified | Pass |
| No app source/build mutations during inspection | Pass |
| A3 implementation ledger prepared | Recorded separately in `docs/a3-implementation-ledger.md` |

**A2 disposition:** Complete. The implementation ledger is frozen as a documentation baseline. A3 work must follow that ledger and record any material deviation as a new decision before implementation.
