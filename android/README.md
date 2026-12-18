# NEXUS 11 native Android foundation

This directory contains the isolated Kotlin/Jetpack Compose Android module.
It does not wrap or replace the existing React/Capacitor application.

## Current implementation

- Kotlin and Jetpack Compose with Material 3
- Android application ID `com.nexus11.app`
- Native splash, login preview, bottom navigation, dashboard, library, notes and profile screens
- Min SDK 24 and target/compile SDK 35
- Gradle 8.10.2, Android Gradle Plugin 8.7.3 and Kotlin 2.0.21
- Dependencies staged for DataStore, Retrofit/OkHttp/Moshi, Room and WorkManager

## Important limitation

The login, dashboard, library, notes and profile screens are UI foundations only.
No account session or backend data is fabricated. Authentication will remain unavailable
until the server exposes and authorizes `/api/auth/login`, `/api/auth/register`,
`/api/auth/logout` and `/api/bootstrap`.

The NEXO AI, live analytics, 3D, notifications and admin features are not implemented yet.
Gemini credentials must remain server-side.

## Required backend contract before live integration

The backend source/API schema is missing from this repository. Confirm:

- HTTPS base URL and environment configuration
- Secure session format, cookie/token storage and CSRF policy
- `/api/bootstrap`
- `/api/auth/login`, `/api/auth/register`, `/api/auth/demo`, `/api/auth/logout`
- `/api/profile`, `/api/profile/avatar`, `/api/profile/password`
- `/api/notes`, `/api/notes/{id}`, `/api/notes/{id}/preview`
- `/api/quizzes`, `/api/quizzes/{id}`, `/api/quizzes/{id}/attempt`
- `/api/ai/history`, `/api/ai/chat`, `/api/ai/chat/stream`
- `/api/study-logs`, `/api/models-3d`, `/api/analytics`, `/api/notifications`
- `/api/admin/overview`, `/api/admin/config`, `/api/admin/reset-config`
- `/api/admin/upload-asset`, `/api/admin/users`
- Server-side role and owner authorization for every admin endpoint
- Error JSON, pagination, upload limits and file MIME rules

## Build prerequisites

Install an Android SDK using Android Studio's SDK Manager (recommended) or the
official Android SDK Command-Line Tools. Do not install SDK components into
system directories unless you explicitly intend a system-wide setup.

- JDK 17 or JDK 21
- Android SDK Platform 35
- Android SDK Build Tools 35.0.0
- Android SDK Platform Tools

### Android Studio SDK Manager

1. Install and open Android Studio.
2. Open **Tools → SDK Manager**.
3. In **SDK Platforms**, enable **Android 15.0 ("Vanilla Ice Cream") / API 35**.
4. In **SDK Tools**, enable **Android SDK Build-Tools 35.0.0**,
   **Android SDK Platform-Tools**, and **Android SDK Command-line Tools (latest)**.
5. Press **Apply**, review the selected components, accept the license, then
   press **OK** and wait for installation to finish.
6. In **File → Settings → Build, Execution, Deployment → Build Tools → Gradle**,
   set **Gradle JDK** to JDK 17 or JDK 21.

### Official command-line tools

Download and install the Android SDK Command-Line Tools from
https://developer.android.com/studio#command-line-tools-only into a
user-writable SDK directory such as `$HOME/Android/Sdk`. Then run:

```sh
SDK="$HOME/Android/Sdk"
"$SDK/cmdline-tools/latest/bin/sdkmanager" --sdk_root="$SDK" \
  "platforms;android-35" \
  "build-tools;35.0.0" \
  "platform-tools"
"$SDK/cmdline-tools/latest/bin/sdkmanager" --sdk_root="$SDK" --licenses
```

Set `ANDROID_HOME` to that SDK directory in the shell that will build the app.
Set `JAVA_HOME` to the selected JDK 17 or JDK 21 installation for terminal builds;
the project does not pin a machine-specific Java path. Verify with:

```sh
java -version
"$ANDROID_HOME/platform-tools/adb" version
```

Then run:

```sh
cd android
./gradlew assembleDebug
```

The APK will be at:

`android/app/build/outputs/apk/debug/app-debug.apk`

Release signing, Play signing, unit tests and instrumentation tests must be configured
after the live API contract and secrets are available.
