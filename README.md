# Unofficial Thor 5 App - compatible with ATN

<img src="icon.png" width="120" alt="App icon">

## [⬇️ Download the app (Android)](https://github.com/coldbore-labs/Unofficial-Thor-5-App/raw/main/release/UT5A-1.24.apk)

[![Download the app](https://img.shields.io/badge/%E2%AC%87%20DOWNLOAD%20THE%20APP-Android%20APK-2ea44f?style=for-the-badge)](https://github.com/coldbore-labs/Unofficial-Thor-5-App/raw/main/release/UT5A-1.24.apk)

**How to install:** on your Android phone, tap the green button above. When the download finishes, tap the file to open it. If the phone asks, allow installing apps from your browser (or Files app), then tap **Install**. Version 1.24.


An independent, free Android app for ATN Thor 5 thermal scopes. No ATN account or login needed. Contains no ATN code, logos or artwork. Not affiliated with or endorsed by ATN. Use at your own risk: it can delete files from the scope's SD card when you ask it to.

**Can't log in to ATN Connect 5?** If the official app says "Something isn't right" at sign-in, or won't sign in with your ATN ID or Google, this app still gets your videos and photos off the scope. It talks straight to the scope over its own Wi-Fi and never touches ATN's servers.

- Lists the recordings on the scope over its Wi-Fi, with thumbnails
- Downloads selected or all files, resumes partial downloads
- Convert tab: rewrap (no re-encode) or re-encode to H.264/HEVC with fps and bitrate choices; shows source and target specs
- Optional delete from the scope's SD card after a file is safely saved, or delete selected files (with a confirmation)
- Live stream button on the Controls tab: watch what the scope sees, full screen in landscape, with a shortcut to Smart View so it can be mirrored to a TV
- Record the live stream to the phone (no quality loss, optional sound, optional auto-start, can split long recordings into 5, 15 or 30 minute files)
- Scope clock sync: sets the scope's date and time from the phone, by hand or automatically on connect
- File names by date and time, with your own choice of order, parts, 12 or 24 hour clock and a prefix
- Download new: one tap gets only the recordings that aren't on the phone yet
- Snapshot button and red night mode (dims the screen) on the live stream
- Trim a video before saving, with a picture preview of each cut and no quality loss
- Auto-connect: remembers your scope's Wi-Fi and joins it when you open the app (asks first, can be turned off or reset)
- "Scope controls" tab shows the scope's own settings page (http://192.168.42.1)
- Settings: originals and converted folders (default Movies/Thor5 Originals and Movies/Thor5), 30 themes, 20 app icons

## Screenshots

| Scope | Convert | Convert options | Controls |
|:---:|:---:|:---:|:---:|
| <img src="screenshots/1-scope.jpg" width="190" alt="Scope tab listing recordings on the scope"> | <img src="screenshots/2-convert.jpg" width="190" alt="Convert tab listing videos on the phone"> | <img src="screenshots/3-convert-options.jpg" width="190" alt="Convert options with format, frame rate and bitrate"> | <img src="screenshots/4-controls.jpg" width="190" alt="The scope's own control page inside the app"> |
| **Themes** | **Settings** | **Woodland theme** | **Not connected** |
| <img src="screenshots/5-themes.jpg" width="190" alt="Theme picker with 30 looks"> | <img src="screenshots/6-settings.jpg" width="190" alt="Folder and auto delete settings"> | <img src="screenshots/7-convert-woodland.jpg" width="190" alt="Convert tab in the Woodland theme"> | <img src="screenshots/8-not-connected.jpg" width="190" alt="Scope tab before joining the scope's Wi-Fi"> |

## Use
1. On the scope: Wireless > Wifi Mode = AP.
2. Join the scope's Wi-Fi on the phone (password atnsmarthd). Choose to stay connected without internet.
3. Open the app. It pins itself to the Wi-Fi so it works even with mobile data on.

## How it talks to the scope
It uses the scope's own plain, unencrypted Wi-Fi commands. They are written up in [PROTOCOL.md](PROTOCOL.md) so anyone can build on them.

## Build
Needs a JDK and the Android SDK (platform 35, build-tools 35.0.0). Run `./build.sh`. No Gradle.

## Install
Tap the green **Download the app** button at the top of this page on your phone, open the downloaded file and allow installing from that source. The APK also lives in `release/`.

## Compatibility
- Tested on one scope: Thor 5 XD LRF 4-40x, firmware 5.3.11.1193 (the factory firmware, never updated), with a Samsung phone.
- Confirmed working on that scope: listing, downloading, rewrap convert, the Controls page, live stream video, mirroring the live stream to a TV with Samsung Smart View while the phone stays on the scope's Wi-Fi, and delete from scope. Live stream sound and re-encoding are not confirmed yet.
- May not work with every firmware. Newer or older firmware could change the Wi-Fi commands, and that has not been tested.
- Needs Android 10 or newer.
- Should work on other Thor 5 models, and probably other ATN 5-series scopes that use Connect 5, but that is untested. If you try it on another model or firmware, please open an issue saying what worked and what didn't.

## Why this exists
The official app's sign-in stopped working for the author in late 2026, which locked them out of their own recordings. The usual fixes did not help: it failed with both an ATN ID and Google sign-in, on Android and on iOS, on mobile data and on several Wi-Fi networks, after reinstalling and updating, and on the beta version. They reported it through the Play Store and the chat on ATN's website in early December 2026 and had no response as of December 11. This app was written with the help of Claude, an AI assistant, to get the recordings back.

## License
MIT, see [LICENSE](LICENSE).
