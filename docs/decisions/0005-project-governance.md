# ADR-0005 — Project governance and evidence rules

- **Status:** Accepted
- **Decision class:** Delivery governance
- **Recorded:** 2026-11-29

## Phase gates

1. **A1 — Assessment/specification/freeze:** product direction and constraints.
2. **A2 — Read-only reconciliation:** inspect current repository, branches, files, dependencies, build configuration, and implementation baseline. Record gaps and freeze the authorized work ledger.
3. **A3 — Implementation:** make only changes authorized by the A2 ledger, on the existing `main` branch unless the user explicitly approves another branch.
4. **A4 — Exact-SHA verification:** run builds and tests against the exact candidate SHA; record commands, workflow/run identifiers, test outcomes, artifacts, and checksums.
5. **A5 — Deployment/release:** separate explicit authorization gate.

## Current authorization

- Repository documentation and decision-record creation are authorized.
- Repository default branch is `main`.
- No new branch is authorized by this instruction.
- No deployment, production mutation, device installation, public release, or distribution is authorized.
- A successful build or CI run does not itself authorize deployment.

## Evidence discipline

Every project update must prioritize:
1. Progress report and percentage complete.
2. Deployment/release readiness.
3. Blockers.
4. Immediate next step.
5. Exact evidence: commit SHA, workflow/run ID, test command/result, artifact identity/checksum, and device details as applicable.

Never invent a SHA, workflow run, test result, artifact, checksum, or device outcome. Distinguish source changes from verified behavior.

## Decision recording

- Record every material product, UX, architecture, privacy/security, dependency, testing, and release decision in `docs/decisions/`.
- Index each record in `docs/decision-log.md`.
- Include status, rationale, consequences, and validation/evidence.
- Do not silently rewrite a previously accepted decision. Supersede it with a new record and link both records.
- Mark provisional assumptions and open questions explicitly.
- Record rejected alternatives when the user has explicitly rejected them or when they materially affect the decision.

## Cost and tooling

Prefer existing connected tooling and free/no-cost CI. Do not initiate paid service top-ups or introduce paid service dependencies without explicit approval.
