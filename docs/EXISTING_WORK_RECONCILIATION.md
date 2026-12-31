# Existing UniversalAI Work Reconciliation

## Purpose

This document reconciles the earlier local UniversalAI implementation work with the newer `scaipl093-web/Universal-Ai` GitHub repository. The goal is to continue one product without losing, duplicating or silently replacing existing work.

## Previously reported local implementation

Earlier project work was reported in the local Windows workspace:

`C:\Users\Qualixadmin\Documents\Codex\UniversalAI`

The previously reported structure included:

- `backend/`
- `android/`
- `desktop/`
- `ai_models/`
- `memory/`
- `tests/`
- `tools/`

Previously reported implementation and test status:

- Backend mock mode was available; a real AI model/provider was not yet integrated.
- Authenticated backend and encrypted conversation-storage/history retrieval tests had passed.
- WPF/Bridge Release build was reported successful with zero warnings and errors.
- Secure Windows Named-Pipe/session handoff was reported passing.
- Backend automated test suite was reported as 87/87 passing.
- Mock chat/history reopen, refresh, ordering and duplicate checks were reported passing.
- A persistence caveat remained: the exercised conversation flow was in-memory; persistence across backend restart was not confirmed, although encrypted-store tests had passed.
- Provider Gateway foundation was reported with deny-by-default behavior and consent, credential, error, timeout and redaction tests.
- OpenAI and Gemini provider routes were disabled; no paid API calls were made.
- A provider consent manager had been started, but its one-request consent integration was incomplete and the runtime switch remained OFF.

These are historical reported results, not a claim that the corresponding source code currently exists in this GitHub repository. They must be re-run against the source before being treated as current release gates.

## Current GitHub repository inspection

The current `main` branch contains the Android starter project, Android build workflow, and project documentation. It does not currently contain the earlier `backend/`, `desktop/`, `memory/`, `ai_models/` or `tests/` trees described above.

The Android starter APK has built successfully in GitHub Actions. The current Android screen is only a UI shell; it does not contain a production AI engine. The temporary calculator-style placeholder was removed.

## Reconciliation rules

1. Preserve the earlier local workspace and all its files. Do not delete, rename, overwrite or refactor it as part of this GitHub work.
2. Do not recreate backend, desktop, encrypted storage, Named-Pipe or provider-gateway modules until their existing source has been inspected.
3. Bring existing source into this repository only after comparing paths, dependencies, build settings, secrets handling and test coverage.
4. Preserve existing tests and add regression tests before changing previously passing behavior.
5. Re-run the reported 87 backend tests, WPF/Bridge Release build and Named-Pipe/security tests against the imported source; report the actual new results.
6. Keep provider execution disabled until consent, credential storage, redaction, timeout, cancellation and user-visible controls are implemented and tested.
7. Never place provider keys or personal data in source control. Prefer OS-backed secure storage and user-configured credentials.
8. Keep UniversalAI separate from Universal Tasker AI and every other project.

## Target integrated architecture

The intended product is one modular hybrid platform:

- Android client and Windows desktop client.
- Shared authenticated backend/API and typed request/response contracts.
- AI Orchestrator and provider gateway for local and user-enabled online models.
- Context and memory service with user controls and verified persistence.
- Tool registry and permission/risk policy.
- Workflow/task engine with progress, cancellation, recovery and result verification.
- Voice, image, document, education, exam-preparation, research, office and app-integration modules.
- Optional encrypted Android/Windows synchronization.

The system should use adapters and stable contracts so modules can be added without coupling every feature to the Android UI.

## Next integration sequence

### Gate A — Source recovery and baseline
- Obtain and inspect the earlier local project source.
- Compare it with this repository before copying anything.
- Record exact project versions, dependencies, build commands and test commands.
- Re-run the previously reported tests and builds.

### Gate B — Shared backend contract
- Define versioned API contracts for chat, streaming, cancellation, health/status, memory and tool execution.
- Keep the backend mock provider for deterministic tests only.
- Add Android and Windows clients against the same contracts.

### Gate C — Real AI provider gateway
- Complete explicit consent and secure credential storage.
- Keep providers disabled by default until configured.
- Add one provider at a time with timeout, cancellation, error mapping, redaction and usage visibility.
- Add local model adapter only after measuring the target PC and phone constraints.

### Gate D — Memory and tool execution
- Verify encrypted conversation persistence across backend restart.
- Add user-visible memory inspection, correction, export and deletion.
- Add tool schemas, least-privilege permissions, confirmations and execution audit.

### Gate E — Full product modules
- Add voice, multimodal file handling, tutor/English coach, India curricula and exam preparation, research, office workflows, integrations and device sync as independently tested modules.

## Definition of done

A module is not complete merely because its UI exists. It must have implemented behavior, automated tests, build verification, target-device testing where relevant, documented limitations and a rollback-safe integration.
