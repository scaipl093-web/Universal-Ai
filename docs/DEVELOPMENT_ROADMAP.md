# UniversalAI Development Roadmap

## Product direction

UniversalAI is one conversational assistant. The main chat must understand natural-language questions, preserve follow-up context, return real model-backed answers and invoke permitted tools when needed. A UI-only chat screen is not an MVP.

The detailed product definition is in [Master Product Specification](MASTER_PRODUCT_SPEC.md), the shared request contract is in [Conversation API](CONVERSATION_API.md), and provider security/routing requirements are in [Provider Gateway Specification](PROVIDER_GATEWAY_SPEC.md).

## Development philosophy

Work in short, testable increments:

**Build → Test → Find Gaps → Improve → Build Next**

Do not attempt to implement every feature at once. Prioritize a reliable foundation, test on target devices, record real limitations and add capabilities based on observed needs.

## Phase 0 — Foundation
- [x] Create a dedicated repository.
- [x] Add project overview and engineering documents.
- [x] Add Android project skeleton and CI build configuration (build verification pending).
- [ ] Confirm minimum Android version and app identity.
- [ ] Establish coding, versioning and release rules.

## Phase 1 — Android MVP
- [x] Build and install a minimal Android APK (starter shell only; not a usable AI assistant).
- [x] Add Hindi/English chat interface (basic app UI; real AI replies require configured provider).
- [x] Add encrypted local conversation storage (restart/process-death and recovery tests still required).
- [ ] Add voice input and text-to-speech.
- [ ] Add clear offline/online status.
- [ ] Test startup, permissions, basic accessibility and low-resource behavior.

## Phase 2 — Hybrid AI
- [x] Define the versioned conversational API contract (specification only; implementation pending).
- [x] Define provider adapter, consent, routing, security and reliability requirements (specification only; implementation pending).
- [ ] Implement the provider interface and orchestration code.
- [ ] Select a provider with the user and implement secure credential configuration.
- [ ] Add one real online provider and verify an end-to-end response.
- [ ] Add safe error handling, timeouts and request cancellation.
- [ ] Add optional local model adapter after device benchmarking.
- [ ] Allow user to choose local, online or automatic routing.
- [ ] Verify that local-only mode never sends prompts remotely.

## Phase 3 — Memory and knowledge
- [ ] Add user-controlled memory with inspect/edit/delete controls.
- [ ] Add local searchable conversation history.
- [ ] Add document and image understanding.
- [ ] Add import/export and data deletion controls.

## Phase 4 — Learning and teacher mode
- [ ] Add English speaking practice with guided conversations.
- [ ] Add grammar, vocabulary, sentence building and reading exercises.
- [ ] Add pronunciation feedback where supported speech capabilities permit it.
- [ ] Add step-by-step lessons for user-selected subjects.
- [ ] Add quizzes, hints, homework practice and learner-controlled progress tracking.

## Phase 5 — India curriculum and government exam preparation
- [ ] Define curriculum metadata for country, board, state, class, subject, medium and academic year.
- [ ] Build a source catalogue beginning with NCERT and selected official state SCERT/board portals.
- [ ] Add source attribution, publication dates, edition tracking and rights metadata.
- [ ] Add subject/topic mapping for mathematics, physics, chemistry, biology, languages, social sciences and computer studies.
- [ ] Add official exam profiles and syllabus mapping for selected government examinations.
- [ ] Add original topic-wise practice questions, mock tests, answer explanations and revision plans.
- [ ] Verify current exam notices, eligibility and dates against official authorities.
- [ ] Add coverage indicators and clear handling for missing or unverified sources.

## Phase 6 — Tools and task automation
- [ ] Define a tool registry with schemas, permissions and risk levels.
- [ ] Add a basic multi-step workflow engine.
- [ ] Add allowlisted tools with narrow permissions.
- [ ] Add Android intents and supported integrations.
- [ ] Add task progress, failure reporting, cancellation and verification.
- [ ] Require confirmation before external or sensitive actions.

## Phase 7 — App and service integrations
- [ ] Create a reusable integration adapter interface.
- [ ] Prioritize integrations by user value and availability of official APIs.
- [ ] Add browser and selected productivity integrations.
- [ ] Document unsupported apps and platform restrictions.
- [ ] Add a plugin/connector discovery and configuration approach.

## Phase 8 — Windows and synchronization
- [ ] Build Windows companion.
- [ ] Benchmark optional local inference on the reference PC.
- [ ] Design encrypted device pairing.
- [ ] Add optional sync with explicit user control.
- [ ] Add PC-assisted inference only when paired and enabled.

## Natural-language Software Factory — core product capability

The user should be able to describe a software need in ordinary language and have UniversalAI create a reviewable brief, generate source in an isolated workspace, run tests/builds and return verified artifacts. No existing user project may be overwritten without approval.

### Staged implementation
- [x] Add typed project blueprint and file manifest models.
- [x] Validate required project fields, duplicate paths and unsafe relative paths.
- [x] Add initial planning templates for data analyzers, Android apps, Windows utilities and web apps.
- [ ] Connect natural-language requests to a structured blueprint and essential clarifying questions.
- [ ] Add complete source templates for report automation and dashboards.
- [ ] Generate real project files in a new isolated workspace.
- [ ] Add a safe build/test runner and return logs, artifact links and checksums.
- [ ] Add user-reviewed diffs, approval gates, cancellation and rollback.
- [ ] Complete an end-to-end data analyzer project from a natural-language request.

### Current implementation boundary
Blueprint and starter-template catalogues are planning models inside the Android app. They do not yet create files, call an AI model to fill a blueprint, execute source code or build APK/EXE projects. The actual Software Factory engine remains incomplete.

## Self-Improvement System — core product capability

The user can describe a limitation in ChatGPT or another AI and explain the outcome they want UniversalAI to achieve. UniversalAI should turn that feedback into a controlled engineering workflow, not silently rewrite itself.

### Staged implementation
- [x] Add an in-app improvement-suggestion entry point.
- [x] Encrypt saved suggestions locally with Android Keystore AES-GCM.
- [x] Let the configured AI provider analyze a saved limitation and return problem, desired outcome, approach, clarifying questions, risks and acceptance criteria (requires provider configuration and explicit per-suggestion consent).
- [ ] Convert an accepted analysis into a separately saved, reviewable improvement proposal: problem, expected behavior, scope, risks, affected modules and test cases.
- [ ] Generate a patch in an isolated working branch or workspace; never overwrite the user's working files.
- [ ] Run static checks, unit tests, build and regression tests.
- [ ] Show a human-readable diff and test report.
- [ ] Require explicit user approval before merging, installing or applying any code change.
- [ ] Keep rollback information and record the exact commit/build that contains the change.
- [ ] Verify the resulting behavior; mark the improvement complete only after tests and relevant device checks pass.

### Safety boundaries
- No autonomous self-modification or silent installation.
- No execution of generated code on the user's PC or phone without explicit approval.
- Never expose or embed API keys, passwords, signing keys or private user data in prompts, generated patches or logs.
- Treat model output and user-provided content as untrusted input; validate patches and tool arguments.
- Use least privilege and an isolated build/test environment.
- External actions, destructive operations and permission changes require confirmation.
- If a task cannot be implemented or verified, report the limitation rather than claiming success.

### Current implementation boundary
The Android app can collect suggestions, encrypt them locally with Android Keystore AES-GCM, request a per-suggestion AI analysis after a separate consent confirmation, and retain/display the analysis encrypted on-device. GitHub Actions Android Debug Build runs #45 and #46 both completed successfully and uploaded Debug APK artifacts. This verifies compilation and artifact upload only; it does not verify installation or runtime behavior on a physical phone. The app still does not create implementation proposals as separate records, generate patches, run tests on proposed patches, or apply changes. Those remain future milestones.

## Phase 9 — Continuous improvement
- [ ] Collect opt-in diagnostics without secrets or private content.
- [ ] Maintain a prioritized gap/bug backlog.
- [ ] Add regression tests for every fixed issue.
- [ ] Evaluate new models and integrations behind compatibility checks.
- [ ] Require review and tests before self-generated code changes are applied.

## Current status (2027-01-01)

- GitHub repository contains the Android starter UI, encrypted local conversation storage, provider configuration, and the staged self-improvement suggestion/analysis flow.
- GitHub Actions Android Debug Build #46 completed successfully and produced a Debug APK artifact (artifact verification recorded in the release notes/Actions run).
- The current Send action stores a user message; it does not call a real model or generate an AI response.
- Master product, Conversation API and Provider Gateway specifications have been added. These are planning/contracts, not implemented runtime features.
- The earlier local backend and Windows source still need to be recovered and inspected before rebuilding those components.
- The next implementation gate is to turn an accepted AI analysis into a separately stored, user-reviewable improvement proposal with scope, risks, acceptance criteria and test cases. Code generation and execution remain disabled until isolated testing and explicit approval gates exist.

## Release gates

A feature is not complete until it builds, passes its tests, is tested on target hardware where applicable, and its limitations are documented. Never claim an APK is ready until a successful build artifact has been verified.