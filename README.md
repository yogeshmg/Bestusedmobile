# BEST USED MOBILE
**Buy Smart. Verify First.**

Professional used-smartphone purchase, inspection, evidence and inventory system.

## V3 upgrade

- Premium mobile-first retailer dashboard
- 6-step purchase wizard
- 49 guided checks with PASS / FAIL / MANUAL / N/A
- IMEI checksum validation and purchase blocking when IMEI evidence is not verified
- Health score 0–100 and LOW / REVIEW / HIGH risk
- Locked purchase records and audit trail
- Local IndexedDB data model
- 30-day trial with READ-ONLY mode after expiry
- 30-second seller declaration video capture
- Android native security bridge scaffold
- Android Keystore AES-GCM encrypted evidence storage when running inside the native APK
- Biometric verification bridge for Android
- Customer inspection sessions with expiry
- Secure-backend contract for one-time QR sessions
- Secure license activation contract
- PWA/offline shell and GitHub Pages deployment
- Android APK GitHub Actions build workflow

## Security model

Retailer purchase/evidence data remains local by default.

The browser version can capture video and store it in IndexedDB, but browser storage is not equivalent to Android Keystore-protected encrypted storage. The Android wrapper uses an Android Keystore AES-GCM key for evidence files.

The secure license and cross-device QR session endpoints are intentionally server-side. Never put a master activation code, private signing key, Firebase Admin key or API secret in frontend JavaScript.

Configure a trusted HTTPS backend and set BEST_USED_API_BASE in browser storage only after deployment. Until then, the app clearly labels local customer sessions as demo/local and does not pretend they are secure cross-device sessions.

## Android APK

The native project is under android/.

It provides:
- Android WebView shell
- Camera + microphone permission bridge
- Biometric prompt
- Android Keystore AES-GCM evidence encryption bridge
- HTTPS-only WebView URL
- GitHub Actions debug APK build

The current APK shell loads the GitHub Pages web application. For a fully offline packaged APK, the web assets should be copied into android/app/src/main/assets/www and loaded locally in a later release.

## Backend

backend/license-api.example.js documents the HTTPS API boundary for:
- POST /v1/license/activate
- POST /v1/license/validate
- POST /v1/session/create
- POST /v1/session/read

The example deliberately returns NOT_CONFIGURED until a real server-side database/KV and signing/entitlement system are connected.

## Important diagnostic limitation

This app does not fake Android-only values. Battery health, installed packages, secure hardware state, call state, sensor telemetry and similar protected values require native Android APIs and permissions. Unsupported checks remain MANUAL/N/A.

## Deployment

For web:
1. Enable GitHub Pages for the main branch.
2. Open the deployed index.html.
3. Keep retailer records local unless a backend is intentionally enabled.

For Android:
1. Open GitHub Actions.
2. Run Build BEST USED MOBILE APK manually.
3. Download the generated debug APK artifact.

## Production checklist

Before commercial rollout:
- connect a real HTTPS license backend
- implement server-side license signing/entitlements
- implement one-time QR session storage and expiry
- add encrypted backup/restore using Android Keystore
- package web assets locally for offline APK use
- test camera, biometric, storage and lifecycle behavior across Android versions
- complete Play Store/privacy/legal review
