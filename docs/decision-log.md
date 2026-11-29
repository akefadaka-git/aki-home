# Aki Home decision register

This file is the index of durable project decisions. Each material decision must have a record under `docs/decisions/` and an entry here.

| ID | Subject | Status | Record |
|---|---|---|---|
| ADR-0001 | Product charter, scope, and identity | Accepted A1 direction | [0001](decisions/0001-product-charter.md) |
| ADR-0002 | Android platform and architecture | Original direction retained; provisional build/module details refined by ADR-0006 | [0002](decisions/0002-platform-architecture.md) |
| ADR-0003 | UX, visual system, and interaction | Accepted design direction; detailed tokens/flows provisional | [0003](decisions/0003-ux-and-interaction.md) |
| ADR-0004 | Security, privacy, and backup boundaries | Accepted boundaries; implementation design deferred to dedicated security decisions in A3 | [0004](decisions/0004-security-privacy-and-backup.md) |
| ADR-0005 | Phase gates, evidence, and release governance | Accepted | [0005](decisions/0005-project-governance.md) |
| ADR-0006 | A2 Android platform and build baseline | Accepted for A3; min SDK/namespace provisional | [0006](decisions/0006-a2-platform-and-build-baseline.md) |
| ADR-0007 | Initial Android build toolchain | Superseded in part by ADR-0008 | [0007](decisions/0007-build-toolchain.md) |
| ADR-0008 | Stable Android Gradle Plugin correction | Accepted and CI-verified; Compose BOM pin superseded by ADR-0009 | [0008](decisions/0008-stable-agp-correction.md) |
| ADR-0009 | Compose BOM compatibility with API 37.0 | Accepted and CI-verified; BOM 2026.09.00 passes API 37.0 build | [0009](decisions/0009-compose-bom-api-compatibility.md) |
| ADR-0010 | Android HOME intent and user-controlled default selection | Accepted; implementation committed; exact-SHA verification pending | [0010](decisions/0010-home-role-selection.md) |

## Recording rule

Add a new numbered decision record for every material change. Include:
- Context and problem.
- Decision and status (proposed, accepted, superseded, or rejected).
- Rationale and alternatives considered.
- Consequences and affected modules.
- Security/privacy implications where relevant.
- Validation plan and exact evidence when implemented.
- Date and authority/source of approval.

A discussion, suggestion, or unverified assumption is not an accepted decision. Preserve the historical record when a decision is superseded.


## Template

Use [the decision record template](decision-template.md) for every new material decision. Do not overwrite or delete historical accepted/rejected records; supersede them with a new ADR.


## Phase evidence

- [A2 read-only repository reconciliation](a2-reconciliation.md) — complete; inspected baseline `dcde73a6dbe5c6f4ba8b2faedcc38f89e7aa701a`.
- [Frozen A3 implementation ledger](a3-implementation-ledger.md) — implementation scope and acceptance criteria.
- [A3.1 build foundation](build-foundation.md) — source foundation and pinned toolchain; CI verification pending.
