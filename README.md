# OrangitazSolitaire

A single-file solitaire collection with 17 games. Open `index.html` in any browser, or install the Android app.

## Games

Klondike (Draw 1, Draw 3, and Draw 3 with 3 passes), Spider (1, 2 and 4 suits), Spiderette, Scorpion, FreeCell, Baker's Dozen, Yukon, Canfield, Forty Thieves, Pyramid, TriPeaks, Golf and Aces Up.

## Playing

- **Move cards** by dragging them, or tap a card and then tap where it should go. Tap a selected card again to send it to a foundation if it fits. In Pyramid, TriPeaks, Golf and Aces Up you can tap a card to play it, or drag it onto its partner, the waste pile, the discard pile or an empty column.
- **Hint** highlights a good move (press again for the next best). If nothing useful is left, a banner says so and offers Undo or a new deal.
- **Auto** moves every available card to the foundations as a single undo step. When a game can no longer be lost, it finishes itself (turn this off in Settings; tap the screen to stop it).
- **Undo** goes back one move at a time.
- **Games in progress are saved** per game, so you can switch games or close the app and carry on later.
- **Daily deal** is the same shuffle for everyone each day, with a streak counter.
- **Settings:** table colour, card back, four-colour suits, large card text, sound, vibration and auto-finish.

Wins, games played and best times are kept per game in the browser's local storage.

## Android APK

Every push to `main` builds a release APK with GitHub Actions (`.github/workflows/android.yml`). Download `Solitaire-<version>.apk` (for example `Solitaire-1.0.6.apk`) from the repo's **Releases** page (the `latest` release, which always holds just the newest build), then install it. You may need to allow installs from your browser or file manager the first time. The app can check for newer builds itself (Menu, Check for updates) and links you to the download.

The app is a thin WebView wrapper around `index.html`. It serves the page from a virtual https origin (so saved games and the update check work), keeps the screen on, and handles the back button.

### Signing

To sign with the same key as the other card game apps, add these repository secrets (Settings, Secrets and variables, Actions): `KEYSTORE_BASE64`, `KEYSTORE_PASSWORD`, `KEY_ALIAS`, `KEY_PASSWORD`. Without them the build falls back to a throwaway debug key, and the APK cannot be installed over one signed with the real key.

To build locally, copy `index.html` to `app/src/main/assets/index.html` and run `gradle assembleRelease` (Android SDK and JDK 17 required).
