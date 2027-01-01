# Lantern, Phase 1

Email sign-up, sign-in and password reset, phone OTP, unique usernames, profile photos, photo messages, blocking, live 1:1 text chat with sent/read status, offline queueing, light and dark themes.

**Not compiled or tested yet. Not end-to-end encrypted yet:** the Firebase project owner can read messages. Don't use it for real conversations.

## Setup
1. Create a Firebase project. Add an Android app with package `app.lantern`.
2. Put the downloaded `google-services.json` in `app/`.
3. Enable Authentication > Email/Password, and create a Firestore database.
4. Paste `firestore.rules` into Firestore > Rules and publish.
5. Open this folder in Android Studio, sync, and run. APK: Build > Build APK(s).

## Also needed for phase 2
- Enable Authentication > Phone, and add this project's SHA-1 and SHA-256 in Firebase project settings (`keytool -list -v -keystore app/debug.keystore -storepass android`), then download `google-services.json` again.
- Enable Storage (needs the Blaze plan, as does real SMS) and publish `storage.rules`.

## Build the APK without Android Studio
Put this folder's contents (including `.github` and `app/google-services.json`) in a private GitHub repository. Actions > Build APK, then download the `lantern-apk` artifact. The included keystore is for testing only.

## Phase 3
Voice messages with speed control, file, video and audio sharing (25 MB), per-chat lock using the phone's fingerprint or screen lock. Republish both rules files.

## Calls
Republish firestore.rules. Calls across mobile networks often need a TURN server: add TURN_URL, TURN_USER and TURN_PASS to gradle.properties (do not commit real credentials). Incoming calls ring only while Lantern is open; keep it on screen during a call.

## Groups
Republish firestore.rules. Text messages, admins, add and remove members, announcement mode, leave and delete.

## Push notifications
Needs the Blaze plan. Run `cd functions && npm install`, then `firebase deploy --only functions,firestore,storage`. In GitHub, add the repository secret GOOGLE_SERVICES_JSON with the contents of google-services.json.

## Test
Use two devices or emulators with two accounts. Check messaging both ways, read status, airplane mode then reconnect, and restart.

## Database
- `users/{uid}`: username
- `usernames/{name}`: uid
- `chats/{uidA_uidB}`: members, names, last, updatedAt
- `chats/{id}/messages/{id}`: sender, text, at, read

## Roadmap
1. Rest of phase 1: account management, end-to-end encryption (Signal protocol, best added before more features)
2. Groups
3. Media, voice messages, push notifications (Cloud Functions + FCM)
4. Audio and video calls (WebRTC, needs a TURN server), call history
5. Chat lock, privacy controls, blocking, reporting
6. Status, contacts, backup, remaining chat tools and settings, admin panel
