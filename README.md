# UniversalAI

UniversalAI is a modular personal AI platform planned for Android and Windows, using a hybrid architecture: lightweight on-device capabilities when offline and optional online AI services when connected.

## Project principles

- Keep UniversalAI separate from Universal Tasker AI and all other projects.
- Prefer free and open-source components where practical.
- Support Android first, with a Windows desktop companion.
- Design for modest hardware; the user's reference PC has an Intel Core i3-10105, 8 GB RAM and Intel UHD Graphics 630.
- Offline-first for local features; online services are optional.
- Never install software, delete files, or modify a user's existing projects without explicit approval.
- Protect credentials and private data. Never commit API keys, tokens, passwords, or personal records.
- Require explicit confirmation before sending messages, emails, making purchases, or performing other sensitive external actions.

## Planned capabilities

1. Conversational AI with Hindi and English support.
2. Voice input and text-to-speech.
3. Local memory with user controls.
4. Optional online AI provider integration.
5. Local model support where device resources allow.
6. Image and document understanding.
7. Tool-based task execution and Android integrations.
8. Windows companion and secure device synchronization.

## Development status

This repository is the initial project foundation. No production AI model, backend, Android APK, or automation capability is implemented yet. Features will be added incrementally and tested before being described as available.

## Documentation

- [Architecture](docs/ARCHITECTURE.md)
- [Development roadmap](docs/DEVELOPMENT_ROADMAP.md)
- [Hardware report](docs/HARDWARE_REPORT.md)
- [Security policy](docs/SECURITY_POLICY.md)
- [Test plan](docs/TEST_PLAN.md)

## Initial milestone

Create a minimal Android application shell, then add a chat interface and a provider abstraction that can later support local and online models.