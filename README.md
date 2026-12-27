<p align="center">
  <a href="https://github.com/jeremykenedy/shark-passage#gh-light-mode-only"><picture><source media="(max-width: 600px) and (prefers-reduced-motion: reduce)" srcset="art/banner-mobile-still-light.17c61221ed50.svg"><source media="(prefers-reduced-motion: reduce)" srcset="art/banner-still-light.561707565d70.svg"><source media="(max-width: 600px)" srcset="art/banner-mobile-light.a2bf83ef34ae.svg"><img src="art/banner-light.f819fa3771b4.svg#gh-light-mode-only" alt="Shark Passage" width="800"></picture></a>
  <a href="https://github.com/jeremykenedy/shark-passage#gh-dark-mode-only"><picture><source media="(max-width: 600px) and (prefers-reduced-motion: reduce)" srcset="art/banner-mobile-still-dark.06713631b74a.svg"><source media="(prefers-reduced-motion: reduce)" srcset="art/banner-still-dark.d9a7b1be3228.svg"><source media="(max-width: 600px)" srcset="art/banner-mobile-dark.5506ab00fabb.svg"><img src="art/banner-dark.bbddd7741bd3.svg#gh-dark-mode-only" alt="Shark Passage" width="800"></picture></a>
</p>

<p align="center">Sharks in motion.</p>

<p align="center"><strong><a href="https://github.com/jeremykenedy/fire-tv-toolkit#desktop-app">Install with Fire TV Toolkit</a></strong><br>Download Toolkit for macOS, Windows or Linux, connect your TV and open <a href="https://github.com/jeremykenedy/fire-tv-toolkit/blob/main/docs/DESKTOP.md#install-all-screensavers">Screensavers</a>.</p>

<p align="center">
  <a href="https://github.com/jeremykenedy/shark-passage/actions/workflows/ci.yml"><img src="https://github.com/jeremykenedy/shark-passage/actions/workflows/ci.yml/badge.svg" alt="Build and coverage"></a>
  <a href="LICENSE"><img src="https://img.shields.io/badge/License-Apache_2.0-blue.svg" alt="Apache 2.0"></a>
</p>
<p align="center">
  <a href="https://github.com/jeremykenedy"><img src="https://img.shields.io/github/followers/jeremykenedy?label=Follow" alt="Follow on GitHub"></a>
  <a href="https://github.com/jeremykenedy/shark-passage/stargazers"><img src="https://img.shields.io/github/stars/jeremykenedy/shark-passage?label=Star" alt="Star on GitHub"></a>
  <a href="https://github.com/sponsors/jeremykenedy"><img src="https://img.shields.io/badge/Sponsor-GitHub-pink.svg" alt="Sponsor on GitHub"></a>
</p>

[Download Shark Passage 1.1.0](https://github.com/jeremykenedy/shark-passage/releases/tag/v1.1.0) and choose **Preview animation** to try it on your TV. If you enjoy it, please star this repository on GitHub.

[![Great white sharks on Google TV](art/screenshots/white-api34-1.1.0.png)](docs/SCREENSHOTS.md)

## Table of contents

- [Features](#features)
- [Requirements](#requirements)
- [Installation](#installation)
- [Fire TV Toolkit](#fire-tv-toolkit)
- [Documentation](#documentation)
- [License](#license)

## Features

| Feature | What you can do | Guide |
| --- | --- | --- |
| Scenes | Swim with great white, whale, hammerhead or reef sharks. | [Gallery](docs/CONFIGURATION.md) |
| Movement | Set swimming speed, current and independent animals. | [Controls](docs/CONFIGURATION.md) |
| Framing | See the full scene or bring the sharks closer. | [Framing](docs/CONFIGURATION.md) |
| Water | Set sunlight, particles, color, edge shade and brightness. | [Lighting](docs/CONFIGURATION.md) |

## Requirements

Android 6.0 (API 23) or newer with OpenGL ES 2.0. The installer needs Python 3 and ADB with an authorized TV connection. See the [device checks](docs/VERIFICATION.md) for measured results.

## Installation

Download [the APK and checksum](https://github.com/jeremykenedy/shark-passage/releases/tag/v1.1.0). From a checkout of this repository, the guided installer can also download and check the latest release.

```sh
python3 install.py --serial YOUR_TV_IP:5555
```

Open **Shark Passage** and choose **Preview animation**. Press Back to return. Use your TV's screensaver picker to make Shark Passage active. Installing it leaves the current screensaver and sleep timer in place.

Repeat the installer command to update without deleting preferences. Select another screensaver before uninstalling with `python3 install.py --serial YOUR_TV_IP:5555 --uninstall`. The installer does not change screensaver selection or TV timers. Uninstalling removes this app's preferences.

## Fire TV Toolkit

[Fire TV Toolkit](https://github.com/jeremykenedy/fire-tv-toolkit) provides guided ADB setup, screensaver installation, launcher choices, TV timers and supported settings protection.

```sh
git clone https://github.com/jeremykenedy/fire-tv-toolkit.git
cd fire-tv-toolkit
node setup.js
```

Use a Toolkit version that lists `shark-passage`. The install command also updates an existing copy. Select a different screensaver before removal.

```sh
firetv-screensavers --install=shark-passage --yes
firetv-set-screensaver --set=shark-passage --yes
firetv-screensavers --uninstall=shark-passage --yes --force
```

Fire TV UI discovers an installed protected DreamService and opens its app-owned settings. If your download catalog omits Shark Passage, use the standalone installer above.

## Documentation

- [Controls](docs/CONFIGURATION.md)
- [Native screenshots](docs/SCREENSHOTS.md)
- [Device checks](docs/VERIFICATION.md)
- [Build and tests](docs/BUILDING.md)
- [Integration guide](docs/INTEGRATION.md)
- [Release notes](docs/v1.1.0.md)
- [Historical 1.0.0 notes](docs/v1.0.0.md)

## License

The app uses the [Apache License 2.0](LICENSE). Historical footage credits remain in [project notices](NOTICE).
