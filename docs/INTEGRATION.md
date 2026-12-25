# Host integration contract

| Field | Value |
| --- | --- |
| Saver ID | `shark-passage` |
| Repository | `jeremykenedy/shark-passage` |
| Package | `com.jeremykenedy.sharkpassage` |
| Dream | `com.jeremykenedy.sharkpassage/.PassageDreamService` |
| Settings | `com.jeremykenedy.sharkpassage/.SettingsActivity` |
| APK | `shark-passage.apk` |
| Checksum | `shark-passage.apk.sha256` |
| Preview | `res/drawable-nodpi/screensaver_preview.jpg` |
| Schema | `content://com.jeremykenedy.sharkpassage.settings/schema` |
| Values | `content://com.jeremykenedy.sharkpassage.settings/settings` |

Use [the 1.0.0 release](https://github.com/jeremykenedy/shark-passage/releases/tag/v1.0.0) and verify the APK against its checksum. The signing certificate SHA256 is `f43eaf6b930277a431a6be857d9bd5021dbe75cfaffdd5e697e1d4419cbbcbc1`.

Query the provider for accepted values, then write one key at a time. Settings apply when the next preview or dream begins.

```sh
adb -s YOUR_TV_IP:5555 shell content query --uri content://com.jeremykenedy.sharkpassage.settings/schema
adb -s YOUR_TV_IP:5555 shell content update --uri content://com.jeremykenedy.sharkpassage.settings/settings --bind key:s:scene --bind value:s:hammerhead
```

The provider exposes only visual preferences. Fire TV UI discovers the installed DreamService independently of its download catalog. For a new catalog pin, check the exact release size and digest, regenerate the preview from the reviewed scene, and verify selection, preview and Back on TV. The Toolkit registry uses the same ID, component and APK name.

The preview activity is `com.jeremykenedy.sharkpassage/.PreviewActivity`. API 23 is the minimum. The release APK has 42132519 bytes. Its SHA-256 digest is `a3bbd5785623768041a752f390fa589e711c7ad45abf71e6005e852f34d6491d`.
