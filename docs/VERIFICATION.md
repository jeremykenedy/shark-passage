# Shark Passage verification

## Version 1.1.0 candidate

The native 3D renderer replaces the recorded clips. Local settings, installer, finite geometry and continuous motion tests pass. The signed renderer was reviewed on the Google TV API 34 emulator, including native settings, default Whale shark Preview and the Great White choice. Images at different times show movement. The final APK DEX matches the approved build. The physical measurements below apply to the earlier video renderer.

# Historical version 1.0.0 checks

| Device | Result |
| --- | --- |
| Physical Fire TV AFTDEC012E, API 30 | Preview rendered and exited. The original screensaver and timers remained in place. |
| Physical Fire TV AFTALMO, API 28 | Preview rendered and exited. The active screensaver and timers stayed unchanged. |
| Google TV API 34 emulator | Select opened Preview. Back returned to settings. Automatic idle started the dream and Select ended it. |

The physical display capture is 1920x1080. The thumbnail uses an earlier preview with the default settings. Eight short SurfaceFlinger samples on two Fire TVs measured 30.0 to 30.24 frames per second. These samples do not establish sustained performance, thermal behavior or 4K output.

The [thumbnail source](../art/screenshots/preview-source-firetv.png) is an unedited Fire TV capture before packaging. The [gallery](CONFIGURATION.md) shows the signed release. Settings resolver and installer tests passed their full line and branch coverage gates.

Physical Fire OS automatic idle, reboot persistence and other models remain unverified. Volunteers with other devices can report the model, OS and observed behavior on [GitHub](https://github.com/jeremykenedy/shark-passage/issues).
