# PICO Quest Experience

A first Android prototype for PICO 4, inspired by the visual layout of a VR home interface.

## Important limitations

- This is a standalone Android app, not a replacement for the PICO system launcher.
- It does not install Meta Horizon OS or unlock Quest-only software.
- Quest-only games still require official PICO compatibility or a supported port.
- The first version is a 2D interface prototype. It is not yet a native 3D OpenXR home environment.

## Build

GitHub Actions builds a debug APK on every push to `main`.
Open **Actions**, select the latest successful workflow run, and download the artifact named `PICO-Quest-Experience-debug`.

Package: `com.pic.questexperience`
Minimum Android version: 8.0 (API 26)
