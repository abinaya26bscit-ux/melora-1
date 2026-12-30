package com.melora.folk.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.outlined.BookmarkBorder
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.melora.folk.data.FolkRepository
import com.melora.folk.model.FolkInstrument
import com.melora.folk.model.FolkTrack
import com.melora.folk.model.FolkTradition
import com.melora.folk.model.RegionFilter
import com.melora.folk.ui.components.GoldBadge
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
import com.melora.folk.ui.theme.InkOnDark
import com.melora.folk.ui.theme.InkPrimary
import com.melora.folk.ui.theme.InkSecondary
import com.melora.folk.ui.theme.PlumAccent
import com.melora.folk.ui.theme.RoyalPurple
import com.melora.folk.ui.theme.SandBorder
import com.melora.folk.ui.theme.VelvetNight
import com.melora.folk.ui.theme.WarmAlabaster

@Composable
fun ExploreScreen(
    bookmarkedTraditions: Set<String>,
    currentTrackId: String?,
    isPlaying: Boolean,
    favoriteTrackIds: Set<String>,
    previewingInstrumentId: String?,
    onToggleBookmarkTradition: (String) -> Unit,
    onSelectTradition: (FolkTradition) -> Unit,
    onPlayTrack: (FolkTrack) -> Unit,
    onToggleFavorite: (String) -> Unit,
    onSelectInstrument: (FolkInstrument) -> Unit,
    onPreviewInstrument: (FolkInstrument) -> Unit,
    contentBottomPadding: PaddingValues
) {
    var query by remember { mutableStateOf("") }
    var selectedRegion by remember { mutableStateOf(RegionFilter.ALL) }
    val searchResults = remember(query) { performMeloraSearch(query) }
    val isSearching = query.isNotBlank()

    val filteredTraditions = remember(query, selectedRegion) {
        FolkRepository.traditions.filter { item ->
            val matchesRegion = selectedRegion == RegionFilter.ALL || item.region == selectedRegion
            val q = query.trim().lowercase()
            val matchesQuery = q.isEmpty() ||
                item.name.lowercase().contains(q) ||
                item.state.lowercase().contains(q) ||
                item.description.lowercase().contains(q) ||
                item.instruments.any { it.lowercase().contains(q) } ||
                item.danceForm.lowercase().contains(q)
            matchesRegion && matchesQuery
        }
    }

    val regionCounts = remember {
        RegionFilter.entries.associateWith { reg ->
            if (reg == RegionFilter.ALL) FolkRepository.traditions.size
            else FolkRepository.traditions.count { it.region == reg }
        }
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(CreamCanvas),
        contentPadding = PaddingValues(
            top = 14.dp,
            bottom = contentBottomPadding.calculateBottomPadding() + 20.dp
        ),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Column(modifier = Modifier.padding(horizontal = 20.dp)) {
                Text(
                    text = "Explore Heritage",
                    style = MaterialTheme.typography.displayMedium,
                    color = RoyalPurple
                )
                Spacer(Modifier.height(4.dp))
                Text(
                    text = "Travel through India’s living folk traditions by region, state, or instrument.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = InkSecondary
                )
            }
        }

        // Modern Search Bar (Songs, States, Instruments, Dances, Artists)
        item {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                MeloraSearchBar(
                    query = query,
                    onQueryChange = { query = it },
                    modifier = Modifier.padding(horizontal = 20.dp)
                )
                if (!isSearching) {
                    SearchQuickSuggestions(onPickSuggestion = { query = it })
                }
            }
        }

        if (isSearching) {
            item {
                MeloraSearchResultsPanel(
                    query = query,
                    results = searchResults,
                    currentTrackId = currentTrackId,
                    isPlaying = isPlaying,
                    favoriteTrackIds = favoriteTrackIds,
                    previewingInstrumentId = previewingInstrumentId,
                    onClearSearch = { query = "" },
                    onPlayTrack = onPlayTrack,
                    onToggleFavorite = onToggleFavorite,
                    onSelectState = { state ->
                        query = ""
                        selectedRegion = state.region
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
        // Cultural Atlas Region Cards Grid
        item {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                SectionHeader(
                    title = "Cultural Atlas",
                    subtitle = "Tap a region to filter heritage lineages",
                    modifier = Modifier.padding(horizontal = 20.dp)
                )
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 20.dp),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    items(RegionFilter.entries.filter { it != RegionFilter.ALL }) { region ->
                        val isSelected = selectedRegion == region
                        Surface(
                            modifier = Modifier
                                .width(114.dp)
                                .clip(RoundedCornerShape(18.dp))
                                .clickable {
                                    selectedRegion = if (isSelected) RegionFilter.ALL else region
                                },
                            shape = RoundedCornerShape(18.dp),
                            color = if (isSelected) RoyalPurple else WarmAlabaster,
                            border = BorderStroke(
                                1.2.dp,
                                if (isSelected) BrightGold else SandBorder
                            ),
                            shadowElevation = if (isSelected) 5.dp else 1.dp
                        ) {
                            Column(modifier = Modifier.padding(12.dp)) {
                                Box(
                                    modifier = Modifier
                                        .size(28.dp)
                                        .clip(CircleShape)
                                        .background(if (isSelected) BrightGold else ChampagneGold),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        text = (regionCounts[region] ?: 0).toString(),
                                        style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                                        color = RoyalPurple
                                    )
                                }
                                Spacer(Modifier.height(8.dp))
                                Text(
                                    text = region.label,
                                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                                    color = if (isSelected) InkOnDark else InkPrimary
                                )
                                Text(
                                    text = "India",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = if (isSelected) BrightGold else InkSecondary
                                )
                            }
                        }
                    }
                }
            }
        }

        // Region Filter Chips
        item {
            LazyRow(
                contentPadding = PaddingValues(horizontal = 20.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(RegionFilter.entries) { region ->
                    MeloraFilterChip(
                        label = region.label,
                        selected = selectedRegion == region,
                        onClick = { selectedRegion = region }
                    )
                }
            }
        }

        if (filteredTraditions.isEmpty()) {
            item {
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp),
                    shape = RoundedCornerShape(20.dp),
                    color = WarmAlabaster,
                    border = BorderStroke(1.dp, SandBorder)
                ) {
                    Column(
                        modifier = Modifier.padding(28.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = "No matching traditions found",
                            style = MaterialTheme.typography.titleMedium,
                            color = RoyalPurple
                        )
                        Spacer(Modifier.height(6.dp))
                        Text(
                            text = "Try clearing your search or selecting 'All India'.",
                            style = MaterialTheme.typography.bodySmall,
                            color = InkSecondary
                        )
                    }
                }
            }
        } else {
            items(filteredTraditions, key = { it.id }) { tradition ->
                TraditionListCard(
                    tradition = tradition,
                    isBookmarked = bookmarkedTraditions.contains(tradition.id),
                    onBookmark = { onToggleBookmarkTradition(tradition.id) },
                    onClick = { onSelectTradition(tradition) },
                    modifier = Modifier.padding(horizontal = 20.dp)
                )
            }
        }
        }
    }
}

@Composable
private fun TraditionListCard(
    tradition: FolkTradition,
    isBookmarked: Boolean,
    onBookmark: () -> Unit,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(22.dp))
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(22.dp),
        color = WarmAlabaster,
        border = BorderStroke(1.dp, SandBorder),
        shadowElevation = 3.dp
    ) {
        Column {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(140.dp)
            ) {
                Image(
                    painter = painterResource(tradition.artworkRes),
                    contentDescription = tradition.name,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.verticalGradient(
                                listOf(Color.Transparent, VelvetNight.copy(alpha = 0.78f))
                            )
                        )
                )
                Row(
                    modifier = Modifier
                        .align(Alignment.TopStart)
                        .padding(12.dp),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    GoldBadge(text = tradition.state, onDark = true)
                    GoldBadge(text = tradition.era.substringBefore(" "), onDark = true)
                }
                IconButton(
                    onClick = onBookmark,
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(8.dp)
                        .size(36.dp)
                        .clip(CircleShape)
                        .background(VelvetNight.copy(alpha = 0.55f))
                ) {
                    Icon(
                        imageVector = if (isBookmarked) Icons.Filled.Bookmark else Icons.Outlined.BookmarkBorder,
                        contentDescription = "Bookmark tradition",
                        tint = if (isBookmarked) BrightGold else InkOnDark,
                        modifier = Modifier.size(19.dp)
                    )
                }
                Column(
                    modifier = Modifier
                        .align(Alignment.BottomStart)
                        .padding(14.dp)
                ) {
                    Text(
                        text = tradition.name,
                        style = MaterialTheme.typography.headlineMedium,
                        color = InkOnDark
                    )
                    Text(
                        text = tradition.tagline,
                        style = MaterialTheme.typography.bodySmall,
                        color = ChampagneGold
                    )
                }
            }

            Column(modifier = Modifier.padding(14.dp)) {
                Text(
                    text = tradition.description,
                    style = MaterialTheme.typography.bodyMedium,
                    color = InkSecondary,
                    maxLines = 3,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(Modifier.height(10.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Instruments: ${tradition.instruments.take(3).joinToString(", ")}",
                        style = MaterialTheme.typography.labelSmall,
                        color = DeepGold,
                        modifier = Modifier.weight(1f),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Spacer(Modifier.width(8.dp))
                    Text(
                        text = "Explore →",
                        style = MaterialTheme.typography.labelLarge,
                        color = PlumAccent
                    )
                }
            }
        }
    }
}
