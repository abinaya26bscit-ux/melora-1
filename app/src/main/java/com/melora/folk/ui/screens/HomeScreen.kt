package com.melora.folk.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBalance
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.AutoStories
import androidx.compose.material.icons.filled.Celebration
import androidx.compose.material.icons.filled.FormatQuote
import androidx.compose.material.icons.filled.Grass
import androidx.compose.material.icons.filled.Landscape
import androidx.compose.material.icons.filled.Place
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.SelfImprovement
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.melora.folk.R
import com.melora.folk.data.FolkRepository
import com.melora.folk.model.FeaturedArtist
import com.melora.folk.model.FolkCategory
import com.melora.folk.model.FolkInstrument
import com.melora.folk.model.FolkTrack
import com.melora.folk.model.FolkTradition
import com.melora.folk.model.PopularState
import com.melora.folk.model.RegionFilter
import com.melora.folk.ui.components.FolkTrackCard
import com.melora.folk.ui.components.GoldBadge
import com.melora.folk.ui.components.MandalaOrnament
import com.melora.folk.ui.components.MeloraFilterChip
import com.melora.folk.ui.components.MeloraSearchBar
import com.melora.folk.ui.components.MeloraSearchResultsPanel
import com.melora.folk.ui.components.SearchQuickSuggestions
import com.melora.folk.ui.components.SectionHeader
import com.melora.folk.ui.components.performMeloraSearch
import com.melora.folk.ui.theme.AntiqueGold
import com.melora.folk.ui.theme.BrightGold
import com.melora.folk.ui.theme.ChampagneGold
import com.melora.folk.ui.theme.CreamCanvas
import com.melora.folk.ui.theme.DeepGold
import com.melora.folk.ui.theme.InkMutedOnDark
import com.melora.folk.ui.theme.InkOnDark
import com.melora.folk.ui.theme.InkPrimary
import com.melora.folk.ui.theme.InkSecondary
import com.melora.folk.ui.theme.PlumAccent
import com.melora.folk.ui.theme.RoyalPurple
import com.melora.folk.ui.theme.SandBorder
import com.melora.folk.ui.theme.VelvetNight
import com.melora.folk.ui.theme.WarmAlabaster
import java.util.Calendar

@Composable
fun HomeScreen(
    currentTrackId: String?,
    isPlaying: Boolean,
    favoriteTrackIds: Set<String>,
    previewingInstrumentId: String?,
    bestQuizScore: Int,
    onPlayTrack: (FolkTrack) -> Unit,
    onToggleFavorite: (String) -> Unit,
    onSelectTradition: (FolkTradition) -> Unit,
    onSelectInstrument: (FolkInstrument) -> Unit,
    onPreviewInstrument: (FolkInstrument) -> Unit,
    onOpenExplore: () -> Unit,
    onOpenQuiz: () -> Unit,
    onOpenTamilNadu: () -> Unit,
    onOpenPunjab: () -> Unit,
    contentBottomPadding: PaddingValues
) {
    var searchQuery by remember { mutableStateOf("") }
    var selectedRegion by remember { mutableStateOf(RegionFilter.ALL) }
    var selectedCategoryId by remember { mutableStateOf<String?>(null) }

    val searchResults = remember(searchQuery) { performMeloraSearch(searchQuery) }
    val isSearching = searchQuery.isNotBlank()

    val greeting = remember {
        val hour = Calendar.getInstance().get(Calendar.HOUR_OF_DAY)
        when {
            hour < 12 -> "Good Morning"
            hour < 17 -> "Good Afternoon"
            else -> "Good Evening"
        }
    }

    val filteredTracks = remember(selectedRegion) {
        if (selectedRegion == RegionFilter.ALL) FolkRepository.tracks
        else FolkRepository.tracks.filter { it.region == selectedRegion }
    }
    val dailyQuote = FolkRepository.quotes.first()

    val liveMoments = remember {
        listOf(
            Triple("Desert Twilight • Jaisalmer", "Manganiyar Sarangi & Dholak", R.drawable.photo_rajasthan_perf to "tr_kesariya"),
            Triple("Navratri Courtyard • Vadodara", "Garba & Dandiya Raas", R.drawable.photo_garba_perf to "tr_garba_circle"),
            Triple("Sunrise Temple • Thanjavur", "Nadaswaram & Thavil", R.drawable.photo_south_nadaswaram_perf to "tr_temple_dawn"),
            Triple("Harvest Beats • Punjab", "Dhol & Bhangra Rhythm", R.drawable.photo_punjab_dhol_perf to "tr_punjab_harvest"),
            Triple("Riverbank Dusk • Bengal", "Soulful Baul Ektara", R.drawable.photo_bengal_baul_perf to "tr_baul_river")
        )
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(CreamCanvas),
        contentPadding = PaddingValues(
            top = 12.dp,
            bottom = contentBottomPadding.calculateBottomPadding() + 24.dp
        ),
        verticalArrangement = Arrangement.spacedBy(22.dp)
    ) {
        // 1. Welcome Header & Brand Mark
        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = "MELORA",
                            style = MaterialTheme.typography.headlineLarge.copy(
                                letterSpacing = 2.6.sp,
                                fontWeight = FontWeight.Bold
                            ),
                            color = RoyalPurple
                        )
                        Spacer(Modifier.width(6.dp))
                        Box(
                            modifier = Modifier
                                .size(7.dp)
                                .clip(CircleShape)
                                .background(AntiqueGold)
                        )
                    }
                    Spacer(Modifier.height(2.dp))
                    Text(
                        text = "Namaste • $greeting, explore India’s folk soul",
                        style = MaterialTheme.typography.bodySmall,
                        color = InkSecondary,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }

                Spacer(Modifier.width(8.dp))

                Surface(
                    modifier = Modifier
                        .clip(RoundedCornerShape(50))
                        .clickable(onClick = onOpenQuiz),
                    shape = RoundedCornerShape(50),
                    color = ChampagneGold,
                    border = BorderStroke(1.dp, AntiqueGold.copy(alpha = 0.65f))
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Quiz,
                            contentDescription = "Heritage Quiz",
                            tint = RoyalPurple,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(Modifier.width(5.dp))
                        Text(
                            text = "Quiz • $bestQuizScore/5",
                            style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                            color = RoyalPurple
                        )
                    }
                }
            }
        }

        // 1b. Global Working Search Bar (Songs, States, Instruments, Dances, Artists)
        item {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                MeloraSearchBar(
                    query = searchQuery,
                    onQueryChange = { searchQuery = it },
                    modifier = Modifier.padding(horizontal = 20.dp)
                )
                if (!isSearching) {
                    SearchQuickSuggestions(onPickSuggestion = { searchQuery = it })
                }
            }
        }

        if (isSearching) {
            item {
                MeloraSearchResultsPanel(
                    query = searchQuery,
                    results = searchResults,
                    currentTrackId = currentTrackId,
                    isPlaying = isPlaying,
                    favoriteTrackIds = favoriteTrackIds,
                    previewingInstrumentId = previewingInstrumentId,
                    onClearSearch = { searchQuery = "" },
                    onPlayTrack = onPlayTrack,
                    onToggleFavorite = onToggleFavorite,
                    onSelectState = { state ->
                        searchQuery = ""
                        when {
                            state.stateName.equals("Tamil Nadu", ignoreCase = true) -> onOpenTamilNadu()
                            state.stateName.equals("Punjab", ignoreCase = true) -> onOpenPunjab()
                            else -> {
                                selectedCategoryId = null
                                selectedRegion = state.region
                            }
                        }
                    },
                    onSelectInstrument = onSelectInstrument,
                    onPreviewInstrument = onPreviewInstrument,
                    onSelectDance = onSelectTradition,
                    onSelectArtist = { artist ->
                        FolkRepository.trackById(artist.linkedTrackId)?.let(onPlayTrack)
                    }
                )
            }
        } else {
        // 2. Attractive Welcome Hero with Realistic Live Performance Photo
        item {
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp)
                    .clip(RoundedCornerShape(28.dp))
                    .clickable { onPlayTrack(FolkRepository.tracks.first()) },
                shape = RoundedCornerShape(28.dp),
                color = VelvetNight,
                border = BorderStroke(1.3.dp, AntiqueGold.copy(alpha = 0.72f)),
                shadowElevation = 10.dp
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(238.dp)
                ) {
                    Image(
                        painter = painterResource(R.drawable.photo_rajasthan_perf),
                        contentDescription = "Live Rajasthani folk musicians performing at twilight",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize()
                    )
                    // Rich Royal Purple Editorial Gradient Scrim
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(
                                Brush.verticalGradient(
                                    colors = listOf(
                                        VelvetNight.copy(alpha = 0.30f),
                                        VelvetNight.copy(alpha = 0.62f),
                                        VelvetNight.copy(alpha = 0.92f)
                                    )
                                )
                            )
                    )
                    MandalaOrnament(
                        modifier = Modifier
                            .size(160.dp)
                            .align(Alignment.TopEnd)
                            .offset(x = 42.dp, y = (-32).dp),
                        color = BrightGold.copy(alpha = 0.25f),
                        spinning = isPlaying
                    )

                    Row(
                        modifier = Modifier
                            .align(Alignment.TopStart)
                            .padding(18.dp),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        GoldBadge(text = "WELCOME TO MELORA", onDark = true)
                        Surface(
                            shape = RoundedCornerShape(50),
                            color = RoyalPurple.copy(alpha = 0.78f),
                            border = BorderStroke(0.8.dp, BrightGold.copy(alpha = 0.5f))
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 9.dp, vertical = 4.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(6.dp)
                                        .clip(CircleShape)
                                        .background(BrightGold)
                                )
                                Spacer(Modifier.width(5.dp))
                                Text(
                                    text = "LIVE HERITAGE",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = InkOnDark
                                )
                            }
                        }
                    }

                    Column(
                        modifier = Modifier
                            .align(Alignment.BottomStart)
                            .padding(20.dp)
                    ) {
                        Text(
                            text = "Voices of Every Soil,\nRhythms of Every Season",
                            style = MaterialTheme.typography.headlineLarge.copy(
                                fontSize = 23.sp,
                                lineHeight = 29.sp
                            ),
                            color = InkOnDark
                        )
                        Spacer(Modifier.height(6.dp))
                        Text(
                            text = "Step into India’s vibrant folk traditions — desert ballads, temple dawn ragas, harvest drums & mystic river songs.",
                            style = MaterialTheme.typography.bodySmall,
                            color = ChampagneGold.copy(alpha = 0.92f),
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis
                        )
                        Spacer(Modifier.height(14.dp))
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(10.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Surface(
                                shape = RoundedCornerShape(50),
                                color = BrightGold,
                                shadowElevation = 4.dp
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 9.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Icon(
                                        imageVector = Icons.Filled.PlayArrow,
                                        contentDescription = "Listen now",
                                        tint = VelvetNight,
                                        modifier = Modifier.size(18.dp)
                                    )
                                    Spacer(Modifier.width(4.dp))
                                    Text(
                                        text = "Start Listening",
                                        style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                                        color = VelvetNight
                                    )
                                }
                            }
                            Surface(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(50))
                                    .clickable(onClick = onOpenExplore),
                                shape = RoundedCornerShape(50),
                                color = InkOnDark.copy(alpha = 0.14f),
                                border = BorderStroke(1.dp, ChampagneGold.copy(alpha = 0.55f))
                            ) {
                                Text(
                                    text = "Explore Atlas",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = InkOnDark,
                                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 9.dp)
                                )
                            }
                        }
                    }
                }
            }
        }

        // 3. Indian Folk Music Categories (2-column modern grid)
        item {
            Column(
                modifier = Modifier.padding(horizontal = 20.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                SectionHeader(
                    title = "Folk Music Categories",
                    subtitle = "Tap a style to discover matching melodies"
                )

                val rows = remember { FolkRepository.categories.chunked(2) }
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    rows.forEach { pair ->
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            pair.forEach { category ->
                                val isSelected = selectedCategoryId == category.id
                                FolkCategoryCard(
                                    category = category,
                                    selected = isSelected,
                                    onClick = {
                                        if (isSelected) {
                                            selectedCategoryId = null
                                            selectedRegion = RegionFilter.ALL
                                        } else {
                                            selectedCategoryId = category.id
                                            selectedRegion = category.filterRegion ?: RegionFilter.ALL
                                        }
                                    },
                                    modifier = Modifier.weight(1f)
                                )
                            }
                        }
                    }
                }
            }
        }

        // 3b. Dedicated Tamil Nadu Folk Music Spotlight Card
        item {
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp)
                    .clip(RoundedCornerShape(24.dp))
                    .clickable(onClick = onOpenTamilNadu),
                shape = RoundedCornerShape(24.dp),
                color = VelvetNight,
                border = BorderStroke(1.3.dp, BrightGold.copy(alpha = 0.7f)),
                shadowElevation = 8.dp
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(172.dp)
                ) {
                    Image(
                        painter = painterResource(R.drawable.photo_tn_villupattu),
                        contentDescription = "Tamil Nadu folk music Villupattu live performance",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize()
                    )
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(
                                Brush.horizontalGradient(
                                    listOf(
                                        VelvetNight.copy(alpha = 0.94f),
                                        VelvetNight.copy(alpha = 0.72f),
                                        VelvetNight.copy(alpha = 0.25f)
                                    )
                                )
                            )
                    )
                    Column(
                        modifier = Modifier
                            .align(Alignment.CenterStart)
                            .padding(18.dp)
                            .fillMaxWidth(0.72f)
                    ) {
                        GoldBadge(text = "SPECIAL SECTION", onDark = true)
                        Spacer(Modifier.height(8.dp))
                        Text(
                            text = "Tamil Nadu\nFolk Music",
                            style = MaterialTheme.typography.headlineMedium.copy(
                                fontWeight = FontWeight.Bold,
                                lineHeight = 25.sp
                            ),
                            color = InkOnDark
                        )
                        Spacer(Modifier.height(4.dp))
                        Text(
                            text = "Parai Isai • Villupattu • Gaana • Traditional Folk with history & live sound",
                            style = MaterialTheme.typography.labelSmall,
                            color = ChampagneGold
                        )
                        Spacer(Modifier.height(10.dp))
                        Surface(
                            shape = RoundedCornerShape(50),
                            color = BrightGold
                        ) {
                            Text(
                                text = "Open Section →",
                                style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                                color = VelvetNight,
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                            )
                        }
                    }
                }
            }
        }

        // 3c. Dedicated Punjab Folk Music Spotlight Card
        item {
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp)
                    .clip(RoundedCornerShape(24.dp))
                    .clickable(onClick = onOpenPunjab),
                shape = RoundedCornerShape(24.dp),
                color = VelvetNight,
                border = BorderStroke(1.3.dp, AntiqueGold.copy(alpha = 0.72f)),
                shadowElevation = 8.dp
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(172.dp)
                ) {
                    Image(
                        painter = painterResource(R.drawable.photo_punjab_dhol_perf),
                        contentDescription = "Punjab folk music Dhol live performance",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize()
                    )
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(
                                Brush.horizontalGradient(
                                    listOf(
                                        VelvetNight.copy(alpha = 0.94f),
                                        VelvetNight.copy(alpha = 0.72f),
                                        VelvetNight.copy(alpha = 0.25f)
                                    )
                                )
                            )
                    )
                    Column(
                        modifier = Modifier
                            .align(Alignment.CenterStart)
                            .padding(18.dp)
                            .fillMaxWidth(0.72f)
                    ) {
                        GoldBadge(text = "SPECIAL SECTION", onDark = true)
                        Spacer(Modifier.height(8.dp))
                        Text(
                            text = "Punjab\nFolk Music",
                            style = MaterialTheme.typography.headlineMedium.copy(
                                fontWeight = FontWeight.Bold,
                                lineHeight = 25.sp
                            ),
                            color = InkOnDark
                        )
                        Spacer(Modifier.height(4.dp))
                        Text(
                            text = "Bhangra • Boliyan • Punjabi Folk Songs with culture & live Dhol",
                            style = MaterialTheme.typography.labelSmall,
                            color = ChampagneGold
                        )
                        Spacer(Modifier.height(10.dp))
                        Surface(
                            shape = RoundedCornerShape(50),
                            color = BrightGold
                        ) {
                            Text(
                                text = "Open Section →",
                                style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                                color = VelvetNight,
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                            )
                        }
                    }
                }
            }
        }

        // 4. Popular States (Realistic Photo Cards)
        item {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                SectionHeader(
                    title = "Popular States",
                    subtitle = "Iconic musical landscapes across India",
                    actionLabel = "See All",
                    onAction = onOpenExplore,
                    modifier = Modifier.padding(horizontal = 20.dp)
                )

                LazyRow(
                    contentPadding = PaddingValues(horizontal = 20.dp),
                    horizontalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    items(FolkRepository.popularStates, key = { it.id }) { state ->
                        PopularStatePhotoCard(
                            state = state,
                            selected = selectedRegion == state.region && selectedCategoryId == null,
                            onClick = {
                                when {
                                    state.stateName.equals("Tamil Nadu", ignoreCase = true) -> onOpenTamilNadu()
                                    state.stateName.equals("Punjab", ignoreCase = true) -> onOpenPunjab()
                                    else -> {
                                        selectedCategoryId = null
                                        selectedRegion = if (selectedRegion == state.region) {
                                            RegionFilter.ALL
                                        } else state.region
                                    }
                                }
                            }
                        )
                    }
                }
            }
        }

        // 5. Featured Artists (Realistic Portrait Spotlights)
        item {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                SectionHeader(
                    title = "Featured Artists",
                    subtitle = "Custodians carrying living folk lineages forward",
                    modifier = Modifier.padding(horizontal = 20.dp)
                )

                LazyRow(
                    contentPadding = PaddingValues(horizontal = 20.dp),
                    horizontalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    items(FolkRepository.featuredArtists, key = { it.id }) { artist ->
                        FeaturedArtistCard(
                            artist = artist,
                            onListen = {
                                FolkRepository.trackById(artist.linkedTrackId)?.let(onPlayTrack)
                            }
                        )
                    }
                }
            }
        }

        // 6. Live Performance Gallery (Realistic Documentary Photos)
        item {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                SectionHeader(
                    title = "Live Performances",
                    subtitle = "Authentic scenes from courtyards, temples & festivals",
                    modifier = Modifier.padding(horizontal = 20.dp)
                )

                LazyRow(
                    contentPadding = PaddingValues(horizontal = 20.dp),
                    horizontalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    items(liveMoments) { (title, subtitle, photoAndTrack) ->
                        val (photoRes, trackId) = photoAndTrack
                        LivePerformanceCard(
                            title = title,
                            subtitle = subtitle,
                            photoRes = photoRes,
                            onClick = {
                                FolkRepository.trackById(trackId)?.let(onPlayTrack)
                            }
                        )
                    }
                }
            }
        }

        // 7. Cultural Note Quote
        item {
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp),
                shape = RoundedCornerShape(22.dp),
                color = WarmAlabaster,
                border = BorderStroke(1.dp, AntiqueGold.copy(alpha = 0.48f)),
                shadowElevation = 2.dp
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.Top
                ) {
                    Box(
                        modifier = Modifier
                            .size(40.dp)
                            .clip(CircleShape)
                            .background(RoyalPurple),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Filled.FormatQuote,
                            contentDescription = null,
                            tint = BrightGold,
                            modifier = Modifier.size(22.dp)
                        )
                    }
                    Spacer(Modifier.width(12.dp))
                    Column {
                        Text(
                            text = "CULTURAL NOTE • ${dailyQuote.region.uppercase()}",
                            style = MaterialTheme.typography.labelSmall,
                            color = AntiqueGold
                        )
                        Spacer(Modifier.height(4.dp))
                        Text(
                            text = "“${dailyQuote.text}”",
                            style = MaterialTheme.typography.bodyLarge.copy(
                                fontStyle = FontStyle.Italic,
                                lineHeight = 22.sp
                            ),
                            color = InkPrimary
                        )
                        Spacer(Modifier.height(5.dp))
                        Text(
                            text = "— ${dailyQuote.attribution}",
                            style = MaterialTheme.typography.labelMedium,
                            color = InkSecondary
                        )
                    }
                }
            }
        }

        // 8. Region Filters & Curated Playable Tracks
        item {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                SectionHeader(
                    title = "Curated Folk Tracks",
                    subtitle = if (selectedRegion == RegionFilter.ALL) {
                        "Synthesized live with regional ragas & talas"
                    } else {
                        "Showing ${selectedRegion.label} India melodies"
                    },
                    actionLabel = if (selectedRegion != RegionFilter.ALL) "Reset" else null,
                    onAction = if (selectedRegion != RegionFilter.ALL) {
                        {
                            selectedRegion = RegionFilter.ALL
                            selectedCategoryId = null
                        }
                    } else null,
                    modifier = Modifier.padding(horizontal = 20.dp)
                )

                LazyRow(
                    contentPadding = PaddingValues(horizontal = 20.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(RegionFilter.entries) { region ->
                        MeloraFilterChip(
                            label = region.label,
                            selected = selectedRegion == region,
                            onClick = {
                                selectedCategoryId = null
                                selectedRegion = region
                            }
                        )
                    }
                }
            }
        }

        items(filteredTracks, key = { it.id }) { track ->
            FolkTrackCard(
                track = track,
                isActive = currentTrackId == track.id,
                isPlaying = currentTrackId == track.id && isPlaying,
                isFavorite = favoriteTrackIds.contains(track.id),
                onPlayClick = { onPlayTrack(track) },
                onFavoriteClick = { onToggleFavorite(track.id) },
                modifier = Modifier.padding(horizontal = 20.dp)
            )
        }
        }
    }
}

@Composable
private fun FolkCategoryCard(
    category: FolkCategory,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val icon: ImageVector = when (category.iconKey) {
        "desert" -> Icons.Filled.Landscape
        "mystic" -> Icons.Filled.SelfImprovement
        "temple" -> Icons.Filled.AccountBalance
        "dance" -> Icons.Filled.Celebration
        "harvest" -> Icons.Filled.Grass
        else -> Icons.Filled.AutoStories
    }

    Surface(
        modifier = modifier
            .clip(RoundedCornerShape(18.dp))
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(18.dp),
        color = if (selected) RoyalPurple else WarmAlabaster,
        border = BorderStroke(
            width = if (selected) 1.3.dp else 1.dp,
            color = if (selected) BrightGold else SandBorder
        ),
        shadowElevation = if (selected) 5.dp else 1.dp
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(
                        if (selected) BrightGold.copy(alpha = 0.22f)
                        else category.accentColor.copy(alpha = 0.14f)
                    ),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = category.title,
                    tint = if (selected) BrightGold else category.accentColor,
                    modifier = Modifier.size(21.dp)
                )
            }
            Spacer(Modifier.width(10.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = category.title,
                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                    color = if (selected) InkOnDark else InkPrimary,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = category.subtitle,
                    style = MaterialTheme.typography.labelSmall,
                    color = if (selected) ChampagneGold else InkSecondary,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}

@Composable
private fun PopularStatePhotoCard(
    state: PopularState,
    selected: Boolean,
    onClick: () -> Unit
) {
    Surface(
        modifier = Modifier
            .width(156.dp)
            .height(194.dp)
            .clip(RoundedCornerShape(22.dp))
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(22.dp),
        color = VelvetNight,
        border = BorderStroke(
            width = if (selected) 2.dp else 1.dp,
            color = if (selected) BrightGold else AntiqueGold.copy(alpha = 0.45f)
        ),
        shadowElevation = if (selected) 8.dp else 3.dp
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            Image(
                painter = painterResource(state.photoRes),
                contentDescription = "${state.stateName} folk performance",
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.verticalGradient(
                            listOf(
                                Color.Transparent,
                                VelvetNight.copy(alpha = 0.35f),
                                VelvetNight.copy(alpha = 0.90f)
                            )
                        )
                    )
            )
            GoldBadge(
                text = state.traditionsCount.uppercase(),
                onDark = true,
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .padding(10.dp)
            )
            Column(
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(12.dp)
            ) {
                Text(
                    text = state.stateName,
                    style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                    color = InkOnDark,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(Modifier.height(2.dp))
                Text(
                    text = state.signatureStyle,
                    style = MaterialTheme.typography.labelSmall,
                    color = ChampagneGold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}

@Composable
private fun FeaturedArtistCard(
    artist: FeaturedArtist,
    onListen: () -> Unit
) {
    Surface(
        modifier = Modifier
            .width(238.dp)
            .clip(RoundedCornerShape(22.dp))
            .clickable(onClick = onListen),
        shape = RoundedCornerShape(22.dp),
        color = WarmAlabaster,
        border = BorderStroke(1.dp, SandBorder),
        shadowElevation = 3.dp
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Image(
                    painter = painterResource(artist.photoRes),
                    contentDescription = artist.name,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .size(62.dp)
                        .clip(CircleShape)
                        .border(2.dp, AntiqueGold, CircleShape)
                )
                Spacer(Modifier.width(12.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = artist.name,
                        style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                        color = InkPrimary,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                    Spacer(Modifier.height(2.dp))
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Filled.Place,
                            contentDescription = null,
                            tint = AntiqueGold,
                            modifier = Modifier.size(12.dp)
                        )
                        Spacer(Modifier.width(2.dp))
                        Text(
                            text = artist.state,
                            style = MaterialTheme.typography.labelSmall,
                            color = InkSecondary,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
            }

            Spacer(Modifier.height(10.dp))
            GoldBadge(text = artist.specialty)
            Spacer(Modifier.height(8.dp))
            Text(
                text = artist.bio,
                style = MaterialTheme.typography.bodySmall,
                color = InkSecondary,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
                lineHeight = 17.sp
            )
            Spacer(Modifier.height(10.dp))
            Surface(
                shape = RoundedCornerShape(50),
                color = RoyalPurple
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Filled.PlayArrow,
                        contentDescription = null,
                        tint = BrightGold,
                        modifier = Modifier.size(15.dp)
                    )
                    Spacer(Modifier.width(4.dp))
                    Text(
                        text = "Listen to Featured Track",
                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                        color = ChampagneGold
                    )
                }
            }
        }
    }
}

@Composable
private fun LivePerformanceCard(
    title: String,
    subtitle: String,
    photoRes: Int,
    onClick: () -> Unit
) {
    Surface(
        modifier = Modifier
            .width(252.dp)
            .height(166.dp)
            .clip(RoundedCornerShape(22.dp))
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(22.dp),
        color = VelvetNight,
        border = BorderStroke(1.dp, AntiqueGold.copy(alpha = 0.5f)),
        shadowElevation = 4.dp
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            Image(
                painter = painterResource(photoRes),
                contentDescription = title,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.verticalGradient(
                            listOf(
                                Color.Transparent,
                                VelvetNight.copy(alpha = 0.25f),
                                VelvetNight.copy(alpha = 0.88f)
                            )
                        )
                    )
            )
            Box(
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(10.dp)
                    .size(34.dp)
                    .clip(CircleShape)
                    .background(BrightGold),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Filled.PlayArrow,
                    contentDescription = "Play moment",
                    tint = VelvetNight,
                    modifier = Modifier.size(20.dp)
                )
            }
            Column(
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(14.dp)
            ) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                    color = InkOnDark,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.labelSmall,
                    color = ChampagneGold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}
