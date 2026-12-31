# UniversalAI Test Plan

## Build checks
- Android debug build completes in CI.
- Windows build instructions are reproducible.
- Dependency versions are pinned and reviewed.

## Android MVP
- App installs and launches on the target Android version.
- Chat input handles Hindi and English text.
- Voice permission denial is handled gracefully.
- Text-to-speech can be stopped.
- App remains usable when offline.
- App reports provider/network errors clearly.

## Hybrid routing
- Local-only mode never sends prompts to a remote provider.
- Online mode uses only the configured provider.
- Automatic mode selects a provider according to documented rules.
- Cancellation and timeouts work.
- Credentials never appear in logs or source files.

## Privacy and security
- Permission prompts explain the purpose.
- Revoked permissions are handled safely.
- Sensitive actions require confirmation.
- Local history and memory controls work.
- Sync is disabled until the user explicitly enables and pairs devices.

## Performance
- Measure startup time, RAM, storage, battery and thermal behavior.
- Test low-memory and poor-network conditions.
- Do not enable local models by default until device benchmarks pass.

## Release acceptance
A release must have a successful CI build, recorded test results, known limitations and a verified downloadable artifact.