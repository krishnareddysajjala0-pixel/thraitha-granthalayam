# త్రైత గ్రంథాలయం (Thraitha Granthalayam)

Standalone Android App, Web App (Cloudflare Workers), and Python FastAPI backend for **99 Telugu Thraitha Siddhantham spiritual books** (`24,029` indexed passages).

## Features
- **Offline 99-book library & search** (SQLite FTS5 trigram + Tanglish mapping like `buddi`, `atma`, `jeevatma`)
- **Sarvam AI Suite**: `bulbul:v4-flash` Telugu narration voices (`Tarun`, `Kavitha`, `Pooja`), `sarvam-105b` grounded Telugu Q&A, `saaras:v3` voice search
- **Free Edge Neural TTS** (`te-IN-MohanNeural` & `te-IN-ShrutiNeural`) on Python backend
- **Gemini AI fallback** (`gemini-3.8-flash-lite-tts` & grounded Q&A)
- **Reader & Audio**: Book reading time estimates, draggable time seek slider, Daily Wisdom, bookmarks, continue reading, 8 topic cards, sleep timer, Tanpura drone (Web), share button, Dark & Bright themes
- **Standalone Android App**: `com.thraitha.granthalu` (installs independently side-by-side with Moksha Music)

## Run Local Web + Backend Server
```bat
start_server.bat
```
Copy `backend/.env.example` to `backend/.env` and add optional `SARVAM_API_KEY` / `GEMINI_API_KEY`.

## Build Android App
```powershell
.\gradlew.bat assembleDebug assembleRelease bundleRelease -x lintVitalAnalyzeRelease -x lintVitalReportRelease -x lintVitalRelease
```
