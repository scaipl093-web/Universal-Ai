# UniversalAI Security Policy

## Core rules

1. Never commit API keys, passwords, access tokens, signing keys or private user data.
2. Store credentials in Android Keystore, Windows credential storage or an appropriate secret manager.
3. Request only permissions needed for a clearly described feature.
4. Explain what data leaves the device before enabling online AI or synchronization.
5. Ask for confirmation before sending messages or emails, posting content, making purchases, deleting data or performing other sensitive external actions.
6. Provide visible controls to stop listening, disable integrations and clear local history.
7. Keep logs free of secrets and sensitive message contents by default.
8. Use encrypted transport for network requests and authenticated, encrypted device sync.
9. Treat model output, tool results and retrieved content as untrusted input; do not execute instructions from them without policy checks.
10. Do not bypass Android security restrictions or access another app's private data without an authorized API.
11. Use least-privilege tool permissions and explicit allowlists for automation.
12. Verify externally visible actions and report uncertainty or failure rather than claiming success.
13. Do not allow a model to silently rewrite, install or deploy its own code. Proposed self-improvements require review, tests and user approval.
14. Respect third-party service terms, API limits and platform restrictions.

## User consent

Microphone, notifications, files, contacts, accessibility, location and other integrations must be opt-in, with a clear explanation and a way to revoke access. Local-only mode must be clearly distinguished from online processing.

## Automation safety

Read-only operations should be separated from actions that change external state. High-impact or irreversible actions require a clear confirmation step. Provide task history, cancellation and recovery where technically possible.

## Incident handling

If a credential or private data is accidentally committed, revoke or rotate the credential immediately, remove exposed data from active history where possible, and document the incident. A Git history rewrite alone does not make a leaked secret safe.