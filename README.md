# Earn Your Scroll

An early Android prototype for a task-first TikTok focus lock.

## Build an APK without a computer
1. Open the repository's **Actions** tab.
2. Select **Build Android APK** and run the workflow (or wait for the automatic build after a push).
3. Open the completed workflow run.
4. Under **Artifacts**, download `earn-your-scroll-debug-apk`.
5. Extract the ZIP and install the APK on your Android phone. Android may ask you to allow installation from that source.

## Enable blocking
Open Earn Your Scroll, save a task, tap **Enable app-blocking permission**, then enable the Earn Your Scroll accessibility service in Android Settings.

## Current prototype limitations
- The app detects TikTok package launches and displays a blocking screen while a saved task is locked.
- Task text and written proof are stored locally on the phone.
- **AI proof review is not implemented.** Saving proof does not approve it or unlock TikTok.
- Photo evidence, AI backend, notifications, reward-time countdown, account sync and robust tamper resistance are not implemented.
- Accessibility-based blocking is not impossible to bypass. Test on the actual device and review the permissions carefully.

This is a development debug APK workflow, not a Play Store release.
