package com.melora.folk.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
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
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.GraphicEq
import androidx.compose.material.icons.filled.HistoryEdu
import androidx.compose.material.icons.filled.MusicNote
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.melora.folk.R
import com.melora.folk.data.FolkRepository
import com.melora.folk.model.FolkTrack
import com.melora.folk.model.TamilNaduGenreInfo
import com.melora.folk.model.TamilNaduStyleFilter
import com.melora.folk.ui.components.EqualizerBars
import com.melora.folk.ui.components.FolkTrackCard
import com.melora.folk.ui.components.GoldBadge
import com.melora.folk.ui.components.MandalaOrnament
import com.melora.folk.ui.components.MeloraFilterChip
import com.melora.folk.ui.components.SectionHeader
import com.melora.folk.ui.theme.AntiqueGold
import com.melora.folk.ui.theme.BrightGold
import com.melora.folk.ui.theme.ChampagneGold
import com.melora.folk.ui.theme.CreamCanvas
import com.melora.folk.ui.theme.DeepGold
import com.melora.folk.ui.theme.InkOnDark
import com.melora.folk.ui.theme.InkPrimary
import com.melora.folk.ui.theme.InkSecondary
import com.melora.folk.ui.theme.RoyalPurple
import com.melora.folk.ui.theme.SandBorder
import com.melora.folk.ui.theme.VelvetNight
import com.melora.folk.ui.theme.WarmAlabaster

@Composable
fun TamilNaduScreen(
    currentTrackId: String?,
    isPlaying: Boolean,
    favoriteTrackIds: Set<String>,
    onPlayTrack: (FolkTrack) -> Unit,
    onToggleFavorite: (String) -> Unit,
    onOpenTamilNaduInstruments: () -> Unit,
    onBack: () -> Unit,
    contentBottomPadding: PaddingValues
) {
    var selectedStyle by remember { mutableStateOf(TamilNaduStyleFilter.ALL) }

    val filteredGenres = remember(selectedStyle) {
        if (selectedStyle == TamilNaduStyleFilter.ALL) FolkRepository.tamilNaduGenres
        else FolkRepository.tamilNaduGenres.filter { it.style == selectedStyle }
    }
    val filteredTracks = remember(selectedStyle) {
        FolkRepository.tamilNaduTracks(selectedStyle)
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(CreamCanvas),
        contentPadding = PaddingValues(
            top = 10.dp,
            bottom = contentBottomPadding.calculateBottomPadding() + 26.dp
        ),
        verticalArrangement = Arrangement.spacedBy(18.dp)
    ) {
        // Top Header with Back Navigation
        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = onBack) {
                    Box(
                        modifier = Modifier
                            .size(38.dp)
                            .clip(CircleShape)
                            .background(WarmAlabaster),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back",
                            tint = RoyalPurple,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }
                Spacer(Modifier.width(6.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Tamil Nadu Folk Music",
                        style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Bold),
                        color = RoyalPurple
                    )
                    Text(
                        text = "தமிழ்நாட்டு கிராமிய இசை • Live Acoustic Heritage",
                        style = MaterialTheme.typography.bodySmall,
                        color = InkSecondary,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
        }

        // Dramatic Hero Card with Real Villupattu Performance Photo
        item {
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp)
                    .clip(RoundedCornerShape(26.dp))
                    .clickable {
                        FolkRepository.trackById("tr_tn_villupattu")?.let(onPlayTrack)
                    },
                shape = RoundedCornerShape(26.dp),
                color = VelvetNight,
                border = BorderStroke(1.3.dp, BrightGold.copy(alpha = 0.65f)),
                shadowElevation = 10.dp
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(228.dp)
                ) {
                    Image(
                        painter = painterResource(R.drawable.photo_tn_villupattu),
                        contentDescription = "Live Tamil Nadu Villupattu performance",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize()
                    )
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(
                                Brush.verticalGradient(
                                    listOf(
                                        VelvetNight.copy(alpha = 0.25f),
                                        VelvetNight.copy(alpha = 0.60f),
                                        VelvetNight.copy(alpha = 0.94f)
                                    )
                                )
                            )
                    )
                    MandalaOrnament(
                        modifier = Modifier
                            .size(150.dp)
                            .align(Alignment.TopEnd)
                            .offset(x = 40.dp, y = (-32).dp),
                        color = BrightGold.copy(alpha = 0.24f),
                        spinning = isPlaying
                    )
                    Row(
                        modifier = Modifier
                            .align(Alignment.TopStart)
                            .padding(16.dp),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        GoldBadge(text = "SANGAM HERITAGE", onDark = true)
                        Surface(
                            shape = RoundedCornerShape(50),
                            color = RoyalPurple.copy(alpha = 0.8f),
                            border = BorderStroke(0.8.dp, BrightGold.copy(alpha = 0.55f))
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 9.dp, vertical = 4.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.GraphicEq,
                                    contentDescription = null,
                                    tint = BrightGold,
                                    modifier = Modifier.size(12.dp)
                                )
                                Spacer(Modifier.width(4.dp))
                                Text(
                                    text = "LIVE AUDIO ENGINE",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = InkOnDark
                                )
                            }
                        }
                    }

                    Column(
                        modifier = Modifier
                            .align(Alignment.BottomStart)
                            .padding(18.dp)
                    ) {
                        Text(
                            text = "Parai, Villupattu, Gaana\n& Timeless Folk Songs",
                            style = MaterialTheme.typography.headlineLarge.copy(
                                fontSize = 22.sp,
                                lineHeight = 28.sp
                            ),
                            color = InkOnDark
                        )
                        Spacer(Modifier.height(5.dp))
                        Text(
                            text = "Authentic 44.1 kHz live-modeled drums, Karplus-Strong bowstrings, brass bells, harmonium & double-reed Nadaswaram.",
                            style = MaterialTheme.typography.bodySmall,
                            color = ChampagneGold.copy(alpha = 0.92f),
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
            }
        }

        // Shortcut Card to Separate Tamil Nadu Instruments Page
        item {
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp)
                    .clip(RoundedCornerShape(20.dp))
                    .clickable(onClick = onOpenTamilNaduInstruments),
                shape = RoundedCornerShape(20.dp),
                color = RoyalPurple,
                border = BorderStroke(1.2.dp, BrightGold.copy(alpha = 0.65f)),
                shadowElevation = 4.dp
            ) {
                Row(
                    modifier = Modifier.padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Image(
                        painter = painterResource(R.drawable.photo_inst_thavil),
                        contentDescription = "Tamil Nadu instruments",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .size(54.dp)
                            .clip(RoundedCornerShape(14.dp))
                    )
                    Spacer(Modifier.width(12.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Tamil Nadu Instrument Gallery",
                            style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                            color = InkOnDark
                        )
                        Text(
                            text = "Parai • Thavil • Nadaswaram • Urumi • Thappu",
                            style = MaterialTheme.typography.labelSmall,
                            color = ChampagneGold
                        )
                    }
                    Surface(
                        shape = RoundedCornerShape(50),
                        color = BrightGold
                    ) {
                        Text(
                            text = "Open →",
                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                            color = VelvetNight,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                        )
                    }
                }
            }
        }

        // Style Filter Chips
        item {
            LazyRow(
                contentPadding = PaddingValues(horizontal = 20.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(TamilNaduStyleFilter.entries) { filter ->
                    MeloraFilterChip(
                        label = filter.label,
                        selected = selectedStyle == filter,
                        onClick = { selectedStyle = filter }
                    )
                }
            }
        }

        // Playable Tamil Nadu Folk Songs
        item {
            SectionHeader(
                title = "Playable Folk Songs",
                subtitle = "Tap any song to hear realistic live-modeled audio & view full performance photos",
                modifier = Modifier.padding(horizontal = 20.dp)
            )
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

        // Rich Description, History & Instrument Cards for Each Tradition
        item {
            SectionHeader(
                title = "Traditions, Description & History",
                subtitle = "Explore the roots behind each Tamil Nadu folk art form",
                modifier = Modifier.padding(horizontal = 20.dp)
            )
        }

        items(filteredGenres, key = { it.id }) { genre ->
            val matchingTrack = remember(genre.style) {
                FolkRepository.tamilNaduTracks(genre.style).firstOrNull()
            }
            val isThisActive = matchingTrack != null && currentTrackId == matchingTrack.id
            TamilNaduGenreDetailCard(
                genre = genre,
                isActive = isThisActive,
                isPlaying = isThisActive && isPlaying,
                onPlaySample = {
                    matchingTrack?.let(onPlayTrack)
                },
                modifier = Modifier.padding(horizontal = 20.dp)
            )
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun TamilNaduGenreDetailCard(
    genre: TamilNaduGenreInfo,
    isActive: Boolean,
    isPlaying: Boolean,
    onPlaySample: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        color = WarmAlabaster,
        border = BorderStroke(
            width = if (isActive) 1.5.dp else 1.dp,
            color = if (isActive) AntiqueGold else SandBorder
        ),
        shadowElevation = if (isActive) 6.dp else 3.dp
    ) {
        Column {
            // Full-bleed realistic photo header
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(178.dp)
            ) {
                Image(
                    painter = painterResource(genre.photoRes),
                    contentDescription = genre.title,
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
                                    VelvetNight.copy(alpha = 0.38f),
                                    VelvetNight.copy(alpha = 0.90f)
                                )
                            )
                        )
                )
                GoldBadge(
                    text = genre.era.uppercase(),
                    onDark = true,
                    modifier = Modifier
                        .align(Alignment.TopStart)
                        .padding(12.dp)
                )
                Column(
                    modifier = Modifier
                        .align(Alignment.BottomStart)
                        .padding(14.dp)
                ) {
                    Text(
                        text = genre.title,
                        style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Bold),
                        color = InkOnDark
                    )
                    Text(
                        text = genre.tamilSubtitle,
                        style = MaterialTheme.typography.labelMedium,
                        color = BrightGold
                    )
                }
            }

            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // Play live button
                Button(
                    onClick = onPlaySample,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (isActive && isPlaying) AntiqueGold else RoyalPurple,
                        contentColor = if (isActive && isPlaying) VelvetNight else BrightGold
                    ),
                    shape = RoundedCornerShape(50),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    if (isActive && isPlaying) {
                        EqualizerBars(isPlaying = true, color = VelvetNight, maxHeight = 16.dp)
                        Spacer(Modifier.width(8.dp))
                        Icon(Icons.Filled.Pause, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(6.dp))
                        Text("Playing Live ${genre.style.label} Audio…", fontWeight = FontWeight.Bold)
                    } else {
                        Icon(Icons.Filled.PlayArrow, contentDescription = null, modifier = Modifier.size(19.dp))
                        Spacer(Modifier.width(6.dp))
                        Text("Play Live ${genre.style.label} Performance", fontWeight = FontWeight.Bold)
                    }
                }

                // Description
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Filled.MusicNote,
                            contentDescription = null,
                            tint = AntiqueGold,
                            modifier = Modifier.size(15.dp)
                        )
                        Spacer(Modifier.width(5.dp))
                        Text(
                            text = "DESCRIPTION",
                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                            color = DeepGold
                        )
                    }
                    Text(
                        text = genre.description,
                        style = MaterialTheme.typography.bodyMedium,
                        color = InkPrimary
                    )
                }

                // History callout
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = ChampagneGold.copy(alpha = 0.55f),
                    border = BorderStroke(0.8.dp, AntiqueGold.copy(alpha = 0.4f))
                ) {
                    Column(
                        modifier = Modifier.padding(12.dp),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Filled.HistoryEdu,
                                contentDescription = null,
                                tint = RoyalPurple,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(Modifier.width(5.dp))
                            Text(
                                text = "HISTORY & LINEAGE",
                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                color = RoyalPurple
                            )
                        }
                        Text(
                            text = genre.history,
                            style = MaterialTheme.typography.bodySmall,
                            color = InkPrimary,
                            lineHeight = 18.sp
                        )
                    }
                }

                // Cultural Highlight
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.Top
                ) {
                    Icon(
                        imageVector = Icons.Filled.AutoAwesome,
                        contentDescription = null,
                        tint = AntiqueGold,
                        modifier = Modifier
                            .padding(top = 2.dp)
                            .size(15.dp)
                    )
                    Spacer(Modifier.width(6.dp))
                    Text(
                        text = genre.culturalHighlight,
                        style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Medium),
                        color = InkSecondary
                    )
                }

                // Signature Instruments
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text(
                        text = "SIGNATURE INSTRUMENTS",
                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                        color = DeepGold
                    )
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        genre.instruments.forEach { instName ->
                            GoldBadge(text = instName)
                        }
                    }
                }
            }
        }
    }
}
