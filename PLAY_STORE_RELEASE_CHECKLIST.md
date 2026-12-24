# Kachehri Play Store release gates

Status: **NOT READY TO PUBLISH**. This is a release blocker checklist, not a completion claim.

- [ ] Firebase project created and Android app registered; package ID agreed and configured.
- [ ] Firebase Auth sign-in tested on two devices; OAuth SHA fingerprints and Google services configured.
- [ ] Firestore rules require authentication and validate participant membership for every read/write. Current rules intentionally DENY ALL.
- [ ] Chat IDs, sender IDs and participant membership derive from authenticated UIDs, not local contacts or hard-coded values.
- [ ] Reviewed E2EE protocol library selected, pinned and independently reviewed; no custom protocol implementation.
- [ ] Per-device identity keys, Android Keystore storage, authenticated session setup, key rotation, forward secrecy, replay/out-of-order handling and recovery tested.
- [ ] Safety numbers and QR verification are bound to real protocol identity keys; demo graphics and flags removed.
- [ ] Two-user/two-device integration tests cover key changes, invalid signatures, replay, offline retry and unauthorized Firestore access.
- [ ] Real-time delivery/read receipts, account isolation and expiry semantics verified end to end.
- [ ] Calls use a real calling stack with reviewed media-keying/encryption, or security claims and mock call UI removed.
- [ ] Account deletion UX and backend data deletion/retention process completed; public deletion request URL prepared.
- [ ] Public privacy policy URL and accurate Play Data safety answers published.
- [ ] App identity, icon, copyright, screenshots, content rating and store listing checked.
- [ ] Signed AAB built, installed and tested on physical devices; Android lint, unit and instrumentation tests pass.
- [ ] Internal/closed Play testing completed and production rollout reviewed.

Never commit release signing keys, credentials or service-account private keys.
