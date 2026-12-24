# CheatDeck architecture

Android application ID: `com.vxncius.cheatdeck`.

Offline, open-source companion for built-in single-player cheat codes. No ads, network permission, memory modification or online cheats.

## MVP
- Kotlin Android app targeting classic GTA Vice City (`com.rockstargames.gtavc`).
- User-authorized floating overlay and experimental InputMethodService sending key events only to the selected game.
- Shared JSON catalog with per-game and per-edition compatibility metadata.
- Validate ASPIRINE on a real device before claiming compatibility.
- Windows Rust client using SendInput in a later milestone.
- GitHub Actions standard runners for APK and Windows builds; publish tagged releases after testing.

## Layout
`android/`, `desktop/`, `catalog/games/`, `schemas/`, `.github/workflows/`.
