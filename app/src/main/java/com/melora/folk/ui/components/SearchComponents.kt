package com.melora.folk.ui.components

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
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.Celebration
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.MusicNote
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Place
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.SearchOff
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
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
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.melora.folk.data.FolkRepository
import com.melora.folk.model.FeaturedArtist
import com.melora.folk.model.FolkInstrument
import com.melora.folk.model.FolkTrack
import com.melora.folk.model.FolkTradition
import com.melora.folk.model.PopularState
import com.melora.folk.ui.theme.AntiqueGold
import com.melora.folk.ui.theme.BrightGold
import com.melora.folk.ui.theme.ChampagneGold
import com.melora.folk.ui.theme.CreamCanvas
import com.melora.folk.ui.theme.DeepGold
import com.melora.folk.ui.theme.InkOnDark
import com.melora.folk.ui.theme.InkPrimary
import com.melora.folk.ui.theme.InkSecondary
import com.melora.folk.ui.theme.PlumAccent
import com.melora.folk.ui.theme.RoyalPurple
import com.melora.folk.ui.theme.SandBorder
import com.melora.folk.ui.theme.VelvetNight
import com.melora.folk.ui.theme.WarmAlabaster

enum class SearchCategoryTab(val label: String) {
    ALL("All"),
    SONGS("Songs"),
    STATES("States"),
    INSTRUMENTS("Instruments"),
    DANCES("Dances"),
    ARTISTS("Artists")
}

data class MeloraSearchResultsData(
    val songs: List<FolkTrack>,
    val states: List<PopularState>,
    val instruments: List<FolkInstrument>,
    val dances: List<FolkTradition>,
    val artists: List<FeaturedArtist>
) {
    val totalCount: Int
        get() = songs.size + states.size + instruments.size + dances.size + artists.size
}

fun performMeloraSearch(rawQuery: String): MeloraSearchResultsData {
    val q = rawQuery.trim().lowercase()
    if (q.isEmpty()) {
        return MeloraSearchResultsData(emptyList(), emptyList(), emptyList(), emptyList(), emptyList())
    }

    val songs = FolkRepository.tracks.filter { track ->
        track.title.lowercase().contains(q) ||
            track.artist.lowercase().contains(q) ||
            track.state.lowercase().contains(q) ||
            track.region.label.lowercase().contains(q) ||
            track.tradition.lowercase().contains(q) ||
            track.mood.lowercase().contains(q) ||
            track.raga.name.lowercase().contains(q) ||
            track.story.lowercase().contains(q) ||
            track.keyInstruments.any { it.lowercase().contains(q) }
    }

    val states = FolkRepository.popularStates.filter { state ->
        state.stateName.lowercase().contains(q) ||
            state.region.label.lowercase().contains(q) ||
            state.signatureStyle.lowercase().contains(q)
    }

    val instruments = FolkRepository.instruments.filter { inst ->
        inst.name.lowercase().contains(q) ||
            inst.originState.lowercase().contains(q) ||
            inst.region.label.lowercase().contains(q) ||
            inst.family.label.lowercase().contains(q) ||
            inst.material.lowercase().contains(q) ||
            inst.description.lowercase().contains(q) ||
            inst.culturalRole.lowercase().contains(q)
    }

    val dances = FolkRepository.traditions.filter { trad ->
        trad.danceForm.lowercase().contains(q) ||
            trad.name.lowercase().contains(q) ||
            trad.state.lowercase().contains(q) ||
            trad.region.label.lowercase().contains(q) ||
            trad.tagline.lowercase().contains(q) ||
            trad.description.lowercase().contains(q) ||
            trad.instruments.any { it.lowercase().contains(q) }
    }

    val artists = FolkRepository.featuredArtists.filter { artist ->
        artist.name.lowercase().contains(q) ||
            artist.state.lowercase().contains(q) ||
            artist.specialty.lowercase().contains(q) ||
            artist.bio.lowercase().contains(q)
    }

    return MeloraSearchResultsData(
        songs = songs,
        states = states,
        instruments = instruments,
        dances = dances,
        artists = artists
    )
}

@Composable
fun MeloraSearchBar(
    query: String,
    onQueryChange: (String) -> Unit,
    placeholder: String = "Search songs, states, instruments, dances, artists…",
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier, verticalArrangement = Arrangement.spacedBy(8.dp)) {
        OutlinedTextField(
            value = query,
            onValueChange = onQueryChange,
            placeholder = {
                Text(
                    text = placeholder,
                    color = InkSecondary.copy(alpha = 0.72f),
                    style = MaterialTheme.typography.bodySmall,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            },
            leadingIcon = {
                Icon(
                    imageVector = Icons.Filled.Search,
                    contentDescription = "Search",
                    tint = AntiqueGold
                )
            },
            trailingIcon = {
                if (query.isNotEmpty()) {
                    IconButton(onClick = { onQueryChange("") }) {
                        Icon(
                            imageVector = Icons.Filled.Close,
                            contentDescription = "Clear search",
                            tint = RoyalPurple
                        )
                    }
                }
            },
            singleLine = true,
            shape = RoundedCornerShape(18.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = WarmAlabaster,
                unfocusedContainerColor = WarmAlabaster,
                focusedBorderColor = AntiqueGold,
                unfocusedBorderColor = SandBorder,
                focusedTextColor = InkPrimary,
                unfocusedTextColor = InkPrimary,
                cursorColor = RoyalPurple
            ),
            modifier = Modifier.fillMaxWidth()
        )
    }
}

@Composable
fun SearchQuickSuggestions(
    onPickSuggestion: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val suggestions = remember {
        listOf("Rajasthan", "Baul", "Ektara", "Garba", "Bhangra", "Nadaswaram", "Kartik")
    }
    LazyRow(
        modifier = modifier,
        contentPadding = PaddingValues(horizontal = 20.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(suggestions) { term ->
            Surface(
                modifier = Modifier
                    .clip(RoundedCornerShape(50))
                    .clickable { onPickSuggestion(term) },
                shape = RoundedCornerShape(50),
                color = ChampagneGold.copy(alpha = 0.55f),
                border = BorderStroke(0.8.dp, AntiqueGold.copy(alpha = 0.45f))
            ) {
                Text(
                    text = term,
                    style = MaterialTheme.typography.labelMedium,
                    color = DeepGold,
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                )
            }
        }
    }
}

@Composable
fun MeloraSearchResultsPanel(
    query: String,
    results: MeloraSearchResultsData,
    currentTrackId: String?,
    isPlaying: Boolean,
    favoriteTrackIds: Set<String>,
    previewingInstrumentId: String?,
    onClearSearch: () -> Unit,
    onPlayTrack: (FolkTrack) -> Unit,
    onToggleFavorite: (String) -> Unit,
    onSelectState: (PopularState) -> Unit,
    onSelectInstrument: (FolkInstrument) -> Unit,
    onPreviewInstrument: (FolkInstrument) -> Unit,
    onSelectDance: (FolkTradition) -> Unit,
    onSelectArtist: (FeaturedArtist) -> Unit,
    modifier: Modifier = Modifier
) {
    var activeTab by remember(query) { mutableStateOf(SearchCategoryTab.ALL) }

    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // Results summary & filter pills
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "${results.totalCount} ${if (results.totalCount == 1) "match" else "matches"} for “${query.trim()}”",
                style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                color = RoyalPurple,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.weight(1f)
            )
            Spacer(Modifier.width(8.dp))
            Text(
                text = "Clear",
                style = MaterialTheme.typography.labelLarge,
                color = PlumAccent,
                modifier = Modifier
                    .clip(RoundedCornerShape(10.dp))
                    .clickable(onClick = onClearSearch)
                    .padding(horizontal = 8.dp, vertical = 4.dp)
            )
        }

        if (results.totalCount > 0) {
            LazyRow(
                contentPadding = PaddingValues(horizontal = 20.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(SearchCategoryTab.entries) { tab ->
                    val count = when (tab) {
                        SearchCategoryTab.ALL -> results.totalCount
                        SearchCategoryTab.SONGS -> results.songs.size
                        SearchCategoryTab.STATES -> results.states.size
                        SearchCategoryTab.INSTRUMENTS -> results.instruments.size
                        SearchCategoryTab.DANCES -> results.dances.size
                        SearchCategoryTab.ARTISTS -> results.artists.size
                    }
                    if (tab == SearchCategoryTab.ALL || count > 0) {
                        MeloraFilterChip(
                            label = if (tab == SearchCategoryTab.ALL) "All ($count)" else "${tab.label} ($count)",
                            selected = activeTab == tab,
                            onClick = { activeTab = tab }
                        )
                    }
                }
            }
        }

        if (results.totalCount == 0) {
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp),
                shape = RoundedCornerShape(22.dp),
                color = WarmAlabaster,
                border = BorderStroke(1.dp, SandBorder)
            ) {
                Column(
                    modifier = Modifier.padding(28.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Box(
                        modifier = Modifier
                            .size(54.dp)
                            .clip(CircleShape)
                            .background(ChampagneGold),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Filled.SearchOff,
                            contentDescription = null,
                            tint = RoyalPurple,
                            modifier = Modifier.size(28.dp)
                        )
                    }
                    Spacer(Modifier.height(10.dp))
                    Text(
                        text = "No matching folk heritage found",
                        style = MaterialTheme.typography.titleMedium,
                        color = RoyalPurple
                    )
                    Spacer(Modifier.height(4.dp))
                    Text(
                        text = "Try searching for Rajasthan, Baul, Ektara, Garba, Bhangra, Nadaswaram, or Kartik.",
                        style = MaterialTheme.typography.bodySmall,
                        color = InkSecondary
                    )
                }
            }
        } else {
            // Folk Songs
            if ((activeTab == SearchCategoryTab.ALL || activeTab == SearchCategoryTab.SONGS) && results.songs.isNotEmpty()) {
                SearchSectionLabel("FOLK SONGS", results.songs.size)
                results.songs.forEach { track ->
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

            // Artists
            if ((activeTab == SearchCategoryTab.ALL || activeTab == SearchCategoryTab.ARTISTS) && results.artists.isNotEmpty()) {
                SearchSectionLabel("FEATURED ARTISTS", results.artists.size)
                results.artists.forEach { artist ->
                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 20.dp)
                            .clip(RoundedCornerShape(18.dp))
                            .clickable { onSelectArtist(artist) },
                        shape = RoundedCornerShape(18.dp),
                        color = WarmAlabaster,
                        border = BorderStroke(1.dp, SandBorder),
                        shadowElevation = 2.dp
                    ) {
                        Row(
                            modifier = Modifier.padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Image(
                                painter = painterResource(artist.photoRes),
                                contentDescription = artist.name,
                                contentScale = ContentScale.Crop,
                                modifier = Modifier
                                    .size(54.dp)
                                    .clip(CircleShape)
                                    .border(1.5.dp, AntiqueGold, CircleShape)
                            )
                            Spacer(Modifier.width(12.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = artist.name,
                                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                                    color = InkPrimary,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                                Text(
                                    text = "${artist.specialty} • ${artist.state}",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = InkSecondary,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                                Spacer(Modifier.height(4.dp))
                                GoldBadge(text = "ARTIST")
                            }
                            Box(
                                modifier = Modifier
                                    .size(36.dp)
                                    .clip(CircleShape)
                                    .background(RoyalPurple),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.PlayArrow,
                                    contentDescription = "Play artist track",
                                    tint = BrightGold,
                                    modifier = Modifier.size(20.dp)
                                )
                            }
                        }
                    }
                }
            }

            // Popular States
            if ((activeTab == SearchCategoryTab.ALL || activeTab == SearchCategoryTab.STATES) && results.states.isNotEmpty()) {
                SearchSectionLabel("STATES", results.states.size)
                results.states.forEach { state ->
                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 20.dp)
                            .clip(RoundedCornerShape(18.dp))
                            .clickable { onSelectState(state) },
                        shape = RoundedCornerShape(18.dp),
                        color = WarmAlabaster,
                        border = BorderStroke(1.dp, SandBorder),
                        shadowElevation = 2.dp
                    ) {
                        Row(
                            modifier = Modifier.padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Image(
                                painter = painterResource(state.photoRes),
                                contentDescription = state.stateName,
                                contentScale = ContentScale.Crop,
                                modifier = Modifier
                                    .size(56.dp)
                                    .clip(RoundedCornerShape(14.dp))
                            )
                            Spacer(Modifier.width(12.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = state.stateName,
                                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                    color = RoyalPurple
                                )
                                Text(
                                    text = state.signatureStyle,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = InkSecondary
                                )
                                Spacer(Modifier.height(4.dp))
                                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                    GoldBadge(text = state.region.label.uppercase())
                                    GoldBadge(text = state.traditionsCount.uppercase())
                                }
                            }
                            Icon(
                                imageVector = Icons.Filled.Place,
                                contentDescription = null,
                                tint = AntiqueGold,
                                modifier = Modifier.size(22.dp)
                            )
                        }
                    }
                }
            }

            // Traditional Instruments
            if ((activeTab == SearchCategoryTab.ALL || activeTab == SearchCategoryTab.INSTRUMENTS) && results.instruments.isNotEmpty()) {
                SearchSectionLabel("TRADITIONAL INSTRUMENTS", results.instruments.size)
                results.instruments.forEach { instrument ->
                    val isPreviewing = previewingInstrumentId == instrument.id
                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 20.dp)
                            .clip(RoundedCornerShape(18.dp))
                            .clickable { onSelectInstrument(instrument) },
                        shape = RoundedCornerShape(18.dp),
                        color = WarmAlabaster,
                        border = BorderStroke(
                            if (isPreviewing) 1.3.dp else 1.dp,
                            if (isPreviewing) AntiqueGold else SandBorder
                        ),
                        shadowElevation = 2.dp
                    ) {
                        Row(
                            modifier = Modifier.padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(52.dp)
                                    .clip(RoundedCornerShape(14.dp))
                                    .background(
                                        Brush.linearGradient(listOf(RoyalPurple, instrument.accentColor))
                                    ),
                                contentAlignment = Alignment.Center
                            ) {
                                if (isPreviewing) {
                                    EqualizerBars(isPlaying = true, color = BrightGold, maxHeight = 20.dp)
                                } else {
                                    Icon(
                                        imageVector = Icons.Filled.MusicNote,
                                        contentDescription = null,
                                        tint = BrightGold,
                                        modifier = Modifier.size(24.dp)
                                    )
                                }
                            }
                            Spacer(Modifier.width(12.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = instrument.name,
                                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                    color = InkPrimary
                                )
                                Text(
                                    text = "${instrument.family.label} • ${instrument.originState}",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = InkSecondary,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                                Spacer(Modifier.height(4.dp))
                                GoldBadge(text = "INSTRUMENT")
                            }
                            Surface(
                                modifier = Modifier
                                    .clip(CircleShape)
                                    .clickable { onPreviewInstrument(instrument) },
                                shape = CircleShape,
                                color = if (isPreviewing) BrightGold else ChampagneGold,
                                border = BorderStroke(1.dp, AntiqueGold.copy(alpha = 0.6f))
                            ) {
                                Icon(
                                    imageVector = Icons.AutoMirrored.Filled.VolumeUp,
                                    contentDescription = "Hear sound",
                                    tint = RoyalPurple,
                                    modifier = Modifier
                                        .padding(9.dp)
                                        .size(18.dp)
                                )
                            }
                        }
                    }
                }
            }

            // Dances & Traditions
            if ((activeTab == SearchCategoryTab.ALL || activeTab == SearchCategoryTab.DANCES) && results.dances.isNotEmpty()) {
                SearchSectionLabel("FOLK DANCES & TRADITIONS", results.dances.size)
                results.dances.forEach { tradition ->
                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 20.dp)
                            .clip(RoundedCornerShape(18.dp))
                            .clickable { onSelectDance(tradition) },
                        shape = RoundedCornerShape(18.dp),
                        color = WarmAlabaster,
                        border = BorderStroke(1.dp, SandBorder),
                        shadowElevation = 2.dp
                    ) {
                        Row(
                            modifier = Modifier.padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Image(
                                painter = painterResource(tradition.artworkRes),
                                contentDescription = tradition.danceForm,
                                contentScale = ContentScale.Crop,
                                modifier = Modifier
                                    .size(56.dp)
                                    .clip(RoundedCornerShape(14.dp))
                            )
                            Spacer(Modifier.width(12.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = tradition.danceForm,
                                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                                    color = RoyalPurple,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                                Text(
                                    text = "${tradition.name} • ${tradition.state}",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = InkSecondary,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                                Spacer(Modifier.height(4.dp))
                                GoldBadge(text = "DANCE & TRADITION")
                            }
                            Icon(
                                imageVector = Icons.Filled.Celebration,
                                contentDescription = null,
                                tint = AntiqueGold,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun SearchSectionLabel(title: String, count: Int) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = title,
            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
            color = DeepGold
        )
        Text(
            text = "$count",
            style = MaterialTheme.typography.labelSmall,
            color = InkSecondary
        )
    }
}
