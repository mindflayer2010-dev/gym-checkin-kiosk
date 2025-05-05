# gym-checkin-kiosk — kiosk mode for members

A full-screen kiosk for the front turnstile that resets itself after every member and has an operator fallback.

## When to use this

- Members look at the tablet on the turnstile and the gate opens on a match.
- You want everything on the phone, with no server round trip
- You are happy to read and change about a dozen small Kotlin files

## When not to

- You need to check ID documents as well. Use https://github.com/faceonlive/idv-agent instead.
- You need central matching across many sites. This keeps its data on one device.
- You need a security-certified product. This is example code.

## Setup

- [ ] `app/libs/` needs the FaceOnLive aar; it comes from https://github.com/FaceOnLive/Face-Recognition-SDK-Android.
- [ ] Copy `local.properties.example` to `local.properties` and set `face.license`. Licences are issued against a machine code (see `FaceSdk.machineCode`).
- [ ] Sync Gradle in Android Studio (JDK 17).
- [ ] Deploy to a phone, not an emulator.
- [ ] Tap the screen to start a check. Long-press anywhere to open the operator PIN prompt.

## Under the hood

`KioskController` is a small state machine (attract, capturing, result, back to attract) driven by timers. The activity takes a still with CameraX `ImageCapture`, runs identify on the engine worker, and a long press opens an operator PIN prompt for the manual path.

Built on the on-device FaceOnLive SDK ([Android SDK](https://github.com/FaceOnLive/Face-Recognition-SDK-Android), [liveness SDK](https://github.com/FaceOnLive/Face-Liveness-Detection-SDK-Android)). Nothing is uploaded for the check itself.
