<<<<<<< HEAD
# MELORA — Indian Folk Music & Culture

A modern Android application built with **Kotlin**, **Jetpack Compose**, and **Material 3** celebrating Indian folk music, traditions, instruments, and seasonal festivals in a refined **royal purple, warm cream, and antique gold** mobile design.

## Features

- **Home (Discover)** — Featured soundscape hero banner with custom folk artwork and rotating gold mandala, quick stats, regional traditions carousel, cultural quote of the day, region filters, and playable folk track list.
- **Explore (Traditions & Atlas)** — Live search across traditions, states, dances, and instruments, interactive Cultural Atlas regional filter cards, and detailed heritage cards covering history, season, instruments, dance forms, and related tracks.
- **Sounds (Instrument Gallery)** — Filterable catalog of iconic Indian folk instruments (*String, Percussion, Wind, Melodic*) with material/craft notes, playing styles, and **live synthesized sound previews**.
- **Festivals (Cultural Calendar)** — Seasonal calendar (*Spring, Monsoon, Autumn, Winter*) highlighting music, dance, and ritual traditions across India with persisted **Remind/Save** toggles.
- **Library & Daily Heritage Quiz** — Saved favorite tracks, bookmarked traditions, saved festivals, custom user-created collections/playlists, and an interactive **5-question Indian Folk Heritage Quiz** with persisted best score.
- **Built-In Folk Audio Synthesizer (`FolkAudioEngine`)** — Zero-dependency `AudioTrack` PCM synthesizer generating warm tanpura drones, modal raga melodies (Mand, Yaman, Bhairav, Khamaj, Pahadi, Shivaranjani, Desh, Kafi), and tala percussion pulses (Keherwa, Dadra, Rupak, Garba, Bihu, Adi).
- **Persistent Mini-Player & Full-Screen Now Playing Sheet** — Rotating mandala medallion, interactive seek scrubber, skip prev/next, shuffle, repeat, favorite toggle, add-to-collection picker, and cultural story notes.

## Design Palette

| Role | Name | Hex |
|---|---|---|
| Primary | Royal Purple | `#3D1C5A` |
| Deep Hero | Velvet Night | `#220E35` |
| Accent | Plum Accent | `#6B3FA0` |
| Background | Cream Canvas | `#FAF5EA` |
| Surface | Warm Alabaster | `#FFFDF8` |
| Gold Accent | Antique Gold | `#C99A3B` |
| Highlight Gold | Bright Gold | `#E8C56E` |

## Project Structure

```
app/src/main/java/com/melora/folk/
├── MainActivity.kt              # Navigation shell, mini-player & modal routing
├── audio/
│   └── FolkAudioEngine.kt       # Real-time AudioTrack raga & percussion synthesizer
├── data/
│   ├── FolkRepository.kt        # Curated folk tracks, traditions, instruments, festivals & quiz
│   └── MeloraPreferences.kt     # SharedPreferences persistence for favorites, playlists & scores
├── model/
│   └── Models.kt                # Immutable domain models, ragas, talas & filters
└── ui/
    ├── components/
    │   └── MeloraComponents.kt  # Mandala canvas, equalizer, chips, badges, cards & mini-player
    ├── screens/
    │   ├── HomeScreen.kt
    │   ├── ExploreScreen.kt
    │   ├── InstrumentsScreen.kt
    │   ├── FestivalsScreen.kt
    │   └── LibraryScreen.kt
    ├── sheets/
    │   ├── NowPlayingSheet.kt
    │   └── DetailSheets.kt      # Tradition detail, Instrument detail & Quiz dialogs
    └── theme/
        ├── Color.kt
        ├── Theme.kt
        └── Type.kt
```

## Build & Install

Open this folder in **Android Studio**, or build from the command line:

```powershell
gradle assembleDebug
```

Output APK: `app/build/outputs/apk/debug/app-debug.apk` (also copied to `MELORA-1.0.0.apk` after build).
Install on a connected Android device with:

```powershell
adb install -r MELORA-1.0.0.apk
```

## Tech Stack

- **AGP**: `8.7.2`
- **Kotlin**: `2.0.21`
- **Compose BOM**: `2024.12.01`
- **compileSdk / targetSdk**: `35`
- **minSdk**: `24` (Android 7.0+)
=======
# melora-1
>>>>>>> 5c4b930e0ce41b90f1735b136f81b1f288ed3f60
