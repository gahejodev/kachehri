# Kachehri security architecture decision

Status: **BLOCKING — no production private messaging**

## Decision

Do not build a new cryptographic protocol in application code. Do not describe the current prototype as end-to-end encrypted. The current implementation derives an AES key from a chat identifier; anyone who knows that identifier can reproduce it. AES-GCM is an authenticated-encryption primitive, but using it with a public, deterministic key does not make a secure messaging protocol.

The current safety number, QR-like matrix, emoji code, verification flag, encryption inspector and encrypted-call visuals are demo UI only. They do not prove identity, provide forward secrecy, or encrypt calls.

## Required target architecture

1. **Protocol:** adopt a maintained, independently reviewed implementation of the Signal Protocol (or another protocol selected after documented security review). Prefer a supported library and its documented session/pre-key APIs; do not hand-roll X3DH/PQXDH, Double Ratchet, skipped-message key storage, group key management or wire formats.
2. **Identity:** bind accounts to Firebase Authentication UIDs. Each device gets a distinct identity key pair generated on-device. Private key material must be protected by Android Keystore. Never derive keys from phone numbers, usernames, chat IDs, Firebase document IDs or other public identifiers.
3. **Sessions:** authenticate initial key agreement; persist protocol state transactionally per peer/device; support pre-key replenishment, device changes, key rotation, replay handling, out-of-order delivery and session reset according to the selected library.
4. **Verification:** show safety numbers only when computed from actual protocol identity keys and expose a real comparison/QR payload cryptographically bound to those keys. A user toggle must never stand in for a verified comparison.
5. **Server:** Firestore stores opaque routing metadata and ciphertext only. Rules must require Firebase Authentication and validate chat membership on every read/write. The present deny-all rules are intentional and must not be loosened until the participant model and emulator tests exist.
6. **Calls:** do not display an encrypted-call claim until a real calling stack and independently reviewed keying/media encryption design are implemented.
7. **Recovery:** document device transfer, lost-device recovery, key changes and account deletion. Do not silently restore private identity keys from unprotected cloud backups.

## Safe implementation sequence

- Define authenticated user, device and conversation membership schemas.
- Choose and pin the maintained protocol library after checking Android compatibility, license, maintenance status, security advisories and supported protocol version.
- Implement identity-key storage and a two-device session handshake behind a feature flag.
- Add tests for two independent users/devices, bad signatures, replay, out-of-order messages, identity-key change, deleted/reinstalled app, and unauthorized Firestore access.
- Run an external security review before enabling the feature for users.

## Current release policy

- Keep Firestore rules deny-all until authenticated participant authorization is implemented.
- Keep prominent prototype warnings.
- Do not use Kachehri for private or sensitive communications.
- Do not publish as a secure messenger or claim E2EE, forward secrecy, verified contacts, disappearing-message guarantees or encrypted calls.
