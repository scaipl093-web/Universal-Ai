# Autonomous Self-Upgrade Engine

## Purpose

Add a controlled development loop to the existing UniversalAI app. A user can describe a limitation; the system can analyze it, prepare a change proposal, request a code change through an authorized development agent, run checks, build an APK, and offer a verified update. This is an engineering roadmap, not a claim that the complete engine is already implemented.

## Current verified foundation

- The Android app stores improvement suggestions, analyses and proposals encrypted with Android Keystore AES-GCM.
- The app can ask a configured remote AI provider to analyze a suggestion after a separate confirmation.
- GitHub Actions already builds a debug APK on pushes to `main`, pull requests and manual dispatch.
- The Android CI artifact now includes the APK, a SHA-256 checksum file and build metadata.

## Target workflow

1. **Request** — user describes the desired feature or defect in the app.
2. **Analyze** — AI creates a structured proposal with evidence, scope, affected files, acceptance criteria and risks.
3. **Authorize** — user explicitly approves sending the request to the development service. No API keys or repository credentials are stored in the prompt or app logs.
4. **Patch** — a narrowly permissioned development agent works on a separate branch. It must not push directly to the protected production branch.
5. **Review** — static checks, unit tests, dependency/security checks and a human-readable diff summary are produced.
6. **Build** — CI creates an APK and checksum only after checks pass.
7. **Release approval** — user reviews the change summary and approves publishing the candidate.
8. **Update** — the app checks a trusted release manifest, verifies the APK signature and version, then uses Android's user-confirmed package installer. Android does not permit a normal app to silently replace itself.
9. **Recovery** — retain the prior release and provide a clear reinstall/rollback path. Never delete user data as part of an update.

## Security boundaries

- Do not give the Android app a long-lived GitHub personal access token.
- Use a backend or GitHub App with short-lived, least-privilege credentials for repository operations.
- Restrict automated changes to an allowlisted repository and a dedicated branch.
- Never execute arbitrary generated shell commands on the user's phone or PC.
- Treat user requests, AI output, repository content and build logs as untrusted input.
- Require explicit approval before merging, publishing, installing, changing permissions, or touching user data.
- Keep API keys in a secure secret store; never commit them or include them in build artifacts.
- Verify APK signing certificate, package ID, version code and checksum before offering installation.
- Keep an audit trail of request, proposal, commit, checks, build ID and approval state.
- If a check fails, stop; do not publish or install.

## Implementation phases

### Phase A — Verifiable CI foundation
- [x] Build APK on push, pull request and manual dispatch.
- [x] Publish APK together with SHA-256 checksum and build metadata.
- [x] Add automated unit tests and run them in CI (proposal JSON persistence and lifecycle transitions).
- [ ] Add dependency and static-analysis checks.

### Phase B — In-app upgrade request lifecycle
- [x] Encrypted local suggestions and improvement proposals exist.
- [x] Add initial local statuses: Draft, Analyzed, Approved for Development, Rejected.\n- [ ] Connect these local states to a remote development-agent request lifecycle.
- [ ] Show commit, workflow run and artifact details in the app.
- [ ] Add cancellation and request history.

### Phase C — Authorized development agent
- [ ] Select and deploy a small backend/GitHub App integration.
- [ ] Add short-lived scoped authorization and branch-only patch creation.
- [ ] Require approval before each patch is submitted for review.
- [ ] Add tests for prompt injection, malicious diffs, secret leakage and scope violations.

### Phase D — Release and Android update
- [ ] Publish signed release APKs with a trusted manifest.
- [ ] Verify signature, package ID, version and checksum before installation.
- [ ] Use Android's user-confirmed install flow.
- [ ] Document rollback and preserve app data.

## Completion criteria

The engine is not complete until a real request can travel through analysis, approved patch creation, automated checks, signed build, release verification and user-approved installation on a physical test device. A successful CI compilation alone is not proof of runtime correctness or self-updating capability.
