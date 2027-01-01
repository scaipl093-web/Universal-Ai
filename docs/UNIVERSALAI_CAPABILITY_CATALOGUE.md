# UniversalAI Capability Catalogue

**Purpose:** Make UniversalAI a single assistant that can grow through verified modules and permissioned integrations. This catalogue is a product target, not a claim that every capability is already implemented.

## Product rule

The user should be able to describe a task naturally in the main conversation. UniversalAI should answer directly when it can, ask only for essential clarification, or propose a tool/workflow when execution is needed. It must show progress, request permission at the right time, verify outcomes and report failures honestly.

No assistant can perform literally every task. Capabilities depend on model quality, available tools, device hardware, operating-system permissions, network access, third-party APIs, law, cost and service terms. UniversalAI must never pretend otherwise.

## Capability areas to build

### 1. Conversation and reasoning
- Multilingual conversation, follow-up context and user-selected response language.
- Explanations, brainstorming, summarization, translation and structured problem solving.
- Voice conversation, speech playback, interruption and accessible text alternatives.
- Multiple provider adapters with visible model/provider selection.
- Optional local model support after hardware benchmarking.

### 2. Writing and office work
- Draft and revise emails, WhatsApp messages, letters, reports and notices.
- Read, summarize and transform user-selected PDF, DOCX, XLSX, PPTX, CSV and text files.
- Spreadsheet formulas, data cleaning, analysis, charts and report generation.
- Presentation and document generation using reusable templates.
- Export, print and file organization only with user-approved paths and actions.

### 3. Research and knowledge
- Web research with source citations and freshness checks.
- Compare products, services, policies and technical options.
- Read user-provided manuals and documents; distinguish source content from external knowledge.
- Build a user-controlled searchable knowledge base.
- Track source dates, uncertainty, licensing and missing evidence.

### 4. Learning and coaching
- Step-by-step tutoring across school and college subjects.
- Hindi/English/Gujarati learning support, grammar and speaking practice.
- Original quizzes, mock tests, revision plans and progress tracking.
- India curriculum and government-exam preparation using current official sources.
- Never claim official syllabus coverage without source verification.

### 5. Coding and software engineering
- Explain code, generate patches, review diffs and write tests.
- Work with GitHub repositories through scoped integrations.
- Run builds and tests in isolated environments where available.
- Produce traceable artifacts and release notes.
- Require user approval before merging, deploying, installing or modifying user-owned projects.
- Never run arbitrary model-generated code directly on the user's phone.

### 6. Device and desktop assistance
- Android intents and approved system actions (for example opening supported settings or sharing a file).
- Windows desktop workflows and local file operations with explicit scope.
- Browser navigation and form filling where supported and authorized.
- Screen understanding only with user permission and supported capture APIs.
- Respect Android/Windows sandboxing; do not promise unrestricted control.

### 7. Communication and productivity integrations
- Email, calendar, task, notes, cloud storage and messaging integrations where official APIs/connectors are available.
- Read-only access first; sending, posting, scheduling, purchasing or deleting requires confirmation.
- Show recipient, destination, content and cost before consequential actions.
- Verify the returned result; never infer that a message was sent merely because a button was clicked.

### 8. Data and business workflows
- Import/export, validation, reconciliation, dashboards and audit-friendly summaries.
- Toll-plaza reporting, FASTag/chargeback assistance and operational message drafting.
- Configurable workflows, role permissions, logs and approval trails.
- Keep personal, company and transaction data private; do not transmit it without explicit consent.

### 9. Memory and personalization
- Separate conversation history from long-term memory.
- User can inspect, edit, export and delete stored memory.
- Encrypt sensitive local data and make sync opt-in.
- Never send saved memory to a provider unless the user has enabled it and consent covers that transfer.

### 10. Automation and agents
- User-defined one-time and recurring workflows.
- Scheduled summaries and monitored conditions where an authorized automation service exists.
- Step-by-step task plans with progress, cancellation, retries and recovery.
- Limit tool permissions by scope and risk; high-impact actions require fresh confirmation.

### 12. Natural-language Software Factory
- Build desktop, Android and web software from plain-language requirements.
- Turn a user's workflow into requirements, screens, data models, source code and tests.
- Create Excel/report analyzers, dashboards, office utilities and custom business apps.
- Generate source projects and, where supported, real APK/EXE/web build artifacts.
- Inspect existing projects, propose feature fixes and produce reviewable patches.
- Use isolated workspaces, reproducible build steps, test logs, artifact checksums and version history.
- Ask before overwriting existing files, installing dependencies, using paid services, signing, publishing or deploying.
- Never claim a build or feature succeeded without a verified artifact and test result.

### 11. Security, privacy and reliability
- Encrypted credential storage and secret redaction.
- Permission prompts tied to the feature that needs access.
- Tool schemas, allowlists, risk levels and audit events.
- Network-loss, timeout, rate-limit and provider-error handling.
- Backup, rollback, signed releases and checksum/signature verification.
- Performance, battery, memory and thermal testing on target devices.

## Implementation status

| Area | Current repository evidence | Status |
|---|---|---|
| Android app and CI | Kotlin/Compose app; unit-test and debug-build workflow | Implemented foundation |
| Online AI provider | HTTPS OpenAI-compatible client and encrypted local configuration; real provider use requires user setup/consent | Partial; device end-to-end test pending |
| Voice | Speech input dispatch and automatic TTS code; CI build passed | Code present; target-device test pending |
| Gujarati/English voice | Original recognized text now preserved for multilingual provider | Code present; language/TTS test pending |
| Conversation history | Encrypted local store and search UI | Partial; recovery and lifecycle tests pending |
| Saved memory | Encrypted local memory and opt-in provider context | Partial |
| Self-improvement | Suggestion intake, AI analysis and local proposal status/approval UI | Foundation only; no code-agent patch pipeline |
| Web research and browser tools | Product requirements only | Not implemented in this Android repository |
| Files and Office | Product requirements only | Not implemented in this Android repository |
| Messaging, email and calendar actions | Product requirements only | Not implemented in this Android repository |
| Local LLM/offline AI | Planned | Not implemented |
| Windows companion | Planned; earlier work needs source recovery and verification | Not implemented in current repository |

## Delivery sequence

### P0 — Verify a dependable voice conversation
1. Keep CI unit tests and APK builds green.
2. Test Hindi, Gujarati and English speech on the target phone.
3. Test provider setup, consent, response language, TTS readiness, stop and retry.
4. Fix lifecycle, permission, network and error cases.
5. Record actual device results separately from CI results.

### P1 — Make the core assistant dependable
1. Add provider connection diagnostics and safe error explanations.
2. Add robust cancellation and request state handling.
3. Improve history, export and user-controlled memory.
4. Add a versioned tool registry with schemas, permissions and risk classes.
5. Add read-only tools before state-changing tools.

### P1 — Add useful work tools
1. File understanding and document generation.
2. Web research with citations.
3. Spreadsheet and reporting analysis.
4. Browser and productivity connectors.
5. User-confirmed email, calendar and messaging actions.

### P2 — Safe agent and self-improvement
1. Remote Code Agent service with short-lived scoped credentials.
2. Isolated branch/workspace, patch review and automated tests.
3. User approval before merge or release.
4. Signed APK, trusted manifest, checksum/signature verification and confirmed install.
5. Rollback to last known-good version.

### P2 — Offline and cross-platform
1. Benchmark small local models on target Android hardware.
2. Add local-only mode that never transmits prompts.
3. Recover and inspect prior Windows project source before rebuilding.
4. Build Windows companion against the same versioned service contracts.
5. Add opt-in encrypted sync after pairing and recovery tests.

## Definition of done

A capability is not complete because it appears in a menu or prompt. It is complete only when its implementation exists, permissions and costs are clear, tests pass, errors are handled, results are verified, relevant device/platform testing is done, and documentation states any remaining limitations.
