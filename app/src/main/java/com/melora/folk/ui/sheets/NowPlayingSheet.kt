package com.melora.folk.ui.sheets

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.PlaylistAdd
import androidx.compose.material.icons.filled.Repeat
import androidx.compose.material.icons.filled.Shuffle
import androidx.compose.material.icons.filled.SkipNext
import androidx.compose.material.icons.filled.SkipPrevious
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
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
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.melora.folk.model.FolkTrack
import com.melora.folk.model.UserPlaylist
import com.melora.folk.ui.components.GoldBadge
import com.melora.folk.ui.components.MandalaOrnament
import com.melora.folk.ui.components.formatDuration
import com.melora.folk.ui.theme.AntiqueGold
import com.melora.folk.ui.theme.BrightGold
import com.melora.folk.ui.theme.ChampagneGold
import com.melora.folk.ui.theme.DeepAubergine
import com.melora.folk.ui.theme.InkMutedOnDark
import com.melora.folk.ui.theme.InkOnDark
import com.melora.folk.ui.theme.InkPrimary
import com.melora.folk.ui.theme.InkSecondary
import com.melora.folk.ui.theme.RoyalPurple
import com.melora.folk.ui.theme.VelvetNight
import com.melora.folk.ui.theme.WarmAlabaster

@Composable
fun NowPlayingSheet(
    track: FolkTrack,
    isPlaying: Boolean,
    positionSec: Int,
    isFavorite: Boolean,
    shuffleEnabled: Boolean,
    repeatEnabled: Boolean,
    playlists: List<UserPlaylist>,
    onDismiss: () -> Unit,
    onTogglePlay: () -> Unit,
    onSeek: (Int) -> Unit,
    onPrev: () -> Unit,
    onNext: () -> Unit,
    onToggleFavorite: () -> Unit,
    onToggleShuffle: () -> Unit,
    onToggleRepeat: () -> Unit,
    onAddToPlaylist: (playlistId: String, trackId: String) -> Unit
) {
    var showPlaylistPicker by remember { mutableStateOf(false) }

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        listOf(VelvetNight, RoyalPurple, DeepAubergine, VelvetNight)
                    )
                )
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 24.dp, vertical = 20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Header
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    IconButton(onClick = onDismiss) {
                        Icon(
                            imageVector = Icons.Filled.KeyboardArrowDown,
                            contentDescription = "Collapse",
                            tint = InkOnDark,
                            modifier = Modifier.size(30.dp)
                        )
                    }
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            text = "NOW PLAYING",
                            style = MaterialTheme.typography.labelSmall.copy(letterSpacing = 1.6.sp),
                            color = BrightGold
                        )
                        Text(
                            text = "${track.region.label} India • ${track.state}",
                            style = MaterialTheme.typography.labelMedium,
                            color = InkMutedOnDark
                        )
                    }
                    IconButton(onClick = { showPlaylistPicker = true }) {
                        Icon(
                            imageVector = Icons.Filled.PlaylistAdd,
                            contentDescription = "Add to playlist",
                            tint = ChampagneGold,
                            modifier = Modifier.size(26.dp)
                        )
                    }
                }

                Spacer(Modifier.height(22.dp))

                // Realistic Live Performance Photo Stage with Mandala Aura
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(260.dp),
                    shape = RoundedCornerShape(26.dp),
                    color = VelvetNight,
                    border = BorderStroke(1.5.dp, BrightGold.copy(alpha = 0.72f)),
                    shadowElevation = 12.dp
                ) {
                    Box(modifier = Modifier.fillMaxSize()) {
                        Image(
                            painter = painterResource(track.artworkRes),
                            contentDescription = track.title,
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.fillMaxSize()
                        )
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(
                                    Brush.verticalGradient(
                                        listOf(
                                            VelvetNight.copy(alpha = 0.12f),
                                            VelvetNight.copy(alpha = 0.25f),
                                            VelvetNight.copy(alpha = 0.76f)
                                        )
                                    )
                                )
                        )
                        MandalaOrnament(
                            modifier = Modifier
                                .size(110.dp)
                                .align(Alignment.TopEnd)
                                .padding(10.dp),
                            color = BrightGold.copy(alpha = 0.38f),
                            petalCount = 12,
                            spinning = isPlaying
                        )
                        Row(
                            modifier = Modifier
                                .align(Alignment.TopStart)
                                .padding(12.dp),
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            GoldBadge(text = "LIVE PERFORMANCE", onDark = true)
                        }
                        Column(
                            modifier = Modifier
                                .align(Alignment.BottomStart)
                                .padding(14.dp)
                        ) {
                            Text(
                                text = "${track.tradition} • ${track.state}",
                                style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                                color = BrightGold
                            )
                            Text(
                                text = "44.1 kHz Live Acoustic Instrument Audio",
                                style = MaterialTheme.typography.labelSmall,
                                color = ChampagneGold.copy(alpha = 0.9f)
                            )
                        }
                    }
                }

                Spacer(Modifier.height(24.dp))

                // Track Title & Favorite
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = track.title,
                            style = MaterialTheme.typography.displayMedium.copy(fontSize = 26.sp),
                            color = InkOnDark
                        )
                        Spacer(Modifier.height(3.dp))
                        Text(
                            text = "${track.artist} • ${track.tradition}",
                            style = MaterialTheme.typography.bodyMedium,
                            color = InkMutedOnDark
                        )
                    }
                    IconButton(onClick = onToggleFavorite) {
                        Icon(
                            imageVector = if (isFavorite) Icons.Filled.Favorite else Icons.Outlined.FavoriteBorder,
                            contentDescription = "Favorite",
                            tint = if (isFavorite) BrightGold else ChampagneGold,
                            modifier = Modifier.size(28.dp)
                        )
                    }
                }

                Spacer(Modifier.height(12.dp))

                // Raga / Tala badges
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    GoldBadge(text = "RAGA: ${track.raga.name}", onDark = true)
                    GoldBadge(text = track.tala.label.uppercase(), onDark = true)
                }

                Spacer(Modifier.height(18.dp))

                // Progress Scrubber
                Slider(
                    value = positionSec.toFloat(),
                    onValueChange = { onSeek(it.toInt()) },
                    valueRange = 0f..track.durationSec.toFloat().coerceAtLeast(1f),
                    colors = SliderDefaults.colors(
                        thumbColor = BrightGold,
                        activeTrackColor = BrightGold,
                        inactiveTrackColor = InkMutedOnDark.copy(alpha = 0.3f)
                    ),
                    modifier = Modifier.fillMaxWidth()
                )
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = formatDuration(positionSec),
                        style = MaterialTheme.typography.labelSmall,
                        color = InkMutedOnDark
                    )
                    Text(
                        text = "${track.bpm} BPM",
                        style = MaterialTheme.typography.labelSmall,
                        color = BrightGold
                    )
                    Text(
                        text = formatDuration(track.durationSec),
                        style = MaterialTheme.typography.labelSmall,
                        color = InkMutedOnDark
                    )
                }

                Spacer(Modifier.height(16.dp))

                // Transport Controls
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(onClick = onToggleShuffle) {
                        Icon(
                            imageVector = Icons.Filled.Shuffle,
                            contentDescription = "Shuffle",
                            tint = if (shuffleEnabled) BrightGold else InkMutedOnDark.copy(alpha = 0.6f),
                            modifier = Modifier.size(22.dp)
                        )
                    }
                    IconButton(onClick = onPrev, modifier = Modifier.size(48.dp)) {
                        Icon(
                            imageVector = Icons.Filled.SkipPrevious,
                            contentDescription = "Previous",
                            tint = InkOnDark,
                            modifier = Modifier.size(34.dp)
                        )
                    }
                    Box(
                        modifier = Modifier
                            .size(72.dp)
                            .clip(CircleShape)
                            .background(Brush.linearGradient(listOf(BrightGold, AntiqueGold)))
                            .clickable(onClick = onTogglePlay),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = if (isPlaying) Icons.Filled.Pause else Icons.Filled.PlayArrow,
                            contentDescription = "Play or pause",
                            tint = VelvetNight,
                            modifier = Modifier.size(38.dp)
                        )
                    }
                    IconButton(onClick = onNext, modifier = Modifier.size(48.dp)) {
                        Icon(
                            imageVector = Icons.Filled.SkipNext,
                            contentDescription = "Next",
                            tint = InkOnDark,
                            modifier = Modifier.size(34.dp)
                        )
                    }
                    IconButton(onClick = onToggleRepeat) {
                        Icon(
                            imageVector = Icons.Filled.Repeat,
                            contentDescription = "Repeat",
                            tint = if (repeatEnabled) BrightGold else InkMutedOnDark.copy(alpha = 0.6f),
                            modifier = Modifier.size(22.dp)
                        )
                    }
                }

                Spacer(Modifier.height(22.dp))

                // Cultural Description & History Card
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    color = InkOnDark.copy(alpha = 0.08f),
                    border = BorderStroke(1.dp, BrightGold.copy(alpha = 0.28f))
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = "DESCRIPTION & HISTORY",
                            style = MaterialTheme.typography.labelSmall.copy(letterSpacing = 1.2.sp),
                            color = BrightGold
                        )
                        Spacer(Modifier.height(6.dp))
                        Text(
                            text = track.story,
                            style = MaterialTheme.typography.bodyMedium,
                            color = ChampagneGold
                        )
                        Spacer(Modifier.height(10.dp))
                        Text(
                            text = "Live Instruments: ${track.keyInstruments.joinToString(" • ")}",
                            style = MaterialTheme.typography.labelSmall,
                            color = InkMutedOnDark
                        )
                    }
                }
            }
        }
    }

    if (showPlaylistPicker) {
        AlertDialog(
            onDismissRequest = { showPlaylistPicker = false },
            containerColor = WarmAlabaster,
            title = {
                Text(
                    text = "Add to Collection",
                    style = MaterialTheme.typography.headlineMedium,
                    color = RoyalPurple
                )
            },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    if (playlists.isEmpty()) {
                        Text(
                            "Create a collection in the Library tab first.",
                            color = InkSecondary,
                            textAlign = TextAlign.Start
                        )
                    } else {
                        playlists.forEach { playlist ->
                            val alreadyIn = playlist.trackIds.contains(track.id)
                            Surface(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clip(RoundedCornerShape(14.dp))
                                    .clickable {
                                        onAddToPlaylist(playlist.id, track.id)
                                        showPlaylistPicker = false
                                    },
                                shape = RoundedCornerShape(14.dp),
                                color = if (alreadyIn) ChampagneGold else WarmAlabaster,
                                border = BorderStroke(1.dp, AntiqueGold.copy(alpha = 0.4f))
                            ) {
                                Row(
                                    modifier = Modifier.padding(12.dp),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = playlist.name,
                                        style = MaterialTheme.typography.titleSmall,
                                        color = InkPrimary
                                    )
                                    Text(
                                        text = if (alreadyIn) "Added" else "+ Add",
                                        style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                                        color = RoyalPurple
                                    )
                                }
                            }
                        }
                    }
                }
            },
            confirmButton = {
                TextButton(onClick = { showPlaylistPicker = false }) {
                    Text("Close", color = RoyalPurple)
                }
            }
        )
    }
}
