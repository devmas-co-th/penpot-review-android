# Review for Penpot (Android)
Independent, unofficial open-source review companion for Penpot. Native Kotlin Android application. Not affiliated with Kaleidos or the Penpot project.
## Status
Experimental v0.1.0 PoC: synthetic sample boards, fit, navigation, pinch zoom and pan. No live Penpot server integration, account authentication, comments, or production readiness yet. No network or private design assets are included. Gesture/device UAT is pending.
## Build
JDK 17, Android SDK Platform 35, Android Gradle Plugin 8.7.3, Kotlin 2.0.21, Gradle 8.9. Configure ANDROID_HOME and use ./gradlew :app:assembleDebug.
The debug APK is an experimental prerelease for device testing, not a production-signed app.
## Roadmap
Server configuration and authenticated read-only views; board gallery and prototype flows; anchored review comments; permission and error handling.
## License
Apache License 2.0 for this independent source. No Penpot upstream source is bundled; Penpot itself is MPL-2.0 (https://github.com/penpot/penpot).
