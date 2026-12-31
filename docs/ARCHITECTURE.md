# UniversalAI Architecture

## 1. Goals

UniversalAI is a modular personal AI platform for Android and Windows. It should provide useful local functions without internet access and optionally use remote AI services when online. The platform should grow through independently testable modules.

The long-term objective is an extensible personal AI workspace, not unrestricted control of every app. Integrations must use supported APIs, user-granted permissions and platform-compliant automation.

## 2. High-level modules

- **Android client:** chat UI, voice input/output, permissions, local settings and supported device integrations.
- **Windows client:** desktop chat, file workflows and optional local inference.
- **AI orchestration:** selects a model/provider based on user settings, task needs, availability and resource constraints.
- **Model adapters:** common interface for local and remote model providers.
- **Memory and knowledge:** user-approved preferences, conversation context and indexed user-provided documents, with inspect/edit/export/delete controls.
- **Learning and tutor engine:** learner-selected goals, level-aware explanations, interactive lessons, practice questions, speaking exercises, corrections and progress summaries.
- **Curriculum and exam knowledge layer:** organizes verified learning resources by country, board, state, class, subject, medium, academic year and exam.
- **Tool registry:** declares available tools, schemas, permissions, risk levels and supported platforms.
- **Integration adapters:** connect to apps and services through official APIs, Android intents, supported notification actions, browser automation or other documented interfaces.
- **Workflow engine:** plans multi-step tasks, executes permitted steps, tracks progress, handles failures and supports cancellation.
- **Windows companion:** desktop tools and optional local model execution.
- **Sync service:** optional authenticated and encrypted synchronization between the user's devices.
- **Security layer:** permission checks, confirmation gates, secrets handling, audit events and data boundaries.

## 3. Hybrid request flow

1. Receive a text or voice request.
2. Convert voice to text using an available and permitted speech capability.
3. Determine the task, required data and available tools.
4. Decide whether the request can be handled locally.
5. If a suitable local capability is available, use it.
6. Otherwise, if online access is enabled, route to a configured provider.
7. Validate proposed tool calls against schemas, permissions and risk policy.
8. Ask for confirmation before sensitive or externally visible actions.
9. Execute the permitted task and verify the result where possible.
10. Report completed, partially completed or failed steps honestly.
11. Save only memory the user has permitted.

## 4. Learning and tutor engine

The tutor should adapt explanations to the learner's chosen subject and level. Initial learning experiences should include:
- English speaking practice with conversational role-play.
- Grammar, vocabulary, sentence formation and pronunciation feedback where speech services support it.
- Reading comprehension, writing practice and translation exercises.
- Step-by-step teaching for user-selected subjects.
- Short quizzes, hints, worked examples and revision sessions.
- Learner-controlled goals and progress summaries.

The tutor must explain corrections kindly, distinguish verified facts from uncertain answers, and encourage practice rather than simply giving answers. Learning history and progress should be stored only with user control. It is an educational aid, not a substitute for a qualified teacher in every context.

## 5. India curriculum and exam knowledge layer

### 5.1 Content organization

Represent each learning resource with metadata:
- Country and jurisdiction.
- Board or authority (for example, national board, state board, open schooling or recruiting body).
- State/region where applicable.
- Class/grade, subject, topic and learning outcome.
- Language/medium, edition and academic year.
- Exam name, stage, paper and syllabus version where applicable.
- Source URL, publisher/authority, publication date, access date and license/usage rights.

### 5.2 Source priority

Prefer primary and lawful sources:
- NCERT and official national education resources.
- State SCERTs, state education departments and official board portals.
- NIOS and other official open-schooling resources.
- Official exam/recruitment authority notifications, syllabi, eligibility rules and sample/previous papers where publicly released.
- Openly licensed educational content and materials the user is authorized to provide.

Use secondary explanations only as supplementary references. Preserve source attribution and dates. Do not scrape restricted portals or bypass access controls.

### 5.3 Answer and teaching pipeline

1. Identify the question's subject, level, board/state and likely topic.
2. Ask for missing context only when it materially changes the answer.
3. Retrieve relevant trusted source material when available.
4. Generate a level-appropriate explanation with steps, formulas or diagrams as appropriate.
5. For mathematics and science, show reasoning and units; validate calculations independently where possible.
6. Cite or identify source material and clearly mark generated practice content.
7. Offer a short check question or practice exercise to confirm understanding.

### 5.4 Government exam preparation

Support configurable exam profiles with official syllabus mapping, eligibility and pattern references, topic-wise study plans, original practice questions, mock tests, explanations, revision schedules and progress tracking. Time-sensitive details such as dates, vacancies, eligibility and exam patterns must be refreshed from the relevant official authority before being presented as current.

### 5.5 Copyright and completeness

Do not copy or redistribute copyrighted textbooks, coaching notes or paid question banks without permission. Link to lawful sources, index user-provided materials only where permitted, and create original explanations and practice questions. The platform must not claim to contain every book or every possible question. It should communicate source coverage and uncertainty honestly.

## 6. Model provider interface

All model providers should implement a shared contract for availability, capability metadata, request execution, streaming where supported, cancellation and error reporting. Provider credentials must be stored outside source control using platform secure storage.

Provider selection must be transparent. Local-only mode must not send prompts to a remote provider. Online providers may have their own usage limits, policies, costs and availability; UniversalAI cannot remove those external limitations.

## 7. Tool and integration interface

Each integration should declare:
- Supported platform and app/service.
- Authentication and permission requirements.
- Input/output schema.
- Whether the action is read-only or changes external state.
- Risk level and confirmation requirement.
- Timeout, cancellation and verification behavior.
- Known limitations and fallback behavior.

Prioritize official APIs and documented platform interfaces. Some apps expose no public API or block automation. Android sandboxing and accessibility policies also limit cross-app control. Do not promise that every app can be controlled or that private app data can be accessed.

## 8. Workflow engine

The workflow engine should break a user request into explicit steps, check prerequisites, execute only allowed tools, preserve task state, recover from recoverable failures and show a concise activity log. It must not silently perform high-impact actions. Sensitive actions require explicit user confirmation.

## 9. Android constraints

Android background execution, notification access, microphone access, accessibility services and cross-app actions are restricted by OS permissions and device policies. The app must use documented APIs, explain permissions and provide a user-visible way to stop background services. It must not promise unrestricted control of other apps.

## 10. Resource strategy

The phone and reference PC are modest-resource devices. Start with a small application shell and provider abstraction. Add optional quantized local models only after measuring RAM, storage, latency, battery and thermal behavior. Heavy inference can optionally be delegated to an online provider or a paired PC when the user enables it.

## 11. Iterative engineering loop

**Build → Test → Find Gaps → Improve → Build Next**

Every module should have a small scope, documented acceptance criteria, automated tests where practical and target-device testing before release. Use user-reported failures and observed test results to prioritize improvements.

## 12. Current implementation status

This document describes the intended architecture. It is not evidence that these modules are already implemented. The repository currently contains planning documentation only.