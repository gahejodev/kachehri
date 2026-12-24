# Kachehri — Sindhi Messenger (Android prototype)

**Developer:** Gahejo Dev (Zeeroz)

Native Android prototype built with Kotlin, Jetpack Compose, Room and optional Firebase integrations. It includes a Sindhi-language interface, local demo chats, status screens and call-screen mockups.

## Security status — not production-ready

**Do not use Kachehri for private or sensitive communications.** The current `E2EEEngine` derives its AES key deterministically from the chat identifier. Anyone who knows that identifier can reproduce the key. AES-GCM is a sound primitive when used correctly, but this implementation is not a secure messaging protocol.

The QR-like graphic, demo safety number, contact verification flag, call-security indicators and encryption inspector are not proof of identity or encryption. The inspector now describes the actual prototype limitations instead of claiming Double Ratchet or zero server knowledge. The demo identity screen no longer reports a successful QR match or allows a fake verification action.

Firestore rules intentionally deny all access. Do not loosen them until authenticated participant identities, membership authorization and emulator attack tests exist. Local sign-up is SharedPreferences-only and does not create a cloud identity. Firebase Auth, OAuth configuration and two-device integration are not complete.

See [SECURITY_ARCHITECTURE_DECISION.md](SECURITY_ARCHITECTURE_DECISION.md) for the required protocol, identity, key-storage, server authorization, testing and release sequence.

## Before production

- Adopt a maintained, independently reviewed E2EE protocol implementation; do not write custom key exchange or ratchet code.
- Implement per-device identity keys, Android Keystore protection, authenticated session setup, key changes and recovery.
- Integrate Firebase Authentication and strict Firestore chat-membership rules; test unauthorized cross-user access.
- Replace demo identity/safety screens with real protocol-bound verification or remove them.
- Implement real calling and media encryption, or remove security claims from call screens.
- Verify disappearing messages, media, local storage, retention, backups, privacy disclosures and account deletion.
- Complete automated tests, two-device physical QA, signed release build and Play testing.

## Project details

- Android application ID: `com.aistudio.kachehri.secmsg` (legacy ID; do not change without a planned migration).
- Kotlin source package currently uses `com.example`.
- Visible app name: **Kachehri**.

## Build

Open the repository in Android Studio and sync Gradle. No successful release build or physical-device QA is claimed.

© Gahejo Dev / Zeeroz.
