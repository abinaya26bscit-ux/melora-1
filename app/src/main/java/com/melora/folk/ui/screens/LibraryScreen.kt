package com.melora.folk.ui.screens

import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.LibraryMusic
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.melora.folk.data.FolkRepository
import com.melora.folk.model.FolkTrack
import com.melora.folk.model.UserPlaylist
import com.melora.folk.ui.components.FolkTrackCard
import com.melora.folk.ui.components.GoldBadge
import com.melora.folk.ui.components.SectionHeader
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
fun LibraryScreen(
    currentTrackId: String?,
    isPlaying: Boolean,
    favoriteTrackIds: Set<String>,
    bookmarkedTraditionIds: Set<String>,
    savedFestivalIds: Set<String>,
    playlists: List<UserPlaylist>,
    bestQuizScore: Int,
    onPlayTrack: (FolkTrack) -> Unit,
    onToggleFavorite: (String) -> Unit,
    onCreatePlaylist: (name: String, description: String) -> Unit,
    onDeletePlaylist: (String) -> Unit,
    onPlayPlaylist: (UserPlaylist) -> Unit,
    onOpenQuiz: () -> Unit,
    contentBottomPadding: PaddingValues
) {
    var showCreateDialog by remember { mutableStateOf(false) }
    val favoriteTracks = remember(favoriteTrackIds) {
        FolkRepository.tracks.filter { favoriteTrackIds.contains(it.id) }
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(CreamCanvas),
        contentPadding = PaddingValues(
            top = 14.dp,
            bottom = contentBottomPadding.calculateBottomPadding() + 20.dp
        ),
        verticalArrangement = Arrangement.spacedBy(18.dp)
    ) {
        item {
            Column(modifier = Modifier.padding(horizontal = 20.dp)) {
                Text(
                    text = "Your Library",
                    style = MaterialTheme.typography.displayMedium,
                    color = RoyalPurple
                )
                Spacer(Modifier.height(4.dp))
                Text(
                    text = "Saved melodies, custom playlists & cultural heritage progress.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = InkSecondary
                )
            }
        }

        // Heritage Summary Stats
        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                LibraryStatCard(favoriteTrackIds.size.toString(), "Favorites", Modifier.weight(1f))
                LibraryStatCard(bookmarkedTraditionIds.size.toString(), "Traditions", Modifier.weight(1f))
                LibraryStatCard(savedFestivalIds.size.toString(), "Festivals", Modifier.weight(1f))
            }
        }

        // Interactive Cultural Quiz Banner
        item {
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp)
                    .clip(RoundedCornerShape(22.dp))
                    .clickable(onClick = onOpenQuiz),
                shape = RoundedCornerShape(22.dp),
                color = VelvetNight,
                border = BorderStroke(1.2.dp, BrightGold.copy(alpha = 0.65f)),
                shadowElevation = 6.dp
            ) {
                Row(
                    modifier = Modifier
                        .background(Brush.horizontalGradient(listOf(VelvetNight, RoyalPurple, PlumAccent)))
                        .padding(18.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(50.dp)
                            .clip(CircleShape)
                            .background(BrightGold),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Quiz,
                            contentDescription = null,
                            tint = VelvetNight,
                            modifier = Modifier.size(26.dp)
                        )
                    }
                    Spacer(Modifier.width(14.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        GoldBadge(text = "DAILY CHALLENGE", onDark = true)
                        Spacer(Modifier.height(4.dp))
                        Text(
                            text = "Indian Folk Heritage Quiz",
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                            color = InkOnDark
                        )
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Filled.Star,
                                contentDescription = null,
                                tint = BrightGold,
                                modifier = Modifier.size(14.dp)
                            )
                            Spacer(Modifier.width(4.dp))
                            Text(
                                text = "Best Score: $bestQuizScore / ${FolkRepository.quizQuestions.size}",
                                style = MaterialTheme.typography.bodySmall,
                                color = ChampagneGold
                            )
                        }
                    }
                }
            }
        }

        // Custom Playlists
        item {
            SectionHeader(
                title = "Collections",
                subtitle = "Curate your personal folk listening journeys",
                actionLabel = "+ New",
                onAction = { showCreateDialog = true },
                modifier = Modifier.padding(horizontal = 20.dp)
            )
        }

        items(playlists, key = { it.id }) { playlist ->
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp)
                    .clip(RoundedCornerShape(18.dp))
                    .clickable { onPlayPlaylist(playlist) },
                shape = RoundedCornerShape(18.dp),
                color = WarmAlabaster,
                border = BorderStroke(1.dp, SandBorder),
                shadowElevation = 2.dp
            ) {
                Row(
                    modifier = Modifier.padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(48.dp)
                            .clip(RoundedCornerShape(14.dp))
                            .background(RoyalPurple),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Filled.LibraryMusic,
                            contentDescription = null,
                            tint = BrightGold,
                            modifier = Modifier.size(24.dp)
                        )
                    }
                    Spacer(Modifier.width(12.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = playlist.name,
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                            color = InkPrimary
                        )
                        Text(
                            text = "${playlist.trackIds.size} tracks • ${playlist.description.ifBlank { "Custom collection" }}",
                            style = MaterialTheme.typography.bodySmall,
                            color = InkSecondary,
                            maxLines = 1
                        )
                    }
                    IconButton(onClick = { onDeletePlaylist(playlist.id) }) {
                        Icon(
                            imageVector = Icons.Filled.DeleteOutline,
                            contentDescription = "Delete playlist",
                            tint = InkSecondary.copy(alpha = 0.7f)
                        )
                    }
                    Box(
                        modifier = Modifier
                            .size(34.dp)
                            .clip(CircleShape)
                            .background(ChampagneGold),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Filled.PlayArrow,
                            contentDescription = "Play collection",
                            tint = RoyalPurple,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }
            }
        }

        // Favorite Tracks
        item {
            SectionHeader(
                title = "Favorite Tracks",
                subtitle = "Heart any song across MELORA to save it here",
                modifier = Modifier.padding(horizontal = 20.dp)
            )
        }

        if (favoriteTracks.isEmpty()) {
            item {
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp),
                    shape = RoundedCornerShape(18.dp),
                    color = WarmAlabaster,
                    border = BorderStroke(1.dp, SandBorder)
                ) {
                    Column(
                        modifier = Modifier.padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Favorite,
                            contentDescription = null,
                            tint = AntiqueGold,
                            modifier = Modifier.size(28.dp)
                        )
                        Spacer(Modifier.height(6.dp))
                        Text(
                            text = "No favorites saved yet",
                            style = MaterialTheme.typography.titleSmall,
                            color = RoyalPurple
                        )
                        Text(
                            text = "Tap the heart icon on any folk track to build your sanctuary.",
                            style = MaterialTheme.typography.bodySmall,
                            color = InkSecondary
                        )
                    }
                }
            }
        } else {
            items(favoriteTracks, key = { it.id }) { track ->
                FolkTrackCard(
                    track = track,
                    isActive = currentTrackId == track.id,
                    isPlaying = currentTrackId == track.id && isPlaying,
                    isFavorite = true,
                    onPlayClick = { onPlayTrack(track) },
                    onFavoriteClick = { onToggleFavorite(track.id) },
                    modifier = Modifier.padding(horizontal = 20.dp)
                )
            }
        }
    }

    if (showCreateDialog) {
        CreatePlaylistDialog(
            onDismiss = { showCreateDialog = false },
            onCreate = { name, desc ->
                onCreatePlaylist(name, desc)
                showCreateDialog = false
            }
        )
    }
}

@Composable
private fun LibraryStatCard(value: String, label: String, modifier: Modifier = Modifier) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(18.dp),
        color = WarmAlabaster,
        border = BorderStroke(1.dp, AntiqueGold.copy(alpha = 0.4f))
    ) {
        Column(
            modifier = Modifier.padding(vertical = 14.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = value,
                style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Bold),
                color = RoyalPurple
            )
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = DeepGold
            )
        }
    }
}

@Composable
private fun CreatePlaylistDialog(
    onDismiss: () -> Unit,
    onCreate: (name: String, description: String) -> Unit
) {
    var name by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }

    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = WarmAlabaster,
        title = {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Filled.Add, contentDescription = null, tint = AntiqueGold)
                Spacer(Modifier.width(6.dp))
                Text(
                    "New Collection",
                    style = MaterialTheme.typography.headlineMedium,
                    color = RoyalPurple
                )
            }
        },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                OutlinedTextField(
                    value = name,
                    onValueChange = { name = it },
                    label = { Text("Collection Name") },
                    placeholder = { Text("e.g., Monsoon Nights") },
                    singleLine = true,
                    shape = RoundedCornerShape(14.dp)
                )
                OutlinedTextField(
                    value = description,
                    onValueChange = { description = it },
                    label = { Text("Short Note") },
                    placeholder = { Text("Mood, state, or occasion") },
                    singleLine = true,
                    shape = RoundedCornerShape(14.dp)
                )
            }
        },
        confirmButton = {
            Button(
                onClick = { if (name.isNotBlank()) onCreate(name.trim(), description.trim()) },
                enabled = name.isNotBlank(),
                colors = ButtonDefaults.buttonColors(
                    containerColor = RoyalPurple,
                    contentColor = ChampagneGold
                ),
                shape = RoundedCornerShape(50)
            ) {
                Text("Create")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancel", color = InkSecondary)
            }
        }
    )
}
