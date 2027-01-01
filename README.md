# UniversalAI

UniversalAI is a modular personal AI platform planned for Android and Windows. It follows a hybrid architecture: useful on-device capabilities when offline, with optional online AI services when connected. Its long-term direction is an extensible AI workspace that can coordinate models, tools, apps and workflows through supported integrations.

## Vision

Build one personal AI platform that can grow over time rather than a fixed chatbot. It should support conversation, research, voice, files, memory, model choice, task automation and interactive learning. New capabilities should be addable as independent modules without redesigning the whole application.

UniversalAI aims to address practical limitations of single-model assistants through user-controlled memory, multiple model providers, local capabilities, verifiable task execution and integrations. It does not modify ChatGPT or remove restrictions imposed by other services or operating systems.

## Project principles

- Keep UniversalAI separate from Universal Tasker AI and all other projects.
- Prefer free and open-source components where practical.
- Support Android first, with a Windows desktop companion.
- Design for modest hardware; the reference PC has an Intel Core i3-10105, 8 GB RAM and Intel UHD Graphics 630.
- Offline-first for local features; online services are optional and user-configured.
- Use modular adapters for AI models, apps, tools and integrations.
- Never install software, delete files, or modify a user's existing projects without explicit approval.
- Protect credentials and private data. Never commit API keys, tokens, passwords, or personal records.
- Require explicit confirmation before sending messages, emails, posting content, making purchases, deleting data or performing other sensitive external actions.
- Verify actions and report failures honestly; never claim a task succeeded without evidence.

## Planned capability areas

1. Conversational AI, reasoning support and Hindi/English interaction.
2. Voice input, speech output and user-controlled listening.
3. English speaking coach, grammar and vocabulary tutor, pronunciation practice, reading, writing and interactive lessons.
4. All-subject tutor: mathematics, science (physics, chemistry, biology), languages, social sciences, computer studies and other learner-selected subjects.
5. India-wide curriculum support: configurable class, board, state, medium and syllabus profiles, including national and state-board learning paths.
6. Government exam preparation: configurable exam profiles, official syllabus mapping, study plans, practice questions, mock tests, explanations and progress tracking.
7. User-controlled long-term memory and searchable knowledge.
8. Multiple online AI providers behind a common adapter interface.
9. Optional local model support where device resources allow.
10. Image, screen and document understanding through supported APIs.
11. Research and browser-based workflows where permitted.
12. Tool-based task execution and Android integrations.
13. Windows desktop, file and productivity workflows.
14. Plugin/connector architecture for adding supported third-party apps and services.
15. Optional encrypted synchronization between the user's devices.
16. Testing, task history, cancellation and safe recovery.

## India learning and exam preparation

The planned education knowledge layer should organize content by subject, grade/class, board, state, language/medium, academic year and exam. It should prioritize official and legally reusable sources such as NCERT, state SCERT/education-board publications, NIOS, official board syllabi, and official government recruitment/exam notifications and syllabi. Where available, it may index official sample papers, previous-year papers and openly licensed learning materials.

It should explain answers step by step, show working for mathematics, identify the relevant topic and syllabus, create practice sets and revision plans, and distinguish sourced facts from generated explanations. Exam dates, eligibility, syllabus and pattern are changeable and must be checked against current official notices.

UniversalAI must not claim to contain every book or every question in India. Copyrighted textbooks and paid question banks may not be copied or redistributed without permission. The platform can link to lawful sources, index user-provided files where permitted, and generate original explanations and practice questions.

## Development method

Work iteratively:

**Build → Test → Find Gaps → Improve → Build Next**

Start with a small, reliable Android foundation. Add one capability at a time, test it on target hardware, document limitations and use real failures to prioritize the next feature.

## Development status

This repository contains the Android starter project, its CI build workflow and project documentation. The Android app now includes a basic chat UI, encrypted local conversation storage, configurable HTTPS AI provider settings, and a consent-gated self-improvement suggestion flow. Suggestions and their AI analyses are encrypted locally with Android Keystore AES-GCM. GitHub Actions Debug APK builds #45 and #46 completed successfully; this confirms compilation and artifact upload, not installation or runtime testing on a physical device. A real provider response still depends on the user configuring a compatible provider and consenting to data transmission. Earlier local UniversalAI work included a mock backend, Windows WPF/Bridge components, encrypted-storage and provider-gateway foundations, and reported tests; those source files are not yet present in this repository and their historical test results must be re-verified after source recovery. See [Existing Work Reconciliation](docs/EXISTING_WORK_RECONCILIATION.md). Planned features must not be described as available until code is integrated and tested.

## Documentation

- [Architecture](docs/ARCHITECTURE.md)
- [Development roadmap](docs/DEVELOPMENT_ROADMAP.md)
- [Hardware report](docs/HARDWARE_REPORT.md)
- [Security policy](docs/SECURITY_POLICY.md)
- [Test plan](docs/TEST_PLAN.md)\n- [Existing work reconciliation](docs/EXISTING_WORK_RECONCILIATION.md)

## First implementation milestone

Create a minimal Android application shell with a clean chat screen, then add local conversation storage and a provider abstraction that can later support local and online models.