# Hotel self check-in: step-up check

Asks a guest for a face check only when a risk rule fires, so most sessions are never interrupted.

## If it doesn't work

| Symptom | Likely cause |
|---|---|
| "no licence" in logcat | `face.license` is missing from `local.properties` |
| Build cannot find the SDK classes | the aar is not in `app/libs/` |
| Everything is rejected as not live | testing on an emulator or a photo of a screen; use a real phone and a real face |
| Slow or frozen UI | an engine call is running on the main thread; use `FaceEngine.worker` |
| Right person keeps failing | lighting, or an enrolment photo that is old or blurry. Guests are often tired and in travel clothes with phones in hand; give them a retry before you send them to the desk. |

## Setup

1. Grab `facerecognitionsdk.aar` from https://github.com/FaceOnLive/Face-Recognition-SDK-Android and drop it in `app/libs/`.
2. You need a licence key. The machine code comes from `FaceSdk.machineCode(context)`; put the key you get back in `local.properties` as `face.license`.
3. Import the project in Android Studio. It builds with compileSdk 34 and minSdk 24.
4. Use a physical device; liveness needs a real camera.
5. Press the two buttons: a small action clears at once, the big one from a new device asks for a face check.

## Notes

FaceOnLive provides the engine ([Android](https://github.com/FaceOnLive/Face-Recognition-SDK-Android), [liveness](https://github.com/FaceOnLive/Face-Liveness-Detection-SDK-Android)); this project is the use-case code on top of it.

For the server-side version of this whole flow, see https://github.com/faceonlive/idv-agent.
