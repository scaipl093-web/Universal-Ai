# UniversalAI — Master Product Specification

## Product decision

UniversalAI is one conversational AI assistant, not a collection of disconnected demo screens. The primary experience must feel like a continuous conversation: the user can ask a question in natural language, receive a useful answer, ask a follow-up, and request a task without choosing a separate feature first.

The Android and Windows clients are interfaces to the same product architecture. Features may be implemented as modules, but they must be reachable through the main assistant conversation where appropriate.

## Core user experience

1. The user types or speaks naturally.
2. UniversalAI identifies the intent and relevant conversation context.
3. The orchestrator selects an enabled model and, only when needed, a suitable tool.
4. The assistant returns a real answer, asks a concise clarification, or proposes an action.
5. For actions that affect external systems or user data, the assistant explains the action and obtains confirmation when required.
6. The app displays progress, errors and verified results honestly.
7. The conversation can continue with context intact.

A Send button without a functioning response engine is not a usable milestone and must not be released as a feature-complete assistant.

## Primary product capabilities

### A. Conversational intelligence — first priority
- Real model-backed responses; no fabricated placeholder answers.
- Hindi and English at minimum, with multilingual extensibility.
- Follow-up questions grounded in the current conversation.
- Streaming responses where the selected provider supports it.
- Clear handling of provider unavailable, offline, timeout, rate limit and authentication errors.
- User-visible retry and cancel controls.
- Conversation history with durable storage and safe migration.

### B. Voice
- Push-to-talk speech input first; continuous listening is not assumed.
- Speech-to-text with clear microphone permission and recording indicators.
- Text-to-speech responses with stop/pause controls.
- Text chat remains fully usable if voice services are unavailable.

### C. Writing and knowledge
- Draft and revise messages, emails, reports and translations through conversation.
- General questions, explanations, tutoring and English practice.
- Research with source attribution when online research is used.
- File understanding for user-selected supported formats, with clear upload/privacy boundaries.

### D. Tools and task execution
- A typed tool registry with input/output schemas.
- Read-only tools before state-changing tools.
- Explicit confirmation for sending, posting, purchasing, deleting or other sensitive actions.
- Progress, cancellation, failure recovery and result verification.
- No claim that an external action succeeded without a verified result.

### E. Memory
- Separate short-term conversation context from long-term user memory.
- User-visible inspect, edit, export and delete controls.
- Store only permitted information; do not treat every chat message as permanent memory.
- Encrypt sensitive local data and define backup/sync behavior.

### G. User-directed self-improvement

The user can tell UniversalAI that another AI tool has a limitation and describe the behavior they expect instead. UniversalAI should:
- capture the user's problem statement and desired outcome;
- use an enabled model to clarify and analyze the gap;
- produce a scoped proposal with acceptance criteria, affected components, risks and tests;
- generate changes only in an isolated branch/workspace;
- run automated checks and report a reviewable diff;
- obtain explicit approval before applying, merging, installing or deploying any change;
- preserve rollback information and verify the result before marking it complete.

This capability must not imply that UniversalAI can modify ChatGPT itself, access another product's private internals, or guarantee that every requested capability is technically or legally possible. It can independently build a permitted alternative within its own codebase.

**Current status:** Android has an encrypted local suggestion-intake UI only. AI analysis, patch generation, isolated execution, automated verification and approval-based application are not yet implemented.

### F. Android and Windows
- One product identity and shared API contracts.
- Android client and Windows client use the same backend/service contracts.
- Optional encrypted sync, disabled until authentication and recovery behavior are tested.
- Android permissions are requested only when a feature needs them.

## Architecture

- **Clients:** Android (Kotlin/Compose) and Windows desktop.
- **Conversation API:** versioned request/response, streaming, cancellation and health endpoints.
- **AI Orchestrator:** intent classification, context assembly, provider routing and response handling.
- **Provider Gateway:** common model adapter contract; provider-specific credentials never committed to source control.
- **Context & Memory:** conversation context, user-approved memory and retrieval.
- **Tool Registry:** schemas, platform support, permissions, risk level and confirmation policy.
- **Workflow Engine:** task plans, progress, cancellation, recovery and verification.
- **Knowledge & Retrieval:** user files and lawful, attributable sources.
- **Security:** authentication, secret storage, redaction, audit events and data boundaries.

## Model strategy

Use a provider-neutral interface so UniversalAI is not locked to one vendor. Start with one real online provider integration after secure credential entry and consent are implemented. Add other providers through the same adapter contract. Add local model support only after measuring RAM, storage, latency, battery and thermal behavior on target devices.

The app must clearly show whether a request is being processed locally or sent to an online provider. No API key may be hardcoded or committed. Provider usage may incur external charges and must be disclosed before enabling a paid provider.

## Release gates — no toy releases

A release is not ready merely because Gradle succeeds.

### Gate 1: Real conversational assistant
- User can configure a provider securely.
- A real question receives a real model response.
- Follow-up questions use the preceding conversation context.
- Errors are understandable and recoverable.
- No fake assistant response is generated.
- Automated tests cover routing, errors, cancellation and context.
- APK installs as an update over the previous UniversalAI build.

### Gate 2: Reliable conversation and memory
- History survives app restart and process death.
- Corrupt or unavailable storage does not silently erase user data.
- Clear-history action has clear scope and confirmation.
- Memory is separate from chat history and user controlled.

### Gate 3: Voice
- Push-to-talk, transcription, spoken answer and stop controls work on target Android hardware.
- Permission denial does not break text chat.

### Gate 4: Tools
- Tool schemas and permission checks are tested.
- Sensitive actions require confirmation.
- Result verification and failure reporting are present.

### Gate 5: Windows and sync
- Windows client uses the shared contracts.
- Authenticated sync and conflict/recovery behavior are tested before release.

## App identity and update policy

- Keep applicationId stable as ai.universal.app unless a deliberate migration is approved.
- Keep the release signing key stable and securely backed up. Never generate a different signing key for each release.
- Debug and release signing identities must be distinguished. A debug APK cannot update an installation signed with a different key.
- Increment versionCode for each distributable update.
- Verify update installation over the previous build on a test device before sharing.
- Never ask the user to uninstall the existing app as the normal update procedure. If signing continuity cannot be verified, stop and explain rather than presenting the APK as an update.

## Current repository reality

The current repository has a basic Android UI shell and encrypted local conversation storage. It does not yet have a real AI model integration, a working conversational response pipeline, voice, tool execution or Windows client source. The current Send action stores a user message but does not generate an AI answer. This is not a complete assistant and must not be presented as one.

Earlier local backend, WPF/Bridge and provider-gateway work is documented in docs/EXISTING_WORK_RECONCILIATION.md, but its source is not currently present in this repository. Recover and inspect that source before recreating or replacing those modules.

## Immediate engineering sequence

1. Recover and inspect the earlier local source tree; preserve the original untouched.
2. Establish a baseline: source versions, build commands, test commands and actual test results.
3. Define the versioned Conversation API and provider adapter contract.
4. Implement secure provider configuration and consent.
5. Integrate one real provider end-to-end and test a real conversation on Android.
6. Verify stable signing/update installation.
7. Only then add voice and further modules.

## Definition of done

Every capability must have implemented behavior, automated tests where practical, build verification, target-device validation where relevant, documented limitations and a rollback-safe integration. UI-only placeholders do not count as completed features.
