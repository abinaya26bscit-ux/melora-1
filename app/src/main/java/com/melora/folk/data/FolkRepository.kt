package com.melora.folk.data

import com.melora.folk.R
import com.melora.folk.model.CulturalQuote
import com.melora.folk.model.FeaturedArtist
import com.melora.folk.model.FolkCategory
import com.melora.folk.model.FolkFestival
import com.melora.folk.model.FolkInstrument
import com.melora.folk.model.FolkTrack
import com.melora.folk.model.FolkTradition
import com.melora.folk.model.InstrumentFamily
import com.melora.folk.model.PopularState
import com.melora.folk.model.PunjabGenreInfo
import com.melora.folk.model.PunjabStyleFilter
import com.melora.folk.model.QuizQuestion
import com.melora.folk.model.RagaScale
import com.melora.folk.model.RegionFilter
import com.melora.folk.model.SeasonFilter
import com.melora.folk.model.TalaPattern
import com.melora.folk.model.TamilNaduGenreInfo
import com.melora.folk.model.TamilNaduInstrument
import com.melora.folk.model.TamilNaduStyleFilter
import com.melora.folk.ui.theme.AntiqueGold
import com.melora.folk.ui.theme.CrimsonKumkum
import com.melora.folk.ui.theme.ForestSage
import com.melora.folk.ui.theme.IndigoLotuses
import com.melora.folk.ui.theme.PeacockTeal
import com.melora.folk.ui.theme.PlumAccent
import com.melora.folk.ui.theme.RoyalPurple
import com.melora.folk.ui.theme.SaffronOchre
import com.melora.folk.ui.theme.TerracottaRose

object FolkRepository {

    val tracks: List<FolkTrack> = listOf(
        FolkTrack(
            id = "tr_kesariya",
            title = "Kesariya Sand Dunes",
            artist = "Manganiyar Ensemble",
            state = "Rajasthan",
            region = RegionFilter.WEST,
            tradition = "Maand & Manganiyar",
            durationSec = 186,
            bpm = 96,
            raga = RagaScale.MAND,
            tala = TalaPattern.KEHERWA,
            mood = "Regal • Twilight",
            story = "Born in the Thar desert courts, Maand songs welcome travelers with soaring vocal ornaments over shimmering kamayacha bowing and crisp dholak cadences.",
            keyInstruments = listOf("Kamayacha", "Dholak", "Khartal"),
            melodyPattern = listOf(0, 2, 3, 4, 3, 2, 4, 5, 4, 3, 2, 1, 2, 0),
            accentColor = SaffronOchre,
            artworkRes = R.drawable.art_rajasthan,
            voiceType = "bowed"
        ),
        FolkTrack(
            id = "tr_baul_river",
            title = "Moner Manush (River Song)",
            artist = "Lalon Fakir Lineage",
            state = "West Bengal",
            region = RegionFilter.EAST,
            tradition = "Baul Mystic Folk",
            durationSec = 204,
            bpm = 84,
            raga = RagaScale.DESH,
            tala = TalaPattern.DADRA,
            mood = "Soulful • Mystic",
            story = "Wandering Baul minstrels seek the divine within the human heart, keeping hypnotic time with a single-string ektara and ankle bells along rural Bengal rivers.",
            keyInstruments = listOf("Ektara", "Dotara", "Duggi"),
            melodyPattern = listOf(0, 1, 2, 3, 4, 3, 2, 3, 5, 4, 2, 0),
            accentColor = IndigoLotuses,
            artworkRes = R.drawable.art_bengal_baul,
            voiceType = "plucked"
        ),
        FolkTrack(
            id = "tr_temple_dawn",
            title = "Margazhi Gopuram Dawn",
            artist = "Thanjavur Folk Collective",
            state = "Tamil Nadu",
            region = RegionFilter.SOUTH,
            tradition = "Nadaswaram & Thavil",
            durationSec = 172,
            bpm = 104,
            raga = RagaScale.BHAIRAV,
            tala = TalaPattern.ADI,
            mood = "Sacred • Vibrant",
            story = "Before sunrise across temple towns of Tamil Nadu, double-reed nadaswaram melodies intertwine with resonant thavil beats to awaken the courtyard.",
            keyInstruments = listOf("Nadaswaram", "Thavil", "Ilathalam"),
            melodyPattern = listOf(0, 2, 3, 4, 5, 4, 3, 2, 1, 2, 3, 2, 0),
            accentColor = CrimsonKumkum,
            artworkRes = R.drawable.photo_south_nadaswaram_perf,
            voiceType = "nadaswaram"
        ),
        FolkTrack(
            id = "tr_tn_parai_adavu",
            title = "Thappattam Adavu (Parai Isai)",
            artist = "Madurai Parai Kalai Kuzhu",
            state = "Tamil Nadu",
            region = RegionFilter.SOUTH,
            tradition = "Parai Isai",
            durationSec = 168,
            bpm = 134,
            raga = RagaScale.SHIVARANJANI,
            tala = TalaPattern.BIHU,
            mood = "Thunderous • Heroic",
            story = "Rooted in ancient Tamil Sangam battlefields and village announcements, twin bamboo sticks strike taut calfskin frame drums in electrifying interlocking Adavu rhythms and blazing flam rolls.",
            keyInstruments = listOf("Parai (Thappu)", "Bamboo Kucchi", "Salangai"),
            melodyPattern = listOf(0, 2, 3, 4, 3, 2, 0, 2, 3, 5, 4, 2),
            accentColor = TerracottaRose,
            artworkRes = R.drawable.photo_punjab_dhol_perf,
            voiceType = "parai"
        ),
        FolkTrack(
            id = "tr_tn_villupattu",
            title = "Kanyakumari Bow Ballad",
            artist = "Tirunelveli Villisai Troupe",
            state = "Tamil Nadu",
            region = RegionFilter.SOUTH,
            tradition = "Villupattu",
            durationSec = 198,
            bpm = 96,
            raga = RagaScale.YAMAN,
            tala = TalaPattern.DADRA,
            mood = "Storytelling • Devotional",
            story = "Under flickering brass temple lamps, a lead narrator plucks a grand arched bow hung with shimmering brass bells while clay kudam bass and udukkai rhythms weave ancient Tamil legends through the night.",
            keyInstruments = listOf("Villu (Bow)", "Brass Bells", "Kudam", "Udukkai"),
            melodyPattern = listOf(0, 2, 4, 5, 4, 3, 2, 1, 2, 4, 3, 0),
            accentColor = AntiqueGold,
            artworkRes = R.drawable.photo_tn_villupattu,
            voiceType = "villu"
        ),
        FolkTrack(
            id = "tr_tn_gaana",
            title = "Marina Twilight Gaana",
            artist = "North Madras Gaana Sabha",
            state = "Tamil Nadu",
            region = RegionFilter.SOUTH,
            tradition = "Gaana",
            durationSec = 182,
            bpm = 114,
            raga = RagaScale.KHAMAJ,
            tala = TalaPattern.KEHERWA,
            mood = "Soulful • Street Pulse",
            story = "Born in the vibrant neighborhoods of Chennai, Gaana transforms everyday joys, love, resilience, and witty social commentary into unforgettable call-and-response verses over warm harmonium and crisp dholak.",
            keyInstruments = listOf("Dholak", "Harmonium", "Talam"),
            melodyPattern = listOf(0, 2, 3, 4, 5, 4, 2, 3, 4, 2, 1, 0),
            accentColor = RoyalPurple,
            artworkRes = R.drawable.photo_garba_perf,
            voiceType = "gaana"
        ),
        FolkTrack(
            id = "tr_tn_temmangu",
            title = "Cauvery Harvest Temmangu",
            artist = "Trichy Gramiya Isai",
            state = "Tamil Nadu",
            region = RegionFilter.SOUTH,
            tradition = "Traditional Folk",
            durationSec = 176,
            bpm = 108,
            raga = RagaScale.DESH,
            tala = TalaPattern.KEHERWA,
            mood = "Earthy • Joyful",
            story = "Sung across fertile Cauvery paddy fields during sunrise planting and Pongal harvest, Temmangu and Kummi songs radiate warmth, humor, and timeless gratitude to rain and earth.",
            keyInstruments = listOf("Nadaswaram", "Thavil", "Udukkai", "Ilathalam"),
            melodyPattern = listOf(0, 1, 2, 3, 4, 5, 4, 2, 3, 2, 1, 0),
            accentColor = ForestSage,
            artworkRes = R.drawable.photo_south_nadaswaram_perf,
            voiceType = "nadaswaram"
        ),
        FolkTrack(
            id = "tr_garba_circle",
            title = "Chandra Garba Raas",
            artist = "Saurashtra Mandali",
            state = "Gujarat",
            region = RegionFilter.WEST,
            tradition = "Garba & Dandiya Raas",
            durationSec = 195,
            bpm = 122,
            raga = RagaScale.KHAMAJ,
            tala = TalaPattern.GARBA,
            mood = "Festive • Joyful",
            story = "Danced in concentric circles around a glowing earthen lamp (garbo), Gujarat's autumn rhythm builds from graceful claps into joyful spinning energy.",
            keyInstruments = listOf("Dhol", "Shehnai", "Manjira"),
            melodyPattern = listOf(0, 2, 4, 3, 4, 5, 4, 2, 3, 1, 2, 0),
            accentColor = TerracottaRose,
            artworkRes = R.drawable.art_festival_dance,
            voiceType = "wind"
        ),
        FolkTrack(
            id = "tr_bihu_spring",
            title = "Brahmaputra Rongali",
            artist = "Jorhat Bihu Troupe",
            state = "Assam",
            region = RegionFilter.NORTHEAST,
            tradition = "Rongali Bihu",
            durationSec = 160,
            bpm = 132,
            raga = RagaScale.PAHADI,
            tala = TalaPattern.BIHU,
            mood = "Lively • Spring",
            story = "Welcoming the Assamese New Year and spring rain, buffalo-horn pepa pipes answer brisk dhol rolls and bamboo gogona twangs across emerald tea valleys.",
            keyInstruments = listOf("Pepa", "Bihu Dhol", "Gogona"),
            melodyPattern = listOf(0, 2, 3, 4, 5, 4, 3, 4, 2, 0, 2, 3),
            accentColor = ForestSage,
            artworkRes = R.drawable.art_festival_dance,
            voiceType = "wind"
        ),
        FolkTrack(
            id = "tr_punjab_harvest",
            title = "Golden Wheat Bhangra",
            artist = "Doaba Dhol Ensemble",
            state = "Punjab",
            region = RegionFilter.NORTH,
            tradition = "Bhangra",
            durationSec = 178,
            bpm = 132,
            raga = RagaScale.KAFI,
            tala = TalaPattern.KEHERWA,
            mood = "Energetic • Harvest",
            story = "Celebrating golden wheat harvests on Baisakhi across Punjab's fertile Doaba plains, thunderous Dhol 'Chaal' beats collide with snappy high-register Tumbi riffs and sparkling Chimta rings.",
            keyInstruments = listOf("Dhol", "Tumbi", "Algoza", "Chimta"),
            melodyPattern = listOf(0, 2, 3, 5, 4, 3, 2, 3, 4, 2, 0),
            accentColor = AntiqueGold,
            artworkRes = R.drawable.photo_punjab_bhangra,
            voiceType = "bhangra"
        ),
        FolkTrack(
            id = "tr_punjab_boliyan",
            title = "Teeyan Courtyard Boliyan",
            artist = "Malwa Giddha Mandali",
            state = "Punjab",
            region = RegionFilter.NORTH,
            tradition = "Boliyan & Giddha",
            durationSec = 166,
            bpm = 118,
            raga = RagaScale.PAHADI,
            tala = TalaPattern.KEHERWA,
            mood = "Witty • Joyful",
            story = "Sung in lively rhyming couplets during Teeyan monsoon fairs and weddings, Boliyan transforms everyday humor, sisterhood, and grace into rhythmic hand-clap circles led by swinging Dholki and paired Algoza flutes.",
            keyInstruments = listOf("Dholki", "Hand Claps", "Algoza", "Chimta"),
            melodyPattern = listOf(0, 2, 3, 4, 5, 4, 3, 2, 4, 3, 2, 0),
            accentColor = TerracottaRose,
            artworkRes = R.drawable.photo_punjab_boliyan,
            voiceType = "boliyan"
        ),
        FolkTrack(
            id = "tr_punjab_jugni",
            title = "Jugni Night (Algoza Folk)",
            artist = "Amritsar Folk Caravan",
            state = "Punjab",
            region = RegionFilter.NORTH,
            tradition = "Punjabi Folk Songs",
            durationSec = 194,
            bpm = 104,
            raga = RagaScale.KAFI,
            tala = TalaPattern.DADRA,
            mood = "Soulful • Poetic",
            story = "Centuries-old narrative songs like Jugni and Mirza celebrate life's wandering spirit as a glowing firefly, woven over twin bamboo Algoza flutes (one drone, one agile melody) and warm earthen Dholki.",
            keyInstruments = listOf("Algoza", "Tumbi", "Dholki", "Sarangi"),
            melodyPattern = listOf(0, 1, 2, 3, 5, 4, 3, 2, 1, 2, 0),
            accentColor = SaffronOchre,
            artworkRes = R.drawable.photo_punjab_tumbi_algoza,
            voiceType = "punjab_folk"
        ),
        FolkTrack(
            id = "tr_pandavani_tale",
            title = "Narmada Ballad",
            artist = "Bastar Storytellers",
            state = "Chhattisgarh",
            region = RegionFilter.CENTRAL,
            tradition = "Pandavani",
            durationSec = 212,
            bpm = 90,
            raga = RagaScale.SHIVARANJANI,
            tala = TalaPattern.RUPAK,
            mood = "Epic • Dramatic",
            story = "With a single adorned tambura held as both instrument and dramatic prop, Pandavani narrators weave epic ballads from the Mahabharata with hypnotic fervor.",
            keyInstruments = listOf("Tambura", "Kartal", "Harmonium"),
            melodyPattern = listOf(0, 2, 3, 4, 3, 2, 1, 2, 4, 3, 0),
            accentColor = RoyalPurple,
            artworkRes = R.drawable.art_rajasthan,
            voiceType = "bowed"
        ),
        FolkTrack(
            id = "tr_kerala_edakka",
            title = "Backwater Sopana Echo",
            artist = "Thrissur Percussionists",
            state = "Kerala",
            region = RegionFilter.SOUTH,
            tradition = "Sopana Sangeetham",
            durationSec = 188,
            bpm = 78,
            raga = RagaScale.YAMAN,
            tala = TalaPattern.DADRA,
            mood = "Meditative • Serene",
            story = "Sung quietly along temple steps beside monsoon backwaters, the hourglass edakka bends pitch like a human voice, glowing with devotion and stillness.",
            keyInstruments = listOf("Edakka", "Ilathalam", "Kombu"),
            melodyPattern = listOf(0, 2, 4, 5, 6, 4, 3, 2, 3, 1, 0),
            accentColor = PeacockTeal,
            artworkRes = R.drawable.art_south_temple,
            voiceType = "plucked"
        ),
        FolkTrack(
            id = "tr_kashmir_rouf",
            title = "Saffron Valley Rouf",
            artist = "Srinagar Folk Choir",
            state = "Jammu & Kashmir",
            region = RegionFilter.NORTH,
            tradition = "Rouf & Chakri",
            durationSec = 190,
            bpm = 92,
            raga = RagaScale.PAHADI,
            tala = TalaPattern.KEHERWA,
            mood = "Poetic • Misty",
            story = "Across blossoming saffron fields, linked rows of women perform lyrical Rouf refrains layered with delicate rabab plucks and warm earthen tumbaknari drums.",
            keyInstruments = listOf("Rabab", "Tumbaknari", "Sarangi"),
            melodyPattern = listOf(0, 2, 3, 5, 4, 3, 2, 1, 2, 3, 2, 0),
            accentColor = PlumAccent,
            artworkRes = R.drawable.art_bengal_baul,
            voiceType = "bowed"
        ),
        FolkTrack(
            id = "tr_maharashtra_lavani",
            title = "Dholki Ghungroo Pulse",
            artist = "Kolhapur Sangeet Sabha",
            state = "Maharashtra",
            region = RegionFilter.WEST,
            tradition = "Lavani & Powada",
            durationSec = 165,
            bpm = 116,
            raga = RagaScale.KHAMAJ,
            tala = TalaPattern.DADRA,
            mood = "Bold • Expressive",
            story = "Rooted in quick-witted poetry and electrifying dholki patterns, Lavani celebrates rhythmic precision, expressive storytelling, and gleaming brass ghungroos.",
            keyInstruments = listOf("Dholki", "Ghungroo", "Harmonium"),
            melodyPattern = listOf(0, 3, 4, 5, 4, 2, 3, 4, 2, 1, 0),
            accentColor = TerracottaRose,
            artworkRes = R.drawable.hero_folk_banner,
            voiceType = "plucked"
        )
    )

    val traditions: List<FolkTradition> = listOf(
        FolkTradition(
            id = "trad_manganiyar",
            name = "Manganiyar & Langa",
            state = "Rajasthan",
            region = RegionFilter.WEST,
            era = "16th Century Onwards",
            tagline = "Royal ballads of the Thar desert courts",
            description = "Hereditary musicians of western Rajasthan renowned for crystalline high-register vocals, intricate rhythmic math, and desert poetry celebrating monsoon rains, hospitality, and devotion.",
            history = "For centuries, Manganiyar and Langa communities served as oral historians and musicians for Rajput patrons, preserving lineage songs (badhawa), seasonal ragas, and Sufi verses by memory alone.",
            season = "Winter & Desert Festivals",
            instruments = listOf("Kamayacha", "Sarangi", "Dholak", "Khartal"),
            danceForm = "Kalbelia & Ghoomar",
            culturalRole = "Ceremonial welcomes, weddings, dusk desert gatherings",
            accentColor = SaffronOchre,
            artworkRes = R.drawable.art_rajasthan
        ),
        FolkTradition(
            id = "trad_baul",
            name = "Baul Mystic Tradition",
            state = "West Bengal",
            region = RegionFilter.EAST,
            era = "UNESCO Intangible Heritage",
            tagline = "Wandering poets singing the song of the heart",
            description = "Blending Vaishnava mysticism and Sufi philosophy, Baul minstrels compose ecstatic songs about the 'Moner Manush'—the inner divine residing within every human being.",
            history = "Flourishing across rural Bengal and popularized globally through Rabindranath Tagore's admiration, Baul philosophy transcends caste and scripture in favor of lived love and humility.",
            season = "Winter (Poush Mela) & Spring",
            instruments = listOf("Ektara", "Dotara", "Duggi", "Ankle Bells"),
            danceForm = "Ecstatic spinning steps",
            culturalRole = "Rural fairs, philosophical storytelling, twilight shrines",
            accentColor = IndigoLotuses,
            artworkRes = R.drawable.art_bengal_baul
        ),
        FolkTradition(
            id = "trad_villupaatu",
            name = "Villu Paatu & Nadaswaram",
            state = "Tamil Nadu",
            region = RegionFilter.SOUTH,
            era = "Ancient Sangam Roots",
            tagline = "Bow-song epics and sacred temple fanfare",
            description = "Villu Paatu transforms a giant brass-belled musical bow into a storytelling stage, while nadaswaram and thavil ensembles crown southern temples with radiant double-reed melodies.",
            history = "Mentioned in classical Tamil literature, bow songs were performed by traveling bards and community elders to recount heroic legends, village lore, and moral allegories overnight.",
            season = "Margazhi & Pongal",
            instruments = listOf("Villu (Bow)", "Udukkai", "Nadaswaram", "Thavil"),
            danceForm = "Karakattam & Oyilattam",
            culturalRole = "Temple processions, harvest nights, community epics",
            accentColor = CrimsonKumkum,
            artworkRes = R.drawable.art_south_temple
        ),
        FolkTradition(
            id = "trad_garba",
            name = "Garba & Dandiya Raas",
            state = "Gujarat",
            region = RegionFilter.WEST,
            era = "UNESCO Intangible Heritage",
            tagline = "Circles of devotion under autumn moonlight",
            description = "Communities gather in radiant circles around an illuminated earthen pot symbolizing feminine cosmic energy and life's eternal cycle, building tempo through claps and carved wooden sticks.",
            history = "Originally performed in village courtyards during Navratri, Garba weaves devotional poetry (garbis) into inclusive, multigenerational movement where everyone joins the rhythm.",
            season = "Autumn (Navratri)",
            instruments = listOf("Dhol", "Shehnai", "Manjira", "Harmonium"),
            danceForm = "Garba & Dandiya Raas",
            culturalRole = "Nine-night Navratri celebration, community solidarity",
            accentColor = TerracottaRose,
            artworkRes = R.drawable.art_festival_dance
        ),
        FolkTradition(
            id = "trad_bihu",
            name = "Rongali Bihu",
            state = "Assam",
            region = RegionFilter.NORTHEAST,
            era = "Ancient Agrarian Heritage",
            tagline = "Springtime songs of bamboo groves and renewal",
            description = "Bihu bursts to life every April with crisp hand-spun silk attire, brisk wrist flourishes, and witty call-and-response couplets celebrating nature's bloom and youthful affection.",
            history = "Rooted in Assam's agrarian calendar, Bihu marks the three turning points of rice cultivation—Rongali (sowing/spring), Kongali (autumn), and Bhogali (harvest feast).",
            season = "Spring (Mid-April)",
            instruments = listOf("Bihu Dhol", "Pepa", "Gogona", "Taal"),
            danceForm = "Bihu Dance",
            culturalRole = "Assamese New Year, river-bank courtship songs, feasts",
            accentColor = ForestSage,
            artworkRes = R.drawable.art_festival_dance
        ),
        FolkTradition(
            id = "trad_bhangra",
            name = "Bhangra & Jugni",
            state = "Punjab",
            region = RegionFilter.NORTH,
            era = "Agrarian Folk Tradition",
            tagline = "Earth-shaking dhol joy of the five rivers",
            description = "Originally welcoming golden wheat harvests, Bhangra combines athletic shoulder bounces with booming dhol syncopation, while Jugni reflects on life's spirit as a wandering firefly.",
            history = "Evolving across Punjab's fertile Doaba and Majha plains, folk boliyaan (rhyming couplets) turn everyday humor, courage, and gratitude into thunderous celebration.",
            season = "Spring (Baisakhi) & Winter (Lohri)",
            instruments = listOf("Dhol", "Algoza", "Tumbi", "Chimta"),
            danceForm = "Bhangra & Giddha",
            culturalRole = "Harvest jubilee, weddings, bonfires under winter skies",
            accentColor = AntiqueGold,
            artworkRes = R.drawable.hero_folk_banner
        ),
        FolkTradition(
            id = "trad_pandavani",
            name = "Pandavani Storytelling",
            state = "Chhattisgarh",
            region = RegionFilter.CENTRAL,
            era = "Centuries-old Oral Epic",
            tagline = "High-energy Mahabharata sung with a lone tambura",
            description = "A singular lead storyteller sings, acts, and dances chapters of the Mahabharata while a seated chorus responds with gasps, questions, and echoing refrains.",
            history = "Preserved in Chhattisgarhi dialect through Vedamati (seated) and Kapalik (standing) styles, Pandavani turned classical epics into vibrant living theater for rural audiences.",
            season = "Post-harvest Evenings",
            instruments = listOf("Tambura", "Kartal", "Tabla", "Dholak"),
            danceForm = "Expressive dramatic gesture",
            culturalRole = "Village gatherings, moral storytelling, cultural pride",
            accentColor = RoyalPurple,
            artworkRes = R.drawable.art_rajasthan
        ),
        FolkTradition(
            id = "trad_sopana",
            name = "Sopana Sangeetham",
            state = "Kerala",
            region = RegionFilter.SOUTH,
            era = "9th Century Origins",
            tagline = "Intimate temple-step melodies bent by the edakka",
            description = "Performed beside sacred sanctum steps (sopanam), this contemplative art balances slow rhythmic swells with delicate vocal phrasing and pitched hourglass percussion.",
            history = "Closely tied to Jayadeva's Gita Govinda and Kerala's temple architecture, Sopana bridges classical ragas with deeply personal folk devotional warmth.",
            season = "Monsoon & Temple Utsavams",
            instruments = listOf("Edakka", "Ilathalam", "Chenda", "Shankha"),
            danceForm = "Accompanies Kathakali & ritual arts",
            culturalRole = "Sanctum prayers, dawn offerings, meditative reflection",
            accentColor = PeacockTeal,
            artworkRes = R.drawable.art_south_temple
        )
    )

    val instruments: List<FolkInstrument> = listOf(
        FolkInstrument(
            id = "inst_ektara",
            name = "Ektara",
            originState = "West Bengal & Pan-India",
            region = RegionFilter.EAST,
            family = InstrumentFamily.STRING,
            material = "Dried gourd, split bamboo, single steel string",
            description = "A soulful one-string drone lute plucked with one finger while squeezing its bamboo arms to subtly bend pitch—creating the iconic heartbeat of mystic Baul wanderers.",
            playingStyle = "Held upright with one hand; rhythmic plucking paired with gentle arm pressure for microtonal vibrato.",
            culturalRole = "Companion to Baul, Fakir, and Bhakti singing",
            demoScale = RagaScale.DESH,
            demoBpm = 88,
            voiceType = "plucked",
            accentColor = IndigoLotuses
        ),
        FolkInstrument(
            id = "inst_kamayacha",
            name = "Kamayacha",
            originState = "Rajasthan",
            region = RegionFilter.WEST,
            family = InstrumentFamily.STRING,
            material = "Mango wood body, goat skin resonator, horsehair bow",
            description = "With a dramatic circular belly and 17 strings, the Kamayacha yields a deep, smoky resonance unlike any other bowed instrument, unique to the Manganiyar musicians.",
            playingStyle = "Played seated with a long curved bow drawing wide arcs across main gut strings while sympathetic wires shimmer.",
            culturalRole = "Heart of Rajasthani desert ballads and welcoming songs",
            demoScale = RagaScale.MAND,
            demoBpm = 92,
            voiceType = "bowed",
            accentColor = SaffronOchre
        ),
        FolkInstrument(
            id = "inst_dholak",
            name = "Dholak",
            originState = "North & Central India",
            region = RegionFilter.NORTH,
            family = InstrumentFamily.PERCUSSION,
            material = "Sheesham or mango wood shell, laced goat/buffalo skins",
            description = "A double-headed hand drum whose right treble face sparkles while the left bass head—weighted inside with clay-oil paste—blooms with warm resonant glides.",
            playingStyle = "Slung or rested across the lap, struck with fingertips, palm heels, and sometimes a brass ring for crisp snaps.",
            culturalRole = "Weddings, bhajans, qawwali, Lavani, and family celebrations",
            demoScale = RagaScale.KAFI,
            demoBpm = 112,
            voiceType = "percussion",
            accentColor = AntiqueGold
        ),
        FolkInstrument(
            id = "inst_nadaswaram",
            name = "Nadaswaram",
            originState = "Tamil Nadu & South India",
            region = RegionFilter.SOUTH,
            family = InstrumentFamily.WIND,
            material = "Aged aachaa wood, flared brass bell, double reed",
            description = "Among the world's most commanding acoustic wind instruments, its golden-bright voice carries effortlessly across temple courtyards and joyous dawn processions.",
            playingStyle = "Played using circular breathing to sustain uninterrupted cascading phrases and expressive South Indian gamakas.",
            culturalRole = "Auspicious emblem of weddings and South Indian temple festivals",
            demoScale = RagaScale.BHAIRAV,
            demoBpm = 98,
            voiceType = "wind",
            accentColor = CrimsonKumkum
        ),
        FolkInstrument(
            id = "inst_edakka",
            name = "Edakka",
            originState = "Kerala",
            region = RegionFilter.SOUTH,
            family = InstrumentFamily.PERCUSSION,
            material = "Jackfruit wood hourglass, calfskin, colorful cotton cords",
            description = "Known as the 'speaking drum', the Edakka sits under the left arm where gentle pressure changes string tension, spanning nearly a full musical octave.",
            playingStyle = "Struck lightly with a slender bent stick in the right hand while the left hand modulates pitch fluidly.",
            culturalRole = "Sopana Sangeetham, temple prayers, and Kathakali interludes",
            demoScale = RagaScale.YAMAN,
            demoBpm = 80,
            voiceType = "percussion",
            accentColor = PeacockTeal
        ),
        FolkInstrument(
            id = "inst_algoza",
            name = "Algoza",
            originState = "Punjab & Rajasthan",
            region = RegionFilter.NORTH,
            family = InstrumentFamily.WIND,
            material = "Paired bamboo flutes bound with wax & thread",
            description = "Two beak flutes blown simultaneously: one provides an unwavering golden drone while the second dances through agile folk flourishes.",
            playingStyle = "Continuous breath feeds both tubes at once, sculpting rapid grace notes over rustic melodies.",
            culturalRole = "Bhangra, Mirasi ballads, and pastoral sunset gatherings",
            demoScale = RagaScale.KAFI,
            demoBpm = 118,
            voiceType = "wind",
            accentColor = ForestSage
        ),
        FolkInstrument(
            id = "inst_pepa",
            name = "Pepa",
            originState = "Assam",
            region = RegionFilter.NORTHEAST,
            family = InstrumentFamily.WIND,
            material = "Carved buffalo horn & bamboo reed pipe",
            description = "Curved into a graceful crescent adorned with geometric markings, the Pepa's soaring pastoral tone announces the arrival of spring across Assam.",
            playingStyle = "Fingered across small bamboo apertures while the horn bell projects warm, brassy harmonics.",
            culturalRole = "Signature voice of Rongali Bihu dances and New Year greetings",
            demoScale = RagaScale.PAHADI,
            demoBpm = 126,
            voiceType = "wind",
            accentColor = TerracottaRose
        ),
        FolkInstrument(
            id = "inst_dotara",
            name = "Dotara",
            originState = "West Bengal & Assam",
            region = RegionFilter.EAST,
            family = InstrumentFamily.STRING,
            material = "Carved jackfruit wood, iguana/parchment head, 4 strings",
            description = "Despite its name meaning 'two strings', most modern Dotaras carry four tuned steel strings producing bright, percussive melodic patterns.",
            playingStyle = "Plucked briskly with a horn or wooden plectrum in rolling triplet patterns accompanying folk singing.",
            culturalRole = "Baul, Bhatiali boatman songs, and Goalpariya folk ballads",
            demoScale = RagaScale.DESH,
            demoBpm = 102,
            voiceType = "plucked",
            accentColor = RoyalPurple
        ),
        FolkInstrument(
            id = "inst_sarangi",
            name = "Sarangi",
            originState = "Rajasthan & North India",
            region = RegionFilter.NORTH,
            family = InstrumentFamily.MELODIC,
            material = "Hollowed tun wood, parchment face, 35+ sympathetic strings",
            description = "Celebrated as 'the instrument of a hundred colors', the Sarangi echoes the tenderness, sighs, and microtonal inflections of the human singing voice.",
            playingStyle = "Bow draws across thick gut strings while fingernails slide against the side—never pressing directly onto a fretboard.",
            culturalRole = "Accompanying folk legends, vocal recitals, and royal evenings",
            demoScale = RagaScale.SHIVARANJANI,
            demoBpm = 76,
            voiceType = "bowed",
            accentColor = PlumAccent
        )
    )

    val festivals: List<FolkFestival> = listOf(
        FolkFestival(
            id = "fest_navratri",
            name = "Navratri Garba",
            month = "October",
            season = SeasonFilter.AUTUMN,
            region = RegionFilter.WEST,
            state = "Gujarat",
            summary = "Nine luminous nights honoring divine feminine energy with concentric folk dances, embroidered mirror-work attire, and communal drumming.",
            musicAndDance = "Garba, Dandiya Raas, Aarti hymns accompanied by Dhol & Shehnai",
            ritualHighlight = "Lighting the perforated earthen Garbo lamp at the heart of the circle",
            accentColor = TerracottaRose,
            artworkRes = R.drawable.art_festival_dance
        ),
        FolkFestival(
            id = "fest_bihu",
            name = "Rongali Bihu",
            month = "April",
            season = SeasonFilter.SPRING,
            region = RegionFilter.NORTHEAST,
            state = "Assam",
            summary = "Assam's exuberant New Year celebrates blooming orchids, spring rains, and agricultural renewal with week-long songs and feasts.",
            musicAndDance = "Bihu Dance, Husori courtyard songs with Pepa, Dhol & Gogona",
            ritualHighlight = "Exchanging hand-woven white-and-red Gamosa scarves for respect",
            accentColor = ForestSage,
            artworkRes = R.drawable.art_festival_dance
        ),
        FolkFestival(
            id = "fest_pongal",
            name = "Pongal",
            month = "January",
            season = SeasonFilter.WINTER,
            region = RegionFilter.SOUTH,
            state = "Tamil Nadu",
            summary = "A four-day gratitude festival honoring the Sun God, fertile earth, and cattle following the bountiful southern rice harvest.",
            musicAndDance = "Nadaswaram dawn concerts, Oyilattam, Kummi clapping circles",
            ritualHighlight = "Boiling sweet rice and jaggery until the earthen pot joyfully overflows",
            accentColor = CrimsonKumkum,
            artworkRes = R.drawable.art_south_temple
        ),
        FolkFestival(
            id = "fest_pushkar",
            name = "Pushkar Desert Fair",
            month = "November",
            season = SeasonFilter.AUTUMN,
            region = RegionFilter.WEST,
            state = "Rajasthan",
            summary = "Beneath golden dunes and star-filled skies, Rajasthan gathers musicians, puppeteers, artisans, and travelers along sacred lake ghats.",
            musicAndDance = "Manganiyar desert recitals, Kalbelia swirl dances, Kathputli puppetry",
            ritualHighlight = "Floating glowing oil diyas across Pushkar Lake during Kartik Purnima",
            accentColor = SaffronOchre,
            artworkRes = R.drawable.art_rajasthan
        ),
        FolkFestival(
            id = "fest_poush",
            name = "Poush Mela",
            month = "December",
            season = SeasonFilter.WINTER,
            region = RegionFilter.EAST,
            state = "West Bengal",
            summary = "An artistic winter fair founded in Santiniketan uniting mystic Baul singers, rural weavers, clay sculptors, and open-air choirs.",
            musicAndDance = "Baul Akhra circles, Santhali tribal dances, Tagore folk fusions",
            ritualHighlight = "Candle-lit dawn prayers beneath sprawling Chhatim trees",
            accentColor = IndigoLotuses,
            artworkRes = R.drawable.art_bengal_baul
        ),
        FolkFestival(
            id = "fest_lohri",
            name = "Lohri Bonfire",
            month = "January",
            season = SeasonFilter.WINTER,
            region = RegionFilter.NORTH,
            state = "Punjab",
            summary = "Marking the passing of peak winter and longer sunny days, neighborhoods gather around crackling bonfires with folk warmth and laughter.",
            musicAndDance = "Bhangra, Giddha circles, traditional Dulla Bhatti folk verses",
            ritualHighlight = "Offering sesame, popcorn, and jaggery into the sacred hearth flame",
            accentColor = AntiqueGold,
            artworkRes = R.drawable.hero_folk_banner
        ),
        FolkFestival(
            id = "fest_hornbill",
            name = "Hornbill Festival",
            month = "December",
            season = SeasonFilter.WINTER,
            region = RegionFilter.NORTHEAST,
            state = "Nagaland",
            summary = "Known as the 'Festival of Festivals', uniting Naga communities to share heroic chants, log-drum rhythms, weaving crafts, and heritage cuisine.",
            musicAndDance = "Warrior folk chants, log drum ensembles, traditional circle dances",
            ritualHighlight = "Traditional morung courtyards lit by glowing bamboo torches",
            accentColor = RoyalPurple,
            artworkRes = R.drawable.hero_folk_banner
        ),
        FolkFestival(
            id = "fest_onam",
            name = "Onam",
            month = "August – September",
            season = SeasonFilter.MONSOON,
            region = RegionFilter.SOUTH,
            state = "Kerala",
            summary = "Kerala's lush post-monsoon harvest festival adorns every doorway with intricate floral pookalam carpets and festive riverboat songs.",
            musicAndDance = "Thiruvathira Kali, Vallam Kali boat songs, Pulikali rhythm troupes",
            ritualHighlight = "Sharing the grand twenty-six dish Sadya feast on fresh banana leaves",
            accentColor = PeacockTeal,
            artworkRes = R.drawable.art_south_temple
        )
    )

    val quotes: List<CulturalQuote> = listOf(
        CulturalQuote(
            text = "Where words stop, the ektara remembers the heartbeat of the river and the stillness between stars.",
            attribution = "Baul Folk Proverb",
            region = "West Bengal"
        ),
        CulturalQuote(
            text = "Every grain of desert sand carries a melody taught by the wind to the strings of the kamayacha.",
            attribution = "Manganiyar Oral Tradition",
            region = "Rajasthan"
        ),
        CulturalQuote(
            text = "A village without a drum forgets its seasons; a festival with music turns strangers into kin.",
            attribution = "Southern Folk Saying",
            region = "Tamil Nadu"
        ),
        CulturalQuote(
            text = "In the circle of Garba, no one leads and no one trails—every clap honors the rhythm we share.",
            attribution = "Gujarat Cultural Saying",
            region = "Gujarat"
        )
    )

    val quizQuestions: List<QuizQuestion> = listOf(
        QuizQuestion(
            id = "q1",
            question = "Which single-string lute is iconic to the wandering Baul mystic singers of Bengal?",
            options = listOf("Kamayacha", "Ektara", "Pepa", "Algoza"),
            correctIndex = 1,
            explanation = "The Ektara ('one string') keeps hypnotic drone time while Baul singers perform songs about the inner divine."
        ),
        QuizQuestion(
            id = "q2",
            question = "Which buffalo-horn wind instrument heralds Assam's spring Rongali Bihu festival?",
            options = listOf("Nadaswaram", "Tumbi", "Pepa", "Edakka"),
            correctIndex = 2,
            explanation = "Carved from buffalo horn and bamboo, the Pepa carries the bright pastoral call of spring across Assam."
        ),
        QuizQuestion(
            id = "q3",
            question = "Kerala's 'speaking drum', whose pitch bends nearly an octave under arm pressure, is the:",
            options = listOf("Edakka", "Dholak", "Thavil", "Khartal"),
            correctIndex = 0,
            explanation = "The hourglass-shaped Edakka lets musicians modulate tension with their left arm to echo human vocal curves."
        ),
        QuizQuestion(
            id = "q4",
            question = "Pandavani is a dramatic epic storytelling tradition from which Indian state?",
            options = listOf("Punjab", "Kerala", "Chhattisgarh", "Gujarat"),
            correctIndex = 2,
            explanation = "In Chhattisgarh's Pandavani, a storyteller narrates and enacts Mahabharata tales using a decorated tambura."
        ),
        QuizQuestion(
            id = "q5",
            question = "Which hereditary Rajasthani community plays the rare 17-string bowed Kamayacha?",
            options = listOf("Manganiyar", "Santhali", "Giddha", "Kummi"),
            correctIndex = 0,
            explanation = "The Manganiyar musicians of western Rajasthan are famed guardians of the rich, circular-bodied Kamayacha."
        )
    )

    val categories: List<FolkCategory> = listOf(
        FolkCategory(
            id = "cat_desert",
            title = "Desert Ballads",
            subtitle = "Maand & Sufi",
            iconKey = "desert",
            filterRegion = RegionFilter.WEST,
            accentColor = SaffronOchre
        ),
        FolkCategory(
            id = "cat_mystic",
            title = "Mystic & Soul",
            subtitle = "Baul & Bhakti",
            iconKey = "mystic",
            filterRegion = RegionFilter.EAST,
            accentColor = IndigoLotuses
        ),
        FolkCategory(
            id = "cat_devotional",
            title = "Sacred Temple",
            subtitle = "Sopana & Dawn",
            iconKey = "temple",
            filterRegion = RegionFilter.SOUTH,
            accentColor = CrimsonKumkum
        ),
        FolkCategory(
            id = "cat_dance",
            title = "Festival Dance",
            subtitle = "Garba & Lavani",
            iconKey = "dance",
            filterRegion = RegionFilter.WEST,
            accentColor = TerracottaRose
        ),
        FolkCategory(
            id = "cat_harvest",
            title = "Harvest Beats",
            subtitle = "Bhangra & Bihu",
            iconKey = "harvest",
            filterRegion = RegionFilter.NORTH,
            accentColor = ForestSage
        ),
        FolkCategory(
            id = "cat_epic",
            title = "Storytelling",
            subtitle = "Pandavani Epics",
            iconKey = "story",
            filterRegion = RegionFilter.CENTRAL,
            accentColor = RoyalPurple
        )
    )

    val popularStates: List<PopularState> = listOf(
        PopularState(
            id = "st_rajasthan",
            stateName = "Rajasthan",
            region = RegionFilter.WEST,
            signatureStyle = "Maand • Manganiyar",
            traditionsCount = "12 Styles",
            photoRes = R.drawable.photo_rajasthan_perf
        ),
        PopularState(
            id = "st_gujarat",
            stateName = "Gujarat",
            region = RegionFilter.WEST,
            signatureStyle = "Garba • Dandiya Raas",
            traditionsCount = "9 Styles",
            photoRes = R.drawable.photo_garba_perf
        ),
        PopularState(
            id = "st_bengal",
            stateName = "West Bengal",
            region = RegionFilter.EAST,
            signatureStyle = "Baul • Bhatiali",
            traditionsCount = "10 Styles",
            photoRes = R.drawable.photo_bengal_baul_perf
        ),
        PopularState(
            id = "st_tamilnadu",
            stateName = "Tamil Nadu",
            region = RegionFilter.SOUTH,
            signatureStyle = "Nadaswaram • Villu Paatu",
            traditionsCount = "11 Styles",
            photoRes = R.drawable.photo_south_nadaswaram_perf
        ),
        PopularState(
            id = "st_punjab",
            stateName = "Punjab",
            region = RegionFilter.NORTH,
            signatureStyle = "Bhangra • Jugni",
            traditionsCount = "8 Styles",
            photoRes = R.drawable.photo_punjab_dhol_perf
        ),
        PopularState(
            id = "st_assam",
            stateName = "Assam",
            region = RegionFilter.NORTHEAST,
            signatureStyle = "Rongali Bihu • Goalpariya",
            traditionsCount = "7 Styles",
            photoRes = R.drawable.photo_garba_perf
        )
    )

    val featuredArtists: List<FeaturedArtist> = listOf(
        FeaturedArtist(
            id = "art_manganiyar",
            name = "Ustad Anwar & Manganiyar Troupe",
            state = "Jaisalmer, Rajasthan",
            specialty = "Kamayacha & Desert Maand",
            bio = "Fourth-generation desert storytellers keeping royal twilight ballads alive beneath sandstone arches.",
            linkedTrackId = "tr_kesariya",
            photoRes = R.drawable.photo_rajasthan_perf
        ),
        FeaturedArtist(
            id = "art_baul",
            name = "Kartik Das Baul",
            state = "Santiniketan, West Bengal",
            specialty = "Ektara & Mystic Baul",
            bio = "Carries centuries-old river poetry and meditative single-string melodies across Bengal fairs.",
            linkedTrackId = "tr_baul_river",
            photoRes = R.drawable.photo_bengal_baul_perf
        ),
        FeaturedArtist(
            id = "art_thanjavur",
            name = "Thanjavur Vidwan Collective",
            state = "Thanjavur, Tamil Nadu",
            specialty = "Nadaswaram & Thavil",
            bio = "Masters of radiant dawn ragas resonating through historic southern temple courtyards.",
            linkedTrackId = "tr_temple_dawn",
            photoRes = R.drawable.photo_south_nadaswaram_perf
        ),
        FeaturedArtist(
            id = "art_doaba",
            name = "Harpreet & Doaba Dhol Ensemble",
            state = "Jalandhar, Punjab",
            specialty = "Dhol, Algoza & Bhangra",
            bio = "Brings harvest-night energy with thundering double-headed dhol swings and joyful boliyaan.",
            linkedTrackId = "tr_punjab_harvest",
            photoRes = R.drawable.photo_punjab_dhol_perf
        ),
        FeaturedArtist(
            id = "art_saurashtra",
            name = "Saurashtra Raas Mandali",
            state = "Vadodara, Gujarat",
            specialty = "Garba & Dandiya Raas",
            bio = "Celebrated community ensemble leading concentric Navratri circles lit by earthen lamps.",
            linkedTrackId = "tr_garba_circle",
            photoRes = R.drawable.photo_garba_perf
        )
    )

    val tamilNaduGenres: List<TamilNaduGenreInfo> = listOf(
        TamilNaduGenreInfo(
            id = "tn_parai",
            style = TamilNaduStyleFilter.PARAI,
            title = "Parai Isai (Thappattam)",
            tamilSubtitle = "பறை இசை • Ancient Frame Drum",
            era = "Sangam Era • 2,000+ Years",
            description = "Parai Isai is the pulsing heartbeat of Tamil folk music. Performed with a circular shallow wooden frame drum covered in taut skin and struck with two slender bamboo sticks, its interlocking polyrhythms ignite village festivals, cultural marches, and joyous dances.",
            history = "Referenced extensively in Sangam literature as 'Parai', the instrument originally served as the sacred voice of public proclamations, harvest celebrations, victory processions, and spiritual rituals. Today, Parai revival collectives across Madurai, Chennai, and Tiruvallur celebrate it worldwide as a symbol of Tamil pride, equality, and rhythmic mastery.",
            instruments = listOf("Parai Frame Drum", "Bamboo Kucchi Sticks", "Salangai Ankle Bells"),
            culturalHighlight = "Known for thrilling 'Adavu' rhythm cycles combining leaping group choreography with thunderous drum breaks.",
            demoVoiceType = "parai",
            photoRes = R.drawable.photo_punjab_dhol_perf,
            accentColor = TerracottaRose
        ),
        TamilNaduGenreInfo(
            id = "tn_villupattu",
            style = TamilNaduStyleFilter.VILLUPATTU,
            title = "Villupattu (Villisai)",
            tamilSubtitle = "வில்லுப்பாட்டு • Musical Bow Song",
            era = "15th Century • Southern Tamil Nadu",
            description = "Villupattu is a dramatic musical storytelling tradition anchored by a towering curved wooden bow draped with shimmering brass bells. The lead storyteller weaves humor, philosophy, and heroic epics through song while companion musicians respond on clay pots and hourglass drums.",
            history = "Flourishing across Kanyakumari, Tirunelveli, and Thoothukudi, Villupattu evolved as an accessible open-air theater inside village temple courtyards during Kodai festivals. Traditionally held overnight under oil lamps, it preserved regional legends, folk deities, and moral tales for generations without written scripts.",
            instruments = listOf("Villu Musical Bow", "Brass Bells", "Kudam (Clay Pot)", "Udukkai", "Kattai"),
            culturalHighlight = "Blend of soaring devotional melody, witty call-and-response dialogue, and shimmering brass bell cadence.",
            demoVoiceType = "villu",
            photoRes = R.drawable.photo_tn_villupattu,
            accentColor = AntiqueGold
        ),
        TamilNaduGenreInfo(
            id = "tn_gaana",
            style = TamilNaduStyleFilter.GAANA,
            title = "Chennai Gaana",
            tamilSubtitle = "கானா இசை • Urban Folk Voice",
            era = "18th Century Onwards • Chennai",
            description = "Soulful, raw, poetic, and irrepressibly lively, Gaana is the urban folk pulse of Madras (Chennai). Sung in unmistakable colloquial Tamil with spontaneous improvisation, it speaks candidly of love, hardship, friendship, and everyday neighborhood life.",
            history = "Originally sung during community gatherings, coastal fishing evenings, and philosophical ceremonies in North Chennai, Gaana fused rhythmic Tamil storytelling with catchy folk refrains, dholak patterns, and harmonium warmth. Today it stands as a celebrated cultural bridge uniting traditional grassroots poets with global Tamil cinema and indie stages.",
            instruments = listOf("Dholak", "Frame Drum", "Harmonium", "Brass Talam"),
            culturalHighlight = "Renowned for spontaneous rhyme duels, infectious chorus claps, and deeply heartfelt lyrical honesty.",
            demoVoiceType = "gaana",
            photoRes = R.drawable.photo_garba_perf,
            accentColor = RoyalPurple
        ),
        TamilNaduGenreInfo(
            id = "tn_traditional",
            style = TamilNaduStyleFilter.TRADITIONAL,
            title = "Traditional Folk & Temple Isai",
            tamilSubtitle = "கிராமிய இசை • Temmangu, Kummi & Nadaswaram",
            era = "Ancient Agrarian & Temple Roots",
            description = "From dawn Nadaswaram fanfares in Thanjavur temple corridors to joyful Cauvery harvest Temmangu, Kummi clapping circles, and Oyilattam village dances, Tamil Nadu's traditional folk repertoire mirrors every season of agrarian and spiritual life.",
            history = "Rooted in the five classical Tamil landscapes (Thinai) — Kurinji, Mullai, Marutham, Neithal, and Palai — folk melodies naturally matched work songs, lullabies (Thaalattu), monsoon prayers, and temple processions. Nadaswaram and Thavil ensembles became inseparable from auspicious gatherings across South India.",
            instruments = listOf("Nadaswaram", "Thavil", "Ilathalam", "Udukkai", "Pambai"),
            culturalHighlight = "Expressive double-reed gamaka glides paired with booming barrel-drum percussion in open temple courtyards.",
            demoVoiceType = "nadaswaram",
            photoRes = R.drawable.photo_south_nadaswaram_perf,
            accentColor = CrimsonKumkum
        )
    )

    val tamilNaduInstruments: List<TamilNaduInstrument> = listOf(
        TamilNaduInstrument(
            id = "tni_parai",
            name = "Parai",
            tamilName = "பறை",
            category = "Percussion • Frame Drum",
            originRegion = "Pan-Tamil Nadu (Madurai, Chennai, Kongu)",
            materials = "Circular neem/poovarasu wood rim, taut calfskin membrane, bamboo kucchi sticks",
            description = "The Parai is one of the oldest known percussion instruments of Tamil Nadu. Its shallow circular frame projects sharp, commanding resonant strikes layered with brisk counter-beats and soaring double-stick rolls.",
            history = "Celebrated in classical Sangam literature over 2,000 years ago, the Parai served as the voice of ancient communities — announcing news, marking celebrations, awakening warriors, and leading temple festivities. Today Parai collectives preserve it as a proud living emblem of Tamil identity.",
            playingTechnique = "Hung across the shoulder or gripped in the left hand with a strap; struck with a thicker wooden stick (adi kucchi) and a slender bamboo splinter stick (sindhu kucchi) for crisp alternating patterns.",
            culturalRole = "Parai Attam dances, village festivals, cultural processions, and spiritual gatherings",
            demoScale = RagaScale.SHIVARANJANI,
            demoBpm = 132,
            demoVoiceType = "parai",
            photoRes = R.drawable.photo_inst_parai,
            accentColor = TerracottaRose
        ),
        TamilNaduInstrument(
            id = "tni_thavil",
            name = "Thavil",
            tamilName = "தவில்",
            category = "Percussion • Barrel Drum",
            originRegion = "Thanjavur, Madurai & Temple Towns",
            materials = "Carved jackfruit wood shell, cow & buffalo skin heads, laced leather/hemp hoops",
            description = "A powerful double-headed barrel drum renowned for explosive tonal contrast: its right head delivers razor-sharp rhythmic snaps while its larger left head booms with deep, resonant temple authority.",
            history = "Developed alongside the Nadaswaram inside Tamil Nadu's grand Chola-era temples, the Thavil reached extraordinary rhythmic complexity through hereditary Vidwan lineages in Thanjavur, Tiruvarur, and Nagapattinam.",
            playingTechnique = "Slung diagonally across the shoulder; the left bass head is struck with a curved wooden stick while the right treble head is played with bare fingers capped in hardened rice-flour/cloth thimbles (koodu).",
            culturalRole = "Indispensable companion to Nadaswaram in temple processions, weddings, and auspicious concerts",
            demoScale = RagaScale.BHAIRAV,
            demoBpm = 112,
            demoVoiceType = "nadaswaram",
            photoRes = R.drawable.photo_inst_thavil,
            accentColor = AntiqueGold
        ),
        TamilNaduInstrument(
            id = "tni_nadaswaram",
            name = "Nadaswaram",
            tamilName = "நாதஸ்வரம்",
            category = "Wind • Double Reed",
            originRegion = "Thanjavur, Tiruvarur & South India",
            materials = "Aged aachaa wood tubular body, detachable flared brass bell, woven double reed (seevali)",
            description = "Often hailed as the world's most resonant classical-folk wind instrument, the Nadaswaram pours golden, soaring melodies capable of carrying gracefully across crowded temple courtyards and open village skies.",
            history = "Mentioned in medieval Tamil texts and perfected in Thanjavur courts, the Nadaswaram bridges classical Carnatic ragas with vibrant folk processions. Traditionally draped with fragrant white jasmine garlands during festivals.",
            playingTechnique = "Played using circular breathing to sustain sweeping, uninterrupted phrases filled with delicate South Indian gamaka oscillations and brisk finger-hole articulation.",
            culturalRole = "Auspicious dawn temple concerts (Thiruppavai/Mallari), weddings, and harvest processions",
            demoScale = RagaScale.BHAIRAV,
            demoBpm = 98,
            demoVoiceType = "nadaswaram",
            photoRes = R.drawable.photo_inst_nadaswaram,
            accentColor = CrimsonKumkum
        ),
        TamilNaduInstrument(
            id = "tni_urumi",
            name = "Urumi",
            tamilName = "உருமி மேளம்",
            category = "Percussion • Hourglass Drum",
            originRegion = "Southern & Central Tamil Nadu",
            materials = "Hollowed wooden waisted body, double animal-skin heads, corded tension ropes, curved stick",
            description = "An expressive hourglass-shaped drum famed for its unmistakable sliding, vocal-like tonal bends. Its twin laced heads produce hypnotic pulsing waves central to energetic Urumi Melam ensembles.",
            history = "Deeply rooted in rural Tamil temple traditions and Devarattam heritage, Urumi Melam evolved as a dynamic folk percussion ensemble uniting drummers, wind pipes, and spirited dancers during Amman and village deity festivals.",
            playingTechnique = "Slung across the chest with a shoulder strap; the player strikes one face using a bent stick while drawing subtle pressure and friction strokes across the opposite tensioned head to bend pitch fluidly.",
            culturalRole = "Urumi Melam, Devarattam folk dance, and celebratory temple festival nights",
            demoScale = RagaScale.YAMAN,
            demoBpm = 118,
            demoVoiceType = "villu",
            photoRes = R.drawable.photo_inst_urumi,
            accentColor = PeacockTeal
        ),
        TamilNaduInstrument(
            id = "tni_thappu",
            name = "Thappu",
            tamilName = "தப்பு",
            category = "Percussion • Folk Frame Drum",
            originRegion = "Rural & Urban Tamil Nadu",
            materials = "Seasoned wooden hoop rim, tightly stretched skin head, slender bamboo beating stick",
            description = "Closely tied to the Parai family, the Thappu is the exuberant circular drum that gives 'Thappattam' its name. Lightweight and intensely rhythmic, its bright open tone gets entire village streets clapping and dancing instantly.",
            history = "Used for centuries across agricultural fairs, street theater (Therukoothu), and joyful community milestones, the Thappu passed orally from elders to youth, turning complex syncopated pulses into shared celebration.",
            playingTechnique = "Held upright with one hand tucked against the inner rim while the other hand snaps agile rhythmic patterns, rolls, and accented rim taps using thin bamboo sticks.",
            culturalRole = "Thappattam folk dance, Koothu performances, harvest festivals, and public celebrations",
            demoScale = RagaScale.KAFI,
            demoBpm = 128,
            demoVoiceType = "parai",
            photoRes = R.drawable.photo_inst_thappu,
            accentColor = SaffronOchre
        )
    )

    fun tamilNaduTracks(style: TamilNaduStyleFilter = TamilNaduStyleFilter.ALL): List<FolkTrack> {
        val tnTracks = tracks.filter { it.state.equals("Tamil Nadu", ignoreCase = true) }
        return when (style) {
            TamilNaduStyleFilter.ALL -> tnTracks
            TamilNaduStyleFilter.PARAI -> tnTracks.filter { it.tradition.contains("Parai", ignoreCase = true) }
            TamilNaduStyleFilter.VILLUPATTU -> tnTracks.filter { it.tradition.contains("Villupattu", ignoreCase = true) }
            TamilNaduStyleFilter.GAANA -> tnTracks.filter { it.tradition.contains("Gaana", ignoreCase = true) }
            TamilNaduStyleFilter.TRADITIONAL -> tnTracks.filter {
                it.tradition.contains("Nadaswaram", ignoreCase = true) ||
                    it.tradition.contains("Traditional Folk", ignoreCase = true)
            }
        }
    }

    val punjabGenres: List<PunjabGenreInfo> = listOf(
        PunjabGenreInfo(
            id = "pb_bhangra",
            style = PunjabStyleFilter.BHANGRA,
            title = "Bhangra",
            punjabiSubtitle = "ਭੰਗੜਾ • Harvest Rhythm & Dhol Chaal",
            era = "14th Century • Agrarian Punjab",
            description = "Bursting with electric vitality, Bhangra celebrates the joy of ripe golden wheat harvests and community abundance. Powered by the booming double-headed Dhol's iconic swinging 'Chaal' beat and sharp high-register Tumbi riffs, it sets shoulders bouncing effortlessly.",
            history = "Born among farmers in Punjab's Sialkot, Majha, and Doaba belts to herald Baisakhi every April, Bhangra evolved from open-field seasonal rejoicing into one of the world's most recognizable dance and music movements while keeping its Dhol heartbeat deeply sacred.",
            instruments = listOf("Dhol", "Tumbi", "Algoza", "Chimta", "Sapp"),
            culturalHighlight = "Known for exuberant leaps, rhythmic 'Chaal' bass-treble swings, and celebratory Baisakhi colors.",
            photoRes = R.drawable.photo_punjab_bhangra,
            accentColor = AntiqueGold
        ),
        PunjabGenreInfo(
            id = "pb_boliyan",
            style = PunjabStyleFilter.BOLIYAN,
            title = "Boliyan & Giddha",
            punjabiSubtitle = "ਬੋਲੀਆਂ ਤੇ ਗਿੱਧਾ • Rhyming Folk Couplets",
            era = "Traditional Oral Poetry • Malwa & Majha",
            description = "Boliyan are playful, sharp-witted, and deeply emotional rhyming couplets sung in Punjabi circles — most famously during Giddha dance. A lead singer launches a lyrical verse while the entire circle echoes in crisp synchronized claps (taaliyan) and joyous laughter.",
            history = "Preserved across generations of Punjabi women gathering during Teeyan monsoon festivals, harvest evenings, and weddings, Boliyan acted as living folk journalism — expressing love, longing, family wit, satire, and pride in lyrical verse without written manuscripts.",
            instruments = listOf("Synchronized Claps (Taaliyan)", "Dholki", "Ghungroo", "Chimta"),
            culturalHighlight = "Interactive call-and-response poetry weaving humor, resilience, and soaring collective rhythm.",
            photoRes = R.drawable.photo_punjab_boliyan,
            accentColor = TerracottaRose
        ),
        PunjabGenreInfo(
            id = "pb_folk",
            style = PunjabStyleFilter.FOLK,
            title = "Punjabi Folk Songs",
            punjabiSubtitle = "ਲੋਕ ਗੀਤ • Jugni, Heer & Algoza Ballads",
            era = "Timeless Heritage of Five Rivers",
            description = "From mystic wandering tales of Jugni to timeless romances like Heer-Ranjha and Sohni-Mahiwal, traditional Punjabi folk songs balance soaring pastoral melody with raw storytelling accompanied by twin bamboo Algoza flutes, Tumbi, and Dholki.",
            history = "Shaped by Sufi saints, village bards (Dhadis and Mirasis), and agrarian poets across the land of five rivers, Punjabi Lok Geet capture every chapter of life — birth songs, wedding sithniyan, monsoon ballads, and spiritual hymns echoing across twilight plains.",
            instruments = listOf("Algoza (Double Flute)", "Tumbi", "Dholki", "Sarangi", "Dhad"),
            culturalHighlight = "Paired bamboo flutes create a continuous golden drone beneath agile, expressive folk phrases.",
            photoRes = R.drawable.photo_punjab_tumbi_algoza,
            accentColor = SaffronOchre
        )
    )

    fun punjabTracks(style: PunjabStyleFilter = PunjabStyleFilter.ALL): List<FolkTrack> {
        val pbTracks = tracks.filter { it.state.equals("Punjab", ignoreCase = true) }
        return when (style) {
            PunjabStyleFilter.ALL -> pbTracks
            PunjabStyleFilter.BHANGRA -> pbTracks.filter { it.tradition.contains("Bhangra", ignoreCase = true) }
            PunjabStyleFilter.BOLIYAN -> pbTracks.filter { it.tradition.contains("Boliyan", ignoreCase = true) }
            PunjabStyleFilter.FOLK -> pbTracks.filter { it.tradition.contains("Folk Songs", ignoreCase = true) }
        }
    }

    fun trackById(id: String): FolkTrack? = tracks.find { it.id == id }
    fun tracksForTradition(tradition: FolkTradition): List<FolkTrack> =
        tracks.filter { it.state.equals(tradition.state, ignoreCase = true) || it.region == tradition.region }
            .take(3)
}
