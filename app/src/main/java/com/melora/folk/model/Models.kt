package com.melora.folk.model

import androidx.annotation.DrawableRes
import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color

enum class RegionFilter(val label: String) {
    ALL("All India"),
    NORTH("North"),
    SOUTH("South"),
    EAST("East"),
    WEST("West"),
    CENTRAL("Central"),
    NORTHEAST("Northeast")
}

enum class InstrumentFamily(val label: String) {
    ALL("All"),
    STRING("String"),
    PERCUSSION("Percussion"),
    WIND("Wind"),
    MELODIC("Melodic")
}

enum class SeasonFilter(val label: String) {
    ALL("All Seasons"),
    SPRING("Spring"),
    MONSOON("Monsoon"),
    AUTUMN("Autumn"),
    WINTER("Winter")
}

enum class RagaScale(val intervalsSemitones: List<Int>, val droneRootHz: Double) {
    MAND(listOf(0, 2, 4, 7, 9, 12, 14), 220.0),          // Rajasthan
    YAMAN(listOf(0, 2, 4, 6, 7, 9, 11, 12), 246.94),    // Evening devotional
    BHAIRAV(listOf(0, 1, 4, 5, 7, 8, 11, 12), 196.0),   // Dawn mystic
    KHAMAJ(listOf(0, 2, 4, 5, 7, 9, 10, 12), 261.63),   // Garba / celebratory
    PAHADI(listOf(0, 2, 4, 7, 9, 12), 293.66),          // Mountain / Bihu
    SHIVARANJANI(listOf(0, 2, 3, 7, 9, 12), 233.08),    // Soulful folk
    DESH(listOf(0, 2, 5, 7, 11, 12), 220.0),            // Monsoon / Baul
    KAFI(listOf(0, 2, 3, 5, 7, 9, 10, 12), 207.65)      // Punjabi / Bhangra
}

enum class TalaPattern(val label: String, val beats: Int, val accents: List<Int>) {
    KEHERWA("Keherwa • 8 Beats", 8, listOf(0, 4)),
    DADRA("Dadra • 6 Beats", 6, listOf(0, 3)),
    RUPAK("Rupak • 7 Beats", 7, listOf(0, 3, 5)),
    GARBA("Garba • 6 Beats", 6, listOf(0, 2, 4)),
    BIHU("Bihu • 4 Beats", 4, listOf(0, 2)),
    ADI("Adi • 8 Beats", 8, listOf(0, 4, 6))
}

@Immutable
data class FolkTrack(
    val id: String,
    val title: String,
    val artist: String,
    val state: String,
    val region: RegionFilter,
    val tradition: String,
    val durationSec: Int,
    val bpm: Int,
    val raga: RagaScale,
    val tala: TalaPattern,
    val mood: String,
    val story: String,
    val keyInstruments: List<String>,
    val melodyPattern: List<Int>,
    val accentColor: Color,
    @DrawableRes val artworkRes: Int,
    val voiceType: String = "plucked"
)

@Immutable
data class FolkTradition(
    val id: String,
    val name: String,
    val state: String,
    val region: RegionFilter,
    val era: String,
    val tagline: String,
    val description: String,
    val history: String,
    val season: String,
    val instruments: List<String>,
    val danceForm: String,
    val culturalRole: String,
    val accentColor: Color,
    @DrawableRes val artworkRes: Int
)

@Immutable
data class FolkInstrument(
    val id: String,
    val name: String,
    val originState: String,
    val region: RegionFilter,
    val family: InstrumentFamily,
    val material: String,
    val description: String,
    val playingStyle: String,
    val culturalRole: String,
    val demoScale: RagaScale,
    val demoBpm: Int,
    val voiceType: String,
    val accentColor: Color
)

@Immutable
data class FolkFestival(
    val id: String,
    val name: String,
    val month: String,
    val season: SeasonFilter,
    val region: RegionFilter,
    val state: String,
    val summary: String,
    val musicAndDance: String,
    val ritualHighlight: String,
    val accentColor: Color,
    @DrawableRes val artworkRes: Int
)

@Immutable
data class UserPlaylist(
    val id: String,
    val name: String,
    val description: String,
    val trackIds: List<String>
)

@Immutable
data class QuizQuestion(
    val id: String,
    val question: String,
    val options: List<String>,
    val correctIndex: Int,
    val explanation: String
)

@Immutable
data class CulturalQuote(
    val text: String,
    val attribution: String,
    val region: String
)

@Immutable
data class FolkCategory(
    val id: String,
    val title: String,
    val subtitle: String,
    val iconKey: String,
    val filterRegion: RegionFilter? = null,
    val keyword: String = "",
    val accentColor: Color
)

@Immutable
data class PopularState(
    val id: String,
    val stateName: String,
    val region: RegionFilter,
    val signatureStyle: String,
    val traditionsCount: String,
    @DrawableRes val photoRes: Int
)

@Immutable
data class FeaturedArtist(
    val id: String,
    val name: String,
    val state: String,
    val specialty: String,
    val bio: String,
    val linkedTrackId: String,
    @DrawableRes val photoRes: Int
)

enum class TamilNaduStyleFilter(val label: String) {
    ALL("All"),
    PARAI("Parai Isai"),
    VILLUPATTU("Villupattu"),
    GAANA("Gaana"),
    TRADITIONAL("Traditional Folk")
}

@Immutable
data class TamilNaduGenreInfo(
    val id: String,
    val style: TamilNaduStyleFilter,
    val title: String,
    val tamilSubtitle: String,
    val era: String,
    val description: String,
    val history: String,
    val instruments: List<String>,
    val culturalHighlight: String,
    val demoVoiceType: String,
    @DrawableRes val photoRes: Int,
    val accentColor: Color
)

@Immutable
data class TamilNaduInstrument(
    val id: String,
    val name: String,
    val tamilName: String,
    val category: String,
    val originRegion: String,
    val materials: String,
    val description: String,
    val history: String,
    val playingTechnique: String,
    val culturalRole: String,
    val demoScale: RagaScale,
    val demoBpm: Int,
    val demoVoiceType: String,
    @DrawableRes val photoRes: Int,
    val accentColor: Color
)

enum class PunjabStyleFilter(val label: String) {
    ALL("All"),
    BHANGRA("Bhangra"),
    BOLIYAN("Boliyan"),
    FOLK("Folk Songs")
}

@Immutable
data class PunjabGenreInfo(
    val id: String,
    val style: PunjabStyleFilter,
    val title: String,
    val punjabiSubtitle: String,
    val era: String,
    val description: String,
    val history: String,
    val instruments: List<String>,
    val culturalHighlight: String,
    @DrawableRes val photoRes: Int,
    val accentColor: Color
)
