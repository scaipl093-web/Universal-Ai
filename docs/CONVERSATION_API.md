# Conversation API Contract

Status: proposed implementation contract. This document is not evidence that an API server or real model integration already exists.

## Goals

Provide one stable conversational contract for Android and Windows clients. Keep model providers behind the gateway so clients do not contain provider-specific business logic or API secrets.

## Base path and versioning

- API version: v1
- Base path: /api/v1
- Content type: application/json; charset=utf-8
- All timestamps: UTC ISO-8601.
- Every request should carry a client-generated requestId for diagnostics and safe retry handling.

## Health

GET /health

Response:
- status: ok | degraded
- apiVersion: string
- providerStatus: configured | not_configured | unavailable
- timestamp: UTC ISO-8601

Do not include secrets, raw provider errors or personal conversation data in health output.

## Create a conversational response

POST /chat/completions

Request:
- requestId: string
- conversationId: string
- messages: ordered array of { role: system | user | assistant, content: string }
- options:
  - providerId: optional configured provider identifier
  - modelId: optional model identifier
  - temperature: optional bounded number, if supported
  - maxOutputTokens: optional positive integer, bounded by server policy
  - stream: boolean

Rules:
- The client sends only the context needed for this request.
- The server validates message count and payload size.
- The server must not silently switch to a paid provider.
- Provider and model selection must be visible to the user.
- If no provider is configured, return a structured provider_not_configured error. Never fabricate an assistant answer.

Success response:
- requestId: string
- conversationId: string
- responseId: string
- message: { role: assistant, content: string }
- provider: { providerId: string, modelId: string }
- usage: optional provider-reported token counts
- finishReason: stop | length | other

## Streaming

POST /chat/stream

Use Server-Sent Events where supported. Events:
- response.started: requestId, responseId
- response.delta: text fragment
- response.completed: finishReason, provider, optional usage
- response.error: structured error

Clients must support cancellation and must not persist incomplete assistant messages as completed responses. If streaming is not available for a provider, the gateway may return a normal completion response using the same message semantics.

## Cancellation

POST /chat/requests/{requestId}/cancel

Response:
- requestId
- status: cancellation_requested | already_completed | not_found

Cancellation is best-effort and must not be reported as completed until the provider call has stopped or the server confirms its terminal state.

## Error format

All errors use:
- error.code
- error.message: user-safe explanation
- error.retryable: boolean
- error.requestId
- error.retryAfterSeconds: optional

Initial codes:
- provider_not_configured
- provider_authentication_failed
- provider_rate_limited
- provider_unavailable
- provider_timeout
- request_too_large
- invalid_request
- request_cancelled
- internal_error

Never return API keys, authorization headers, raw stack traces or unredacted provider payloads.

## Conversation context and history

- conversationId is an opaque client-visible identifier.
- The API does not assume that local history is server history.
- Clients may send a bounded context window.
- Long-term memory is a separate opt-in capability and is not implicitly inferred from chat history.
- The server must not train on or retain prompts beyond the configured provider/service behavior; disclose actual provider retention terms in the product before enabling a provider.

## Security and privacy

- Use TLS for remote transport.
- Authenticate clients before enabling cross-device or remote access.
- Provider credentials are stored only in server-side or OS-backed secure storage.
- Never put provider credentials in APK resources, source code, logs, crash reports or GitHub Actions artifacts.
- Redact secrets and sensitive headers from diagnostics.
- Apply per-user request limits and payload limits.
- User consent is required before sending conversation content to an online provider.

## Acceptance tests

1. Missing provider returns provider_not_configured and no assistant message.
2. Valid provider request returns a real provider response.
3. Follow-up includes the intended conversation context.
4. Timeout returns provider_timeout and can be retried.
5. Rate limit returns provider_rate_limited with retry metadata when available.
6. Cancellation is surfaced honestly.
7. Secret values never appear in logs or errors.
8. A provider failure never becomes a fabricated success response.
9. Online requests are blocked when the user selected local-only mode.
10. Both Android and Windows clients can use the same contract.
