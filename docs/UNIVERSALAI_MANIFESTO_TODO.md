# UniversalAI Development Manifesto & Living TODO

**Project rule:** Continue improving the existing UniversalAI app. Do not create a separate replacement app.

**Last updated:** 2027-01-01

## Product manifesto

UniversalAI should become a dependable personal assistant across Android and Windows: it should listen, understand, answer, speak, remember only with the user's control, and improve through a safe, reviewable development process.

1. **Voice-first interaction:** The user can speak naturally; recognized speech is submitted to the assistant, and answers are spoken aloud automatically when the selected device voice is available.
2. **Multilingual experience:** Hindi, Gujarati and English are first-class input/output languages. Preserve original meaning and show clear fallback messages when recognition, translation or TTS is unavailable.
3. **Real answers, not pretend features:** Chat requires a configured AI provider or a clearly identified local model. Never display a successful answer when no provider responded.
4. **User control and privacy:** Explain what data leaves the device, obtain consent before remote processing, encrypt secrets and private local data, and never put provider keys or GitHub credentials in the APK.
5. **Safe self-improvement:** Suggestions are not code changes. The app must show evidence, proposed diffs, tests and risks; obtain explicit approval before development/release actions; never execute arbitrary generated code on the phone.
6. **Reliability:** Every change should be tested, build output should be traceable to a commit, releases should be verifiable, and failures should be reported plainly.
7. **Accessibility and performance:** Keep the app responsive on modest Android hardware, provide readable Hindi UI, and support screen readers and clear status feedback.
8. **Cross-platform direction:** Keep Android as the current app and plan a compatible Windows companion with secure, user-controlled sync.

## Current verified baseline

- Latest verified workflow #88 (commit `6dc31bc6bb1b5c9034ae7054ac89df6cec47cb3d`) completed successfully: Android unit tests, debug APK build, checksum/metadata generation and artifact upload all passed. This build includes the SoftwareProjectBlueprint model, five blueprint validation tests and the Windows path-separator correction.
- Workflows #86 and #87 failed because of invalid Kotlin backslash escape sequences in the initial blueprint implementation; workflow #88 corrected the issue and passed. Do not treat the failed runs as successful.
- Workflows #89 and #90 are now building/testing the initial SoftwareProjectTemplateCatalog for Data Analyzer, Android App, Windows Utility and Web App. Their final results must be checked.
- Workflow #83 (commit `7b42f01ac86dad4d29856e20e4b646d05229a358`) also completed successfully with the same test/build/artifact steps.
- Workflow #80 (commit `8fc9c8f837cde18e045d6d419c310d3e0bc2202f`) verified the multilingual voice change; original Hindi/Gujarati/English recognized text is preserved and sent to the configured provider without forced translation.
- Workflow #77 failed at Kotlin compilation; the callback dispatch fix in #78 passed, and later workflows #80, #83 and #84 also passed.
- Software Factory requirements are now recorded in the Master Product Spec and Capability Catalogue. **This is specification/documentation only; the actual Software Factory engine, isolated project workspace, code generation, test/build orchestration and downloadable project workflow are not implemented yet.**
- Latest workflow #84 uploaded a non-expired `UniversalAI-debug-apk` artifact (artifact ID `18413520243`, approximately 38.8 MB). CI success is not a physical-device installation or test.
- No physical-device test has been completed. Provider connection remains required for remote AI answers; the app does not yet contain a built-in production AI backend or local LLM.

## Priority TODO

### P0 — Make voice conversation work end-to-end
- [ ] Verify latest commit `38daa74325ac6bc1248cc982389d48d7871ac496` with unit tests and debug APK build.
- [ ] Fix any compile/test failures before adding more features.
- [ ] Test Hindi speech -> AI request -> Hindi spoken reply.
- [ ] Test Gujarati speech -> translation -> AI request -> Gujarati spoken reply; current translation path must be checked for correct output-language behavior.
- [ ] Test English speech -> translation -> AI request -> English spoken reply.
- [ ] Ensure remote-data consent dialog still appears before sending a voice question when consent is missing.
- [ ] Handle TTS initialization races, missing language data, speech errors, audio focus, stop/restart, and app lifecycle.
- [ ] Add clear states for listening, recognizing, translating, waiting, speaking, failed and retry.
- [ ] Add automated tests for voice dispatch and language selection where feasible.

### P1 — Make the chat experience dependable
- [ ] Improve AI Provider setup: explain supported endpoint format, model, key, connectivity test and safe error messages.
- [ ] Verify provider response parsing, timeouts, retry behavior and conversation context limits.
- [ ] Add per-message replay/read-aloud and stop controls, not only latest-reply playback.
- [ ] Improve conversation history search, delete/export controls and accessibility.
- [ ] Add explicit user-selected response language independent of speech-recognition input language.
- [ ] Add robust multilingual text handling without silently losing the original utterance.

### P0 — Implement the Natural-language Software Factory
- [x] Add a strict JSON-to-blueprint parser with validation for AI-produced project briefs (parser tests and CI build passed in #95/#96).\n- [x] Add an AI-assisted blueprint service that builds a constrained prompt from a selected starter template and parses/validates the provider response (prompt-construction tests added; CI #97/#98 pending).\n- [ ] Integrate the AI blueprint service into the Android app UI with explicit provider consent and a review/edit step before workspace creation.
- [x] Add a typed project blueprint and file manifest model with validation for required fields, duplicate paths and unsafe relative paths.
- [x] Add initial reusable planning templates for Android apps, Windows utilities, web apps and data analyzers.
- [ ] Expand templates to report automation and dashboards, and turn planning templates into complete source-file templates.
- [ ] Generate real source files in a new isolated workspace by default; never overwrite an existing project or user file without explicit approval.
- [ ] Add a safe build/test runner (prefer a remote isolated CI worker for Android/Windows builds); return actual logs, test results, artifact links, commit/version and checksums.
- [ ] Add preview/review of generated files and diffs, then require explicit user approval before applying patches, installing dependencies, signing, publishing or deploying.
- [ ] Support natural-language iteration: change a feature, fix a reported error, rebuild and show what changed.
- [ ] Add cancellation, time/resource limits, dependency allowlists, secret isolation, workspace cleanup and audit trail; never execute arbitrary generated code inside the Android app.
- [ ] First end-to-end acceptance project: build a small data-analyzer utility from a plain-language request, with import, filtering, summary and export, then provide its real source and tested build artifact.
- [ ] Clearly label unsupported targets and failed builds; never claim an APK/EXE exists until the artifact is actually produced and verified.

### P1 — Secure self-improvement pipeline
- [ ] Define and implement a remote Code Agent backend API; no GitHub PAT or long-lived credential in the APK.
- [ ] Use a GitHub App or similarly scoped short-lived backend credentials.
- [ ] Submit improvement proposals only after explicit user approval.
- [ ] Generate changes on isolated branches and open reviewable pull requests; never auto-merge to main.
- [ ] Run unit, integration, static/security and Android build checks in CI.
- [ ] Show proposal status, commit, test results, build artifact and review link in the app.
- [ ] Create signed release APKs and a trusted release manifest containing version, commit, checksum and signing identity.
- [ ] Verify manifest, package identity, APK hash and signature before offering installation.
- [ ] Use Android's user-confirmed package installer; never silently install.
- [ ] Add backup/rollback guidance and retain last known-good release.

### P2 — Offline and cross-platform
- [ ] Evaluate a small open-source on-device model suitable for the Realme 8s 5G and low-memory devices.
- [ ] Provide offline basic functions and clearly indicate when remote connectivity is required.
- [ ] Build a Windows companion compatible with Windows 11 and modest hardware.
- [ ] Design opt-in encrypted Android/Windows sync with conflict handling and user-controlled backup/restore.

### P2 — Quality, privacy and operations
- [ ] Expand unit, integration and UI tests; add regression tests for every fixed defect.
- [ ] Test app startup, process recreation, network loss, provider errors, permissions and storage recovery.
- [ ] Audit logs so API keys, tokens, private prompts and personal data are never written.
- [ ] Review data-consent copy and local encryption/key lifecycle.
- [ ] Measure startup time, memory use, battery use and thermal impact on target devices.
- [ ] Maintain release notes and update this manifesto after each verified milestone.

## Acceptance criteria for Software Factory milestone

A milestone is complete only when all are true:
- A user can describe a software need in ordinary Hindi/English and receive a structured, editable project brief.
- UniversalAI generates a real project in an isolated workspace without touching existing user files.
- The project contains source files and a reproducible build/test configuration.
- Automated tests/build run and their real results are shown, including failures.
- A requested APK/EXE/web artifact is produced, downloadable and checksum-verifiable before being called complete.
- Existing-file edits, dependency installation, signing, publishing and deployment require explicit user approval.
- The user can request changes in natural language and receive a new reviewed build.

## Acceptance criteria for voice-first milestone

A milestone is complete only when all are true:
- A spoken Hindi/Gujarati/English question is recognized and submitted without an extra Send tap.
- The user sees an understandable status and can cancel or recover from errors.
- The configured provider returns an answer, or the app clearly explains why it cannot.
- The answer is spoken automatically in the selected response language when a supported TTS voice is available.
- Consent is respected before remote data transfer.
- Unit tests and Android debug build pass.
- The flow is manually tested on the target Android phone; CI success alone is not device verification.

## Working agreement

- Keep changes small and reversible; prefer grouped commits over unnecessary build-triggering commits.
- Never claim a build, test, APK installation, physical-device test or feature is complete without evidence.
- Report failures and fix them before declaring success.
- Do not modify or delete user data, install software, or expose secrets without explicit authorization.
