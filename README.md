# Poly Cat Runner 3D: Hoa's Slipper Escape

**Get the APK:** GitHub, Actions tab, open a run, Artifacts, `app-debug`. It is not in the Code tab.
Push the folder contents (including `.github`) to the repo root.

A Kotlin WebView app running `app/src/main/assets/index.html` offline (Three.js r128 bundled).

**Test:** an Android phone with USB debugging gives the truest frame rate.

**Play Store:** add release signing with an upload key, run `gradle bundleRelease`, and increase
`versionCode` for every upload. The app requests no permissions and sends no data.
Personal accounts created after 13 Nov 2023 need 12 testers opted in for 14 continuous days.
