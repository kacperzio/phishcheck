# PhishCheck 🎣

Phishing or real? A small offline quiz app for Android (German, English, Russian) that trains you to spot scam emails and text messages.

- Kotlin + Jetpack Compose, no permissions, no tracking, no ads
- 30 example messages from fictional companies, 10 random per round
- Built by GitHub Actions: every push to `main` produces a signed `.aab` (for Google Play) and an `.apk` (for testing) under **Actions → latest run → Artifacts**

## Signing secrets

| Secret | Content |
|---|---|
| `KEYSTORE_BASE64` | Upload keystore, base64-encoded |
| `KEYSTORE_PASSWORD` | Keystore password |
| `KEY_ALIAS` | Key alias |
| `KEY_PASSWORD` | Key password |

## Privacy policy

Served via GitHub Pages from `docs/`: https://kacperzio.github.io/phishcheck/datenschutz.html
