# WinFlow 4.0 — The Rebirth

All-new app: new name, new identity, new features.

## Brand & identity
- Renamed **Mi-FreeForm Enhanced → WinFlow** ("float freely")
- New package `com.winflow.app`, new app class `WinFlow`
- New launcher icon: layered floating windows with a flow wave, electric-blue gradient
- New palette: deep navy `#0B1E3F` → blue `#2563EB` → sky `#0EA5E9` with cyan `#22D3EE` accent
- Modern airy surfaces, softer dark mode, refined Material 3 theming with dynamic color

## New features
- **Snap to screen edge** — drag a window near a screen edge and it snaps flush into place
- **Double-tap to close** — double-tap the control bar to close the window instantly
- **Privacy screen (secure window)** — FLAG_SECURE hides window contents from screenshots and the recent apps list
- **Haptic feedback** — subtle vibration when the window snaps or docks
- All new toggles live in Settings → Floating window behavior

## Technical
- versionCode 4000 / versionName 4.0.0
- Full package rename across 70+ Kotlin files, AIDL, manifest, Xposed init (`com.winflow.app.hook.*`)
- Adaptive icons incl. monochrome themed-icon support
- New settings wired to real window behavior (snap, close, secure, haptics)
