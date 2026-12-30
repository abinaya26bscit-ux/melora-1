package com.melora.folk.ui.sheets

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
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
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.melora.folk.data.FolkRepository
import com.melora.folk.model.FolkInstrument
import com.melora.folk.model.FolkTrack
import com.melora.folk.model.FolkTradition
import com.melora.folk.ui.components.EqualizerBars
import com.melora.folk.ui.components.GoldBadge
import com.melora.folk.ui.theme.AntiqueGold
import com.melora.folk.ui.theme.BrightGold
import com.melora.folk.ui.theme.ChampagneGold
import com.melora.folk.ui.theme.CreamCanvas
import com.melora.folk.ui.theme.DeepGold
import com.melora.folk.ui.theme.ForestSage
import com.melora.folk.ui.theme.InkOnDark
import com.melora.folk.ui.theme.InkPrimary
import com.melora.folk.ui.theme.InkSecondary
import com.melora.folk.ui.theme.RoyalPurple
import com.melora.folk.ui.theme.SandBorder
import com.melora.folk.ui.theme.TerracottaRose
import com.melora.folk.ui.theme.VelvetNight
import com.melora.folk.ui.theme.WarmAlabaster

@Composable
fun TraditionDetailDialog(
    tradition: FolkTradition,
    isBookmarked: Boolean,
    onToggleBookmark: () -> Unit,
    onPlayTrack: (FolkTrack) -> Unit,
    onDismiss: () -> Unit
) {
    val relatedTracks = remember(tradition.id) {
        FolkRepository.tracksForTradition(tradition)
    }

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 28.dp),
            shape = RoundedCornerShape(26.dp),
            color = CreamCanvas,
            border = BorderStroke(1.dp, AntiqueGold.copy(alpha = 0.55f)),
            shadowElevation = 12.dp
        ) {
            Column(modifier = Modifier.verticalScroll(rememberScrollState())) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(200.dp)
                ) {
                    Image(
                        painter = painterResource(tradition.artworkRes),
                        contentDescription = tradition.name,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxWidth().height(200.dp)
                    )
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(200.dp)
                            .background(
                                Brush.verticalGradient(
                                    listOf(VelvetNight.copy(alpha = 0.25f), VelvetNight.copy(alpha = 0.85f))
                                )
                            )
                    )
                    IconButton(
                        onClick = onDismiss,
                        modifier = Modifier
                            .align(Alignment.TopEnd)
                            .padding(10.dp)
                            .size(36.dp)
                            .clip(CircleShape)
                            .background(VelvetNight.copy(alpha = 0.6f))
                    ) {
                        Icon(Icons.Filled.Close, contentDescription = "Close", tint = InkOnDark)
                    }
                    IconButton(
                        onClick = onToggleBookmark,
                        modifier = Modifier
                            .align(Alignment.TopStart)
                            .padding(10.dp)
                            .size(36.dp)
                            .clip(CircleShape)
                            .background(VelvetNight.copy(alpha = 0.6f))
                    ) {
                        Icon(
                            imageVector = if (isBookmarked) Icons.Filled.Bookmark else Icons.Outlined.BookmarkBorder,
                            contentDescription = "Save tradition",
                            tint = if (isBookmarked) BrightGold else InkOnDark
                        )
                    }
                    Column(
                        modifier = Modifier
                            .align(Alignment.BottomStart)
                            .padding(16.dp)
                    ) {
                        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            GoldBadge(text = tradition.state, onDark = true)
                            GoldBadge(text = tradition.era, onDark = true)
                        }
                        Spacer(Modifier.height(6.dp))
                        Text(
                            text = tradition.name,
                            style = MaterialTheme.typography.headlineLarge,
                            color = InkOnDark
                        )
                        Text(
                            text = tradition.tagline,
                            style = MaterialTheme.typography.bodySmall,
                            color = ChampagneGold
                        )
                    }
                }

                Column(
                    modifier = Modifier.padding(18.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text(
                        text = tradition.description,
                        style = MaterialTheme.typography.bodyLarge,
                        color = InkPrimary
                    )

                    InfoBlock(label = "HISTORICAL ROOTS", content = tradition.history)
                    InfoBlock(label = "KEY INSTRUMENTS", content = tradition.instruments.joinToString(" • "))
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        InfoBlock(label = "SEASON", content = tradition.season, modifier = Modifier.weight(1f))
                        InfoBlock(label = "DANCE FORM", content = tradition.danceForm, modifier = Modifier.weight(1f))
                    }
                    InfoBlock(label = "CULTURAL ROLE", content = tradition.culturalRole)

                    if (relatedTracks.isNotEmpty()) {
                        Text(
                            text = "LISTEN TO RELATED TRACKS",
                            style = MaterialTheme.typography.labelSmall,
                            color = DeepGold
                        )
                        relatedTracks.forEach { track ->
                            Surface(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clip(RoundedCornerShape(14.dp))
                                    .clickable {
                                        onPlayTrack(track)
                                        onDismiss()
                                    },
                                shape = RoundedCornerShape(14.dp),
                                color = RoyalPurple
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .size(32.dp)
                                            .clip(CircleShape)
                                            .background(BrightGold),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Icon(
                                            Icons.Filled.PlayArrow,
                                            contentDescription = null,
                                            tint = VelvetNight,
                                            modifier = Modifier.size(18.dp)
                                        )
                                    }
                                    Spacer(Modifier.width(10.dp))
                                    Column {
                                        Text(
                                            text = track.title,
                                            style = MaterialTheme.typography.titleSmall,
                                            color = InkOnDark
                                        )
                                        Text(
                                            text = "${track.artist} • ${track.raga.name}",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = ChampagneGold
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun InstrumentDetailDialog(
    instrument: FolkInstrument,
    isPreviewing: Boolean,
    onPreview: () -> Unit,
    onDismiss: () -> Unit
) {
    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 18.dp, vertical = 32.dp),
            shape = RoundedCornerShape(26.dp),
            color = CreamCanvas,
            border = BorderStroke(1.2.dp, AntiqueGold.copy(alpha = 0.6f)),
            shadowElevation = 12.dp
        ) {
            Column(
                modifier = Modifier
                    .verticalScroll(rememberScrollState())
                    .padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        GoldBadge(text = instrument.family.label.uppercase())
                        GoldBadge(text = instrument.region.label.uppercase())
                    }
                    IconButton(onClick = onDismiss) {
                        Icon(Icons.Filled.Close, contentDescription = "Close", tint = InkSecondary)
                    }
                }

                Text(
                    text = instrument.name,
                    style = MaterialTheme.typography.displayMedium,
                    color = RoyalPurple
                )
                Text(
                    text = "Origin: ${instrument.originState}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = InkSecondary
                )

                Button(
                    onClick = onPreview,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = RoyalPurple,
                        contentColor = BrightGold
                    ),
                    shape = RoundedCornerShape(50),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    if (isPreviewing) {
                        EqualizerBars(isPlaying = true, color = BrightGold, maxHeight = 16.dp)
                        Spacer(Modifier.width(8.dp))
                        Text("Playing Tone Preview…")
                    } else {
                        Icon(Icons.Filled.VolumeUp, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(8.dp))
                        Text("Hear Synthesized Sound (${instrument.demoScale.name})")
                    }
                }

                Text(
                    text = instrument.description,
                    style = MaterialTheme.typography.bodyLarge,
                    color = InkPrimary
                )

                InfoBlock(label = "MATERIALS & CRAFT", content = instrument.material)
                InfoBlock(label = "PLAYING TECHNIQUE", content = instrument.playingStyle)
                InfoBlock(label = "CULTURAL SIGNIFICANCE", content = instrument.culturalRole)
            }
        }
    }
}

@Composable
fun CulturalQuizDialog(
    onComplete: (score: Int) -> Unit,
    onDismiss: () -> Unit
) {
    val questions = FolkRepository.quizQuestions
    var currentIndex by remember { mutableIntStateOf(0) }
    var selectedOption by remember { mutableStateOf<Int?>(null) }
    var score by remember { mutableIntStateOf(0) }
    var finished by remember { mutableStateOf(false) }

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 18.dp),
            shape = RoundedCornerShape(26.dp),
            color = WarmAlabaster,
            border = BorderStroke(1.2.dp, AntiqueGold),
            shadowElevation = 14.dp
        ) {
            Column(
                modifier = Modifier.padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = if (finished) "Heritage Result" else "Question ${currentIndex + 1} of ${questions.size}",
                        style = MaterialTheme.typography.labelLarge,
                        color = DeepGold
                    )
                    IconButton(onClick = onDismiss) {
                        Icon(Icons.Filled.Close, contentDescription = "Close", tint = InkSecondary)
                    }
                }

                if (finished) {
                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Box(
                            modifier = Modifier
                                .size(74.dp)
                                .clip(CircleShape)
                                .background(RoyalPurple),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                Icons.Filled.EmojiEvents,
                                contentDescription = null,
                                tint = BrightGold,
                                modifier = Modifier.size(40.dp)
                            )
                        }
                        Spacer(Modifier.height(12.dp))
                        Text(
                            text = "$score / ${questions.size}",
                            style = MaterialTheme.typography.displayLarge,
                            color = RoyalPurple
                        )
                        Text(
                            text = when {
                                score == questions.size -> "Maestro of Indian Folk Heritage!"
                                score >= 3 -> "Wonderful knowledge of regional traditions!"
                                else -> "Keep exploring the stories and melodies."
                            },
                            style = MaterialTheme.typography.bodyMedium,
                            color = InkSecondary
                        )
                        Spacer(Modifier.height(18.dp))
                        Button(
                            onClick = {
                                onComplete(score)
                                onDismiss()
                            },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = RoyalPurple,
                                contentColor = ChampagneGold
                            ),
                            shape = RoundedCornerShape(50),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text("Save Score & Finish")
                        }
                    }
                } else {
                    val q = questions[currentIndex]
                    LinearProgressIndicator(
                        progress = { (currentIndex + 1f) / questions.size },
                        modifier = Modifier.fillMaxWidth().height(6.dp).clip(RoundedCornerShape(3.dp)),
                        color = AntiqueGold,
                        trackColor = ChampagneGold
                    )

                    Text(
                        text = q.question,
                        style = MaterialTheme.typography.headlineMedium,
                        color = InkPrimary
                    )

                    q.options.forEachIndexed { idx, option ->
                        val isPicked = selectedOption == idx
                        val isCorrect = idx == q.correctIndex
                        val bg = when {
                            selectedOption == null -> CreamCanvas
                            isCorrect -> ForestSage.copy(alpha = 0.18f)
                            isPicked && !isCorrect -> TerracottaRose.copy(alpha = 0.18f)
                            else -> CreamCanvas
                        }
                        val border = when {
                            selectedOption == null -> SandBorder
                            isCorrect -> ForestSage
                            isPicked && !isCorrect -> TerracottaRose
                            else -> SandBorder
                        }

                        Surface(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(14.dp))
                                .clickable(enabled = selectedOption == null) {
                                    selectedOption = idx
                                    if (idx == q.correctIndex) score++
                                },
                            shape = RoundedCornerShape(14.dp),
                            color = bg,
                            border = BorderStroke(1.2.dp, border)
                        ) {
                            Row(
                                modifier = Modifier.padding(14.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(
                                    text = option,
                                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.SemiBold),
                                    color = InkPrimary
                                )
                                if (selectedOption != null && isCorrect) {
                                    Icon(
                                        Icons.Filled.CheckCircle,
                                        contentDescription = null,
                                        tint = ForestSage,
                                        modifier = Modifier.size(18.dp)
                                    )
                                }
                            }
                        }
                    }

                    if (selectedOption != null) {
                        Surface(
                            shape = RoundedCornerShape(14.dp),
                            color = ChampagneGold.copy(alpha = 0.65f)
                        ) {
                            Text(
                                text = q.explanation,
                                style = MaterialTheme.typography.bodySmall,
                                color = InkPrimary,
                                modifier = Modifier.padding(12.dp)
                            )
                        }

                        Button(
                            onClick = {
                                if (currentIndex + 1 >= questions.size) {
                                    finished = true
                                } else {
                                    currentIndex++
                                    selectedOption = null
                                }
                            },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = RoyalPurple,
                                contentColor = BrightGold
                            ),
                            shape = RoundedCornerShape(50),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(if (currentIndex + 1 >= questions.size) "See Results" else "Next Question")
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun InfoBlock(label: String, content: String, modifier: Modifier = Modifier) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        color = WarmAlabaster,
        border = BorderStroke(1.dp, SandBorder)
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = DeepGold
            )
            Spacer(Modifier.height(3.dp))
            Text(
                text = content,
                style = MaterialTheme.typography.bodyMedium,
                color = InkPrimary
            )
        }
    }
}
