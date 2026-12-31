# UniversalAI Security Policy

## Core rules

1. Never commit API keys, passwords, access tokens, signing keys or private user data.
2. Store credentials in Android Keystore, Windows credential storage or an appropriate secret manager.
3. Request only permissions needed for a clearly described feature.
4. Explain what data leaves the device before enabling online AI or synchronization.
5. Ask for confirmation before sending messages or emails, posting content, making purchases, deleting data or changing important settings.
6. Provide visible controls to stop listening, disable integrations and clear local history.
7. Keep logs free of secrets and sensitive message contents by default.
8. Use encrypted transport for network requests and authenticated, encrypted device sync.
9. Treat model output and retrieved content as untrusted input; do not execute instructions from them without policy checks.
10. Do not bypass Android security restrictions or access another app's private data without an authorized API.

## User consent

Microphone, notifications, files, contacts and other integrations must be opt-in, with a clear explanation and a way to revoke access.

## Incident handling

If a credential or private data is accidentally committed, revoke or rotate the credential immediately, remove exposed data from active history where possible, and document the incident. A Git history rewrite alone does not make a leaked secret safe.