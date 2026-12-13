# Black Gold Login Demo

A standalone Android login UI prototype built in Java. It is intentionally a demo:
- It does not connect to a server.
- It does not save or transmit usernames or passwords.
- The Sign In button only validates that both fields are non-empty and displays a demo notice.
- No Internet permission is declared.

## Build using an Android phone

1. Open this repository's Actions tab.
2. Select "Build Android APK".
3. Tap "Run workflow" (or wait for the push-triggered build).
4. Open the completed workflow run and download the BlackGoldLogin-debug-apk artifact.
5. Extract the artifact ZIP; it contains app-debug.apk.
6. Install the APK on your Android phone.

This is a debug UI prototype, not a production authentication application. For real authentication, use a backend you control, HTTPS, server-side password hashing, rate limiting, and account recovery. Never embed server secrets in the APK.
