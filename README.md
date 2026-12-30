# UserLogin

Developed by Dr. Zeeshan Bhatti

## Overview
`UserLogin` (package: `com.drzeeshan.userlogin`, version `1.0`) — An Android Studio Java classroom example implementing a complete authentication flow with splash screen, login, registration, forgot password, home screen, and SQLite (`DBHelper`).

## Learning Objectives
- Understanding Android Studio project structure and Activity lifecycle.
- Building responsive XML layouts and handling user interactions in Java.
- Configuring Gradle Kotlin DSL builds with AndroidX and Material Components.

## Technologies Used
- **Language:** Java (Java 11)
- **UI & Layouts:** XML, Material Components (`1.13.0`)
- **AndroidX Libraries:** `appcompat` (`1.7.1`), `activity` (`1.11.0`), `constraintlayout` (`2.2.1`)
- **Build System:** Gradle 8.13 (Kotlin DSL) with Android Gradle Plugin 8.11.2
- **Testing Dependencies:** JUnit 4, AndroidX JUnit, Espresso

## Project Structure
```text
UserLogin/
├── app/
│   ├── build.gradle.kts
│   └── src/main/
│       ├── AndroidManifest.xml
│       ├── java/com/drzeeshan/userlogin/
│       │   ├── DBHelper.java
│       │   ├── ForgetPasswordActivity.java
│       │   ├── HomeActivity.java
│       │   ├── MainActivity.java
│       │   ├── RegisterActivity.java
│       │   └── SplashActivity.java
│       └── res/layout/
│           ├── activity_forget_password.xml
│           ├── activity_home.xml
│           ├── activity_main.xml
│           ├── activity_register.xml
│           └── activity_splash.xml
├── gradle/
│   ├── libs.versions.toml
│   └── wrapper/
├── build.gradle.kts
├── settings.gradle.kts
├── gradle.properties
├── gradlew
└── gradlew.bat
```

## Requirements
- **Android Studio:** Compatible with AGP 8.11.2
- **JDK:** Java 11
- **Gradle:** 8.13 (configured via Gradle Wrapper)
- **Android SDK:** `minSdk 24`, `compileSdk 36`, `targetSdk 36`

## How to Run
1. Clone or download this repository.
2. Open **Android Studio** and select **Open**.
3. Choose the `UserLogin` folder.
4. Wait for Gradle Sync to finish and run on an emulator or device (API 24+).

## Educational Purpose
This project is an educational example for teaching Android application development.

## Author
Dr. Zeeshan Bhatti

GitHub:
https://github.com/DrZeeshanBhatti
