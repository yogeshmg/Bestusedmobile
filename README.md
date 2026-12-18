# BEST USED MOBILE
**Buy Smart. Verify First.**

This build is a local-first PWA starter for used-smartphone purchase, verification and inspection.

## Included
- Professional responsive dashboard
- 6-step purchase wizard
- Seller/evidence fields with minimal data capture
- IMEI 15-digit checksum validation
- Purchase price and inventory status
- 49 guided diagnostics with PASS / FAIL / MANUAL / N/A
- Health score 0–100 and LOW / REVIEW / HIGH risk
- Locked purchase records + audit trail
- Local IndexedDB storage
- Local app PIN (SHA-256 hash)
- Local JSON backup/restore
- Browser print report
- Customer inspection checklist
- Offline service worker / PWA shell
- Explicit Android/browser limitation notices

## Important production notes
This browser build intentionally does **not** fake Android-only diagnostics. Battery health, sensor values, call state, installed packages, secure hardware state, etc. require a native Android layer and appropriate permissions/APIs.

For production use, add a native Android wrapper/app for:
- secure key storage / Android Keystore
- biometric unlock
- MediaStore/private evidence vault
- camera + 30-second declaration video capture
- QR session transport with expiry and one-time token
- native diagnostics where legally/technically available
- encrypted backup/restore
- secure remote license activation endpoint
- 30-day trial + READ-ONLY enforcement

Business/evidence records should remain local by default. A cloud backend should only handle licensing, app configuration/version data, and temporary inspection coordination if you choose to enable those services.

## Upload to GitHub
Upload all files from this folder into the existing `Bestusedmobile` repository on the `main` branch. Replace the old files with these files. Do not create a new repository.

After upload, open `index.html` through your GitHub Pages deployment (if enabled). For a true Android APK, the native Android layer described above is still required.


<!-- GitHub write access verified by ChatGPT Codex Connector. -->
