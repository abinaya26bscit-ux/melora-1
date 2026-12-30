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
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.NotificationsActive
import androidx.compose.material.icons.filled.Place
import androidx.compose.material.icons.outlined.NotificationsNone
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.melora.folk.data.FolkRepository
import com.melora.folk.model.FolkFestival
import com.melora.folk.model.SeasonFilter
import com.melora.folk.ui.components.GoldBadge
import com.melora.folk.ui.components.MeloraFilterChip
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
fun FestivalsScreen(
    savedFestivalIds: Set<String>,
    onToggleSaveFestival: (String) -> Unit,
    contentBottomPadding: PaddingValues
) {
    var selectedSeason by remember { mutableStateOf(SeasonFilter.ALL) }
    val filtered = remember(selectedSeason) {
        if (selectedSeason == SeasonFilter.ALL) FolkRepository.festivals
        else FolkRepository.festivals.filter { it.season == selectedSeason }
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
                    text = "Cultural Calendar",
                    style = MaterialTheme.typography.displayMedium,
                    color = RoyalPurple
                )
                Spacer(Modifier.height(4.dp))
                Text(
                    text = "Seasonal folk celebrations, harvest nights & sacred music gatherings.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = InkSecondary
                )
            }
        }

        item {
            LazyRow(
                contentPadding = PaddingValues(horizontal = 20.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(SeasonFilter.entries) { season ->
                    MeloraFilterChip(
                        label = season.label,
                        selected = selectedSeason == season,
                        onClick = { selectedSeason = season }
                    )
                }
            }
        }

        items(filtered, key = { it.id }) { festival ->
            FestivalCard(
                festival = festival,
                isSaved = savedFestivalIds.contains(festival.id),
                onToggleSave = { onToggleSaveFestival(festival.id) },
                modifier = Modifier.padding(horizontal = 20.dp)
            )
        }
    }
}

@Composable
private fun FestivalCard(
    festival: FolkFestival,
    isSaved: Boolean,
    onToggleSave: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(22.dp),
        color = WarmAlabaster,
        border = BorderStroke(
            width = if (isSaved) 1.3.dp else 1.dp,
            color = if (isSaved) AntiqueGold else SandBorder
        ),
        shadowElevation = 3.dp
    ) {
        Column {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(132.dp)
            ) {
                Image(
                    painter = painterResource(festival.artworkRes),
                    contentDescription = festival.name,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.verticalGradient(
                                listOf(VelvetNight.copy(alpha = 0.25f), VelvetNight.copy(alpha = 0.82f))
                            )
                        )
                )

                Row(
                    modifier = Modifier
                        .align(Alignment.TopStart)
                        .padding(12.dp),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    GoldBadge(text = festival.season.label.uppercase(), onDark = true)
                }

                Surface(
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(10.dp)
                        .clip(RoundedCornerShape(50))
                        .clickable(onClick = onToggleSave),
                    shape = RoundedCornerShape(50),
                    color = if (isSaved) BrightGold else VelvetNight.copy(alpha = 0.65f),
                    border = BorderStroke(1.dp, BrightGold.copy(alpha = 0.7f))
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = if (isSaved) Icons.Filled.NotificationsActive else Icons.Outlined.NotificationsNone,
                            contentDescription = "Save reminder",
                            tint = if (isSaved) VelvetNight else BrightGold,
                            modifier = Modifier.size(15.dp)
                        )
                        Spacer(Modifier.width(4.dp))
                        Text(
                            text = if (isSaved) "Saved" else "Remind",
                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                            color = if (isSaved) VelvetNight else InkOnDark
                        )
                    }
                }

                Column(
                    modifier = Modifier
                        .align(Alignment.BottomStart)
                        .padding(14.dp)
                ) {
                    Text(
                        text = festival.name,
                        style = MaterialTheme.typography.headlineMedium,
                        color = InkOnDark
                    )
                    Spacer(Modifier.height(2.dp))
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Filled.CalendarMonth,
                            contentDescription = null,
                            tint = BrightGold,
                            modifier = Modifier.size(13.dp)
                        )
                        Spacer(Modifier.width(4.dp))
                        Text(
                            text = festival.month,
                            style = MaterialTheme.typography.labelMedium,
                            color = ChampagneGold
                        )
                        Spacer(Modifier.width(12.dp))
                        Icon(
                            imageVector = Icons.Filled.Place,
                            contentDescription = null,
                            tint = BrightGold,
                            modifier = Modifier.size(13.dp)
                        )
                        Spacer(Modifier.width(2.dp))
                        Text(
                            text = festival.state,
                            style = MaterialTheme.typography.labelMedium,
                            color = ChampagneGold
                        )
                    }
                }
            }

            Column(
                modifier = Modifier.padding(14.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = festival.summary,
                    style = MaterialTheme.typography.bodyMedium,
                    color = InkPrimary
                )
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = ChampagneGold.copy(alpha = 0.55f),
                    border = BorderStroke(0.8.dp, AntiqueGold.copy(alpha = 0.35f))
                ) {
                    Column(modifier = Modifier.padding(11.dp)) {
                        Text(
                            text = "MUSIC & DANCE",
                            style = MaterialTheme.typography.labelSmall,
                            color = DeepGold
                        )
                        Spacer(Modifier.height(2.dp))
                        Text(
                            text = festival.musicAndDance,
                            style = MaterialTheme.typography.bodySmall,
                            color = InkPrimary
                        )
                        Spacer(Modifier.height(6.dp))
                        Text(
                            text = "RITUAL HIGHLIGHT",
                            style = MaterialTheme.typography.labelSmall,
                            color = DeepGold
                        )
                        Spacer(Modifier.height(2.dp))
                        Text(
                            text = festival.ritualHighlight,
                            style = MaterialTheme.typography.bodySmall,
                            color = InkSecondary
                        )
                    }
                }
            }
        }
    }
}
