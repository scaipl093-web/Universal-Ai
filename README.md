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
4. Teacher/tutor mode for explaining topics step by step, quizzes, homework help and progress tracking.
5. User-controlled long-term memory and searchable knowledge.
6. Multiple online AI providers behind a common adapter interface.
7. Optional local model support where device resources allow.
8. Image, screen and document understanding through supported APIs.
9. Research and browser-based workflows where permitted.
10. Tool-based task execution and Android integrations.
11. Windows desktop, file and productivity workflows.
12. Plugin/connector architecture for adding supported third-party apps and services.
13. Optional encrypted synchronization between the user's devices.
14. Testing, task history, cancellation and safe recovery.

The goal is broad extensibility, not a claim that every app or every digital action can be controlled. Integrations depend on official APIs, platform permissions, service terms and device capabilities.

## Development method

Work iteratively:

**Build → Test → Find Gaps → Improve → Build Next**

Start with a small, reliable Android foundation. Add one capability at a time, test it on target hardware, document limitations and use real failures to prioritize the next feature.

## Development status

This repository currently contains the initial project documentation and planning files. No production AI model, backend, Android APK or automation capability is implemented yet. Planned features must not be described as available until code is implemented and tested.

## Documentation

- [Architecture](docs/ARCHITECTURE.md)
- [Development roadmap](docs/DEVELOPMENT_ROADMAP.md)
- [Hardware report](docs/HARDWARE_REPORT.md)
- [Security policy](docs/SECURITY_POLICY.md)
- [Test plan](docs/TEST_PLAN.md)

## First implementation milestone

Create a minimal Android application shell with a clean chat screen, then add local conversation storage and a provider abstraction that can later support local and online models.