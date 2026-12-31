# UniversalAI Architecture

## 1. Goals

UniversalAI is a modular hybrid AI platform for Android and Windows. It should continue to provide useful local functions without internet access and optionally use remote AI services when online.

## 2. High-level modules

- **Android client:** chat UI, voice input/output, permissions, local settings and device integrations.
- **Windows client:** desktop chat, file workflows and optional local inference.
- **AI orchestration:** routes requests to an available local or online provider.
- **Model adapters:** common interface for local and remote model providers.
- **Memory:** user-approved preferences and conversation context, with inspect/edit/delete controls.
- **Tools:** narrowly scoped actions such as file search or opening supported apps.
- **Sync service:** optional encrypted synchronization between the user's devices.
- **Security layer:** permission checks, confirmation gates, secrets handling and audit events.

## 3. Hybrid request flow

1. Receive a text or voice request.
2. Convert voice to text on-device where supported.
3. Classify whether the request can be handled locally.
4. If a suitable local capability is available, use it.
5. Otherwise, if the user has enabled online access, route to a configured provider.
6. For tool actions, check permissions and show a confirmation when the action is sensitive.
7. Return the result and record only the memory the user has permitted.

## 4. Provider interface

All model providers should implement a shared contract for availability, capability metadata, request execution, cancellation and error reporting. Provider-specific credentials must be stored outside source control using platform secure storage.

## 5. Android constraints

Android background execution, notification access, microphone access and cross-app actions are restricted by OS permissions and device policies. The app must use documented APIs, explain permissions, and provide a user-visible way to stop background services. It must not promise unrestricted control of other apps.

## 6. Resource strategy

The phone and reference PC are modest-resource devices. Start with a small application shell and remote provider adapter. Add optional quantized local models only after measuring RAM, storage, latency and battery use.

## 7. Current implementation status

This document describes the intended architecture. It is not evidence that these modules are already implemented.