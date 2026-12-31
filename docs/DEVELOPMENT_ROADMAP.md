# UniversalAI Development Roadmap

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
- [ ] Build and install a minimal Android APK.
- [ ] Add Hindi/English chat interface.
- [ ] Add local conversation history.
- [ ] Add voice input and text-to-speech.
- [ ] Add clear offline/online status.
- [ ] Test startup, permissions, basic accessibility and low-resource behavior.

## Phase 2 — Hybrid AI
- [ ] Define a provider interface.
- [ ] Add one configurable online provider.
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

## Phase 9 — Continuous improvement
- [ ] Collect opt-in diagnostics without secrets or private content.
- [ ] Maintain a prioritized gap/bug backlog.
- [ ] Add regression tests for every fixed issue.
- [ ] Evaluate new models and integrations behind compatibility checks.
- [ ] Require review and tests before self-generated code changes are applied.

## Release gates

A feature is not complete until it builds, passes its tests, is tested on target hardware where applicable, and its limitations are documented. Never claim an APK is ready until a successful build artifact has been verified.