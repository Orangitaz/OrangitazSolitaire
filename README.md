# OrangitazSolitaire

A single-file solitaire collection. Open `index.html` in any browser, or serve it with GitHub Pages.

## Games

Klondike (Draw 1 and Draw 3), Spider (1, 2 and 4 suits), FreeCell, Yukon, Canfield, Forty Thieves, Pyramid, TriPeaks, Golf and Aces Up.

## Controls

- Tap a card to select it, then tap where it should go.
- Tap a selected card again to send it to a foundation if it fits.
- Pyramid, TriPeaks, Golf and Aces Up work by tapping cards directly.
- Buttons: Undo, New deal, Restart (same deal), Auto (move available cards to the foundations), Games (variant menu).

Wins, games played and best times are saved per variant in the browser's local storage.

## Android APK

Every push to `main` builds a release APK with GitHub Actions (`.github/workflows/android.yml`). Download `Solitaire.apk` from the repo's **Releases** page (the `latest` release) or from the workflow run's artifacts, then install it on your phone. You may need to allow installs from your browser or file manager the first time.

### Signing

To sign with the same key as the other card game apps, add these repository secrets (Settings, Secrets and variables, Actions): `KEYSTORE_BASE64`, `KEYSTORE_PASSWORD`, `KEY_ALIAS`, `KEY_PASSWORD`. Without them the build falls back to a throwaway debug key.

The app is a thin WebView wrapper around `index.html`. To build locally, copy `index.html` to `app/src/main/assets/index.html` and run `gradle assembleRelease` (Android SDK and JDK 17 required).
