# AI Provider Gateway Specification

Status: implementation specification. No provider is enabled by this document.

## Responsibility

The Provider Gateway is the only layer allowed to communicate with external model providers. Android and Windows clients must never call provider APIs directly and must never contain provider API keys.

## Provider adapter contract

Each adapter must expose:
- providerId and displayName
- supported capabilities (text, streaming, image, audio, tool calling)
- configuration validation without logging secret values
- availability/health check
- complete(request, cancellationToken)
- stream(request, cancellationToken), when supported
- normalized error mapping
- provider/model metadata and usage metadata when returned

All adapters must return the same internal response type. Provider-specific JSON must not leak into client contracts.

## Initial provider onboarding

Do not select or enable a paid provider silently. Before activation:
1. Explain whether the provider is online and what conversation data is transmitted.
2. Explain that provider pricing, limits and retention are controlled by the provider and may change.
3. Obtain explicit user consent.
4. Accept credentials through a secure settings flow, never chat text or source code.
5. Store credentials in Android Keystore-backed storage or Windows Credential Manager / DPAPI, or in a properly secured backend secret store.
6. Verify the credential with a minimal health request that does not send conversation content.
7. Show the configured provider and model to the user.

The first provider should be implemented only after the user chooses the provider and the credential flow is ready. Provider selection must not be guessed from repository availability.

## Routing policy

- Respect the user's Online / Offline / Hybrid mode.
- Local-only mode must never send content to a remote provider.
- Do not silently switch providers, models or pricing tiers.
- If a provider is unavailable, explain the failure and ask before using an alternate provider when the alternate may incur cost or transmit data to another service.
- Preserve the conversation context only to the extent required for the current request.
- Apply configured model capability checks before routing image, audio or tool requests.

## Reliability

- Use bounded connect, read and total request timeouts.
- Support cancellation where provider APIs allow it.
- Retry only safe transient failures, with bounded exponential backoff and jitter.
- Do not automatically retry authentication failures or invalid requests.
- Respect Retry-After and provider rate-limit headers when available.
- Enforce maximum prompt and response sizes.
- Normalize errors to the Conversation API error codes.

## Safety and privacy

- Redact authorization headers, API keys and secret-like values from all logs.
- Do not persist raw provider request/response bodies in diagnostics by default.
- Do not send local files or conversation history unless needed for the request and explicitly covered by user consent.
- Tool calls returned by a model are proposals, not authorization. Validate every tool call against schemas and permissions.
- Require confirmation for externally visible or destructive actions.
- Maintain an auditable record of consent and tool execution without storing unnecessary sensitive content.

## Test matrix

- Valid credentials / invalid credentials.
- Missing credentials.
- Provider timeout and network loss.
- Rate limit and server error.
- Cancellation before send, during request and during stream.
- Streaming interruption and reconnect behavior.
- Secret redaction in success, error and crash paths.
- Online mode / offline mode / local-only mode.
- Provider switch and explicit confirmation.
- Oversized prompt and unsupported capability.
- No-provider state must produce a clear setup prompt, never a fake AI answer.

## Definition of done

A provider is considered integrated only when a real end-to-end request has been tested, normalized errors and cancellation work, secret redaction is verified, consent is recorded, and the Android client can display the actual response. A compiling adapter or settings screen alone is not an integrated AI.
