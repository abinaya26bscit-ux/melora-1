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
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.FormatQuote
import androidx.compose.material.icons.filled.MusicNote
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Quiz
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
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.melora.folk.R
import com.melora.folk.data.FolkRepository
import com.melora.folk.model.FolkTrack
import com.melora.folk.model.FolkTradition
import com.melora.folk.model.RegionFilter
import com.melora.folk.ui.components.FolkTrackCard
import com.melora.folk.ui.components.GoldBadge
import com.melora.folk.ui.components.MandalaOrnament
import com.melora.folk.ui.components.MeloraFilterChip
import com.melora.folk.ui.components.SectionHeader
import com.melora.folk.ui.theme.AntiqueGold
import com.melora.folk.ui.theme.BrightGold
import com.melora.folk.ui.theme.ChampagneGold
import com.melora.folk.ui.theme.CreamCanvas
import com.melora.folk.ui.theme.DeepAubergine
import com.melora.folk.ui.theme.InkMutedOnDark
import com.melora.folk.ui.theme.InkOnDark
import com.melora.folk.ui.theme.InkPrimary
import com.melora.folk.ui.theme.InkSecondary
import com.melora.folk.ui.theme.PlumAccent
import com.melora.folk.ui.theme.RoyalPurple
import com.melora.folk.ui.theme.SandBorder
import com.melora.folk.ui.theme.VelvetNight
import com.melora.folk.ui.theme.WarmAlabaster

@Composable
fun HomeScreen(
    currentTrackId: String?,
    isPlaying: Boolean,
    favoriteTrackIds: Set<String>,
    bestQuizScore: Int,
    onPlayTrack: (FolkTrack) -> Unit,
    onToggleFavorite: (String) -> Unit,
    onSelectTradition: (FolkTradition) -> Unit,
    onOpenExplore: () -> Unit,
    onOpenQuiz: () -> Unit,
    contentBottomPadding: PaddingValues
) {
    var selectedRegion by remember { mutableStateOf(RegionFilter.ALL) }
    val filteredTracks = remember(selectedRegion) {
        if (selectedRegion == RegionFilter.ALL) FolkRepository.tracks
        else FolkRepository.tracks.filter { it.region == selectedRegion }
    }
    val dailyQuote = FolkRepository.quotes.first()

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(CreamCanvas),
        contentPadding = PaddingValues(
            top = 12.dp,
            bottom = contentBottomPadding.calculateBottomPadding() + 20.dp
        ),
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        // Brand Header
        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = "MELORA",
                            style = MaterialTheme.typography.headlineLarge.copy(
                                letterSpacing = 2.4.sp,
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
                    Text(
                        text = "Echoes of Indian Folk Music & Culture",
                        style = MaterialTheme.typography.bodySmall,
                        color = InkSecondary
                    )
                }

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
                            contentDescription = "Cultural Quiz",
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

        // Featured Royal Purple & Gold Hero Card
        item {
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp)
                    .clip(RoundedCornerShape(26.dp))
                    .clickable { onPlayTrack(FolkRepository.tracks.first()) },
                shape = RoundedCornerShape(26.dp),
                color = VelvetNight,
                border = BorderStroke(1.2.dp, AntiqueGold.copy(alpha = 0.6f)),
                shadowElevation = 10.dp
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(216.dp)
                        .background(
                            Brush.linearGradient(
                                listOf(VelvetNight, RoyalPurple, DeepAubergine)
                            )
                        )
                ) {
                    MandalaOrnament(
                        modifier = Modifier
                            .size(190.dp)
                            .align(Alignment.TopEnd)
                            .offset(x = 52.dp, y = (-36).dp),
                        color = BrightGold.copy(alpha = 0.22f),
                        spinning = isPlaying
                    )

                    Row(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(20.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1.25f)) {
                            GoldBadge(text = "FEATURED SOUNDSCAPE", onDark = true)
                            Spacer(Modifier.height(10.dp))
                            Text(
                                text = "Rhythms of the Sacred Land",
                                style = MaterialTheme.typography.headlineMedium.copy(
                                    lineHeight = 25.sp
                                ),
                                color = InkOnDark
                            )
                            Spacer(Modifier.height(6.dp))
                            Text(
                                text = "Desert Maand, Bengal Baul & temple melodies woven in living sound.",
                                style = MaterialTheme.typography.bodySmall,
                                color = InkMutedOnDark,
                                maxLines = 2,
                                overflow = TextOverflow.Ellipsis
                            )
                            Spacer(Modifier.height(14.dp))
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
                                        text = "Listen Now",
                                        style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                                        color = VelvetNight
                                    )
                                }
                            }
                        }

                        Spacer(Modifier.width(12.dp))

                        Box(
                            modifier = Modifier
                                .size(116.dp)
                                .clip(RoundedCornerShape(22.dp))
                                .border(1.5.dp, BrightGold.copy(alpha = 0.7f), RoundedCornerShape(22.dp))
                        ) {
                            Image(
                                painter = painterResource(R.drawable.hero_folk_banner),
                                contentDescription = "Melora folk artwork",
                                contentScale = ContentScale.Crop,
                                modifier = Modifier.fillMaxSize()
                            )
                        }
                    }
                }
            }
        }

        // Quick Stats Strip
        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                QuickStatPill("10", "Folk Tracks", Modifier.weight(1f))
                QuickStatPill("8", "Traditions", Modifier.weight(1f))
                QuickStatPill("9", "Instruments", Modifier.weight(1f))
                QuickStatPill("8", "Festivals", Modifier.weight(1f))
            }
        }

        // Horizontal Regional Traditions Showcase
        item {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                SectionHeader(
                    title = "Regional Traditions",
                    subtitle = "Stories, lineages & living heritage",
                    actionLabel = "See All",
                    onAction = onOpenExplore,
                    modifier = Modifier.padding(horizontal = 20.dp)
                )

                LazyRow(
                    contentPadding = PaddingValues(horizontal = 20.dp),
                    horizontalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    items(FolkRepository.traditions.take(6), key = { it.id }) { tradition ->
                        TraditionSpotlightCard(
                            tradition = tradition,
                            onClick = { onSelectTradition(tradition) }
                        )
                    }
                }
            }
        }

        // Cultural Spotlight Quote
        item {
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp),
                shape = RoundedCornerShape(22.dp),
                color = WarmAlabaster,
                border = BorderStroke(1.dp, AntiqueGold.copy(alpha = 0.45f)),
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

        // Region Filters & Playable Folk Tracks
        item {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                SectionHeader(
                    title = "Curated Folk Tracks",
                    subtitle = "Synthesized live with regional ragas & talas",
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
                            onClick = { selectedRegion = region }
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

@Composable
private fun QuickStatPill(value: String, label: String, modifier: Modifier = Modifier) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(16.dp),
        color = WarmAlabaster,
        border = BorderStroke(1.dp, SandBorder)
    ) {
        Column(
            modifier = Modifier.padding(vertical = 10.dp, horizontal = 4.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = value,
                style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                color = RoyalPurple
            )
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = InkSecondary,
                maxLines = 1
            )
        }
    }
}

@Composable
private fun TraditionSpotlightCard(
    tradition: FolkTradition,
    onClick: () -> Unit
) {
    Surface(
        modifier = Modifier
            .width(172.dp)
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
                    .height(118.dp)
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
                                listOf(Color.Transparent, VelvetNight.copy(alpha = 0.72f))
                            )
                        )
                )
                GoldBadge(
                    text = tradition.region.label,
                    onDark = true,
                    modifier = Modifier
                        .align(Alignment.TopStart)
                        .padding(10.dp)
                )
                Row(
                    modifier = Modifier
                        .align(Alignment.BottomStart)
                        .padding(10.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Filled.MusicNote,
                        contentDescription = null,
                        tint = BrightGold,
                        modifier = Modifier.size(13.dp)
                    )
                    Spacer(Modifier.width(3.dp))
                    Text(
                        text = tradition.state,
                        style = MaterialTheme.typography.labelSmall,
                        color = InkOnDark
                    )
                }
            }
            Column(modifier = Modifier.padding(12.dp)) {
                Text(
                    text = tradition.name,
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                    color = InkPrimary,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(Modifier.height(3.dp))
                Text(
                    text = tradition.tagline,
                    style = MaterialTheme.typography.bodySmall,
                    color = InkSecondary,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                    lineHeight = 16.sp
                )
            }
        }
    }
}
