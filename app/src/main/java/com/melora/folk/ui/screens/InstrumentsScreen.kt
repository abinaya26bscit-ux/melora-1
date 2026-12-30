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
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.GraphicEq
import androidx.compose.material.icons.filled.MusicNote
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
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.melora.folk.R
import com.melora.folk.data.FolkRepository
import com.melora.folk.model.FolkInstrument
import com.melora.folk.model.InstrumentFamily
import com.melora.folk.ui.components.EqualizerBars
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
import com.melora.folk.ui.theme.PlumAccent
import com.melora.folk.ui.theme.RoyalPurple
import com.melora.folk.ui.theme.SandBorder
import com.melora.folk.ui.theme.VelvetNight
import com.melora.folk.ui.theme.WarmAlabaster

@Composable
fun InstrumentsScreen(
    previewingInstrumentId: String?,
    onPreviewInstrument: (FolkInstrument) -> Unit,
    onSelectInstrument: (FolkInstrument) -> Unit,
    onOpenTamilNaduInstruments: () -> Unit,
    contentBottomPadding: PaddingValues
) {
    var selectedFamily by remember { mutableStateOf(InstrumentFamily.ALL) }
    val filtered = remember(selectedFamily) {
        if (selectedFamily == InstrumentFamily.ALL) FolkRepository.instruments
        else FolkRepository.instruments.filter { it.family == selectedFamily }
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(CreamCanvas),
        contentPadding = PaddingValues(
            top = 14.dp,
            bottom = contentBottomPadding.calculateBottomPadding() + 20.dp
        ),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Column(modifier = Modifier.padding(horizontal = 20.dp)) {
                Text(
                    text = "Instrument Gallery",
                    style = MaterialTheme.typography.displayMedium,
                    color = RoyalPurple
                )
                Spacer(Modifier.height(4.dp))
                Text(
                    text = "Tap the golden sound button on any instrument to hear a live synthesized tone.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = InkSecondary
                )
            }
        }

        // Dedicated Tamil Nadu Folk Instruments Spotlight Banner
        item {
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp)
                    .clip(RoundedCornerShape(24.dp))
                    .clickable(onClick = onOpenTamilNaduInstruments),
                shape = RoundedCornerShape(24.dp),
                color = VelvetNight,
                border = BorderStroke(1.3.dp, BrightGold.copy(alpha = 0.7f)),
                shadowElevation = 6.dp
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(152.dp)
                ) {
                    Image(
                        painter = painterResource(R.drawable.photo_inst_nadaswaram),
                        contentDescription = "Tamil Nadu folk instruments",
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
                            .padding(16.dp)
                            .fillMaxWidth(0.75f)
                    ) {
                        GoldBadge(text = "DEDICATED GALLERY", onDark = true)
                        Spacer(Modifier.height(6.dp))
                        Text(
                            text = "Tamil Nadu Instruments",
                            style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                            color = InkOnDark
                        )
                        Text(
                            text = "Parai • Thavil • Nadaswaram • Urumi • Thappu",
                            style = MaterialTheme.typography.labelSmall,
                            color = ChampagneGold
                        )
                        Spacer(Modifier.height(8.dp))
                        Surface(
                            shape = RoundedCornerShape(50),
                            color = BrightGold
                        ) {
                            Text(
                                text = "View Photos & History →",
                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                color = VelvetNight,
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp)
                            )
                        }
                    }
                }
            }
        }

        // Royal banner hint
        item {
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp),
                shape = RoundedCornerShape(20.dp),
                color = RoyalPurple,
                border = BorderStroke(1.dp, AntiqueGold.copy(alpha = 0.55f))
            ) {
                Row(
                    modifier = Modifier
                        .background(Brush.horizontalGradient(listOf(VelvetNight, RoyalPurple)))
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(44.dp)
                            .clip(CircleShape)
                            .background(AntiqueGold.copy(alpha = 0.25f)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Filled.GraphicEq,
                            contentDescription = null,
                            tint = BrightGold,
                            modifier = Modifier.size(24.dp)
                        )
                    }
                    Spacer(Modifier.width(12.dp))
                    Column {
                        Text(
                            text = "Interactive Sound Previews",
                            style = MaterialTheme.typography.titleMedium,
                            color = InkOnDark
                        )
                        Text(
                            text = "Hear plucked drones, bowed harmonics, reed flutes & folk percussion.",
                            style = MaterialTheme.typography.bodySmall,
                            color = ChampagneGold.copy(alpha = 0.9f)
                        )
                    }
                }
            }
        }

        item {
            LazyRow(
                contentPadding = PaddingValues(horizontal = 20.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(InstrumentFamily.entries) { family ->
                    MeloraFilterChip(
                        label = family.label,
                        selected = selectedFamily == family,
                        onClick = { selectedFamily = family }
                    )
                }
            }
        }

        items(filtered, key = { it.id }) { instrument ->
            val isPreviewing = previewingInstrumentId == instrument.id
            InstrumentCard(
                instrument = instrument,
                isPreviewing = isPreviewing,
                onPreview = { onPreviewInstrument(instrument) },
                onClick = { onSelectInstrument(instrument) },
                modifier = Modifier.padding(horizontal = 20.dp)
            )
        }
    }
}

@Composable
private fun InstrumentCard(
    instrument: FolkInstrument,
    isPreviewing: Boolean,
    onPreview: () -> Unit,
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
        border = BorderStroke(
            width = if (isPreviewing) 1.4.dp else 1.dp,
            color = if (isPreviewing) AntiqueGold else SandBorder
        ),
        shadowElevation = if (isPreviewing) 5.dp else 2.dp
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(54.dp)
                        .clip(RoundedCornerShape(16.dp))
                        .background(
                            Brush.linearGradient(
                                listOf(RoyalPurple, instrument.accentColor)
                            )
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    if (isPreviewing) {
                        EqualizerBars(isPlaying = true, color = BrightGold, maxHeight = 22.dp)
                    } else {
                        Icon(
                            imageVector = Icons.Filled.MusicNote,
                            contentDescription = null,
                            tint = BrightGold,
                            modifier = Modifier.size(26.dp)
                        )
                    }
                }

                Spacer(Modifier.width(14.dp))

                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = instrument.name,
                        style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                        color = InkPrimary
                    )
                    Text(
                        text = instrument.originState,
                        style = MaterialTheme.typography.bodySmall,
                        color = InkSecondary
                    )
                    Spacer(Modifier.height(4.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        GoldBadge(text = instrument.family.label.uppercase())
                        GoldBadge(text = instrument.region.label.uppercase())
                    }
                }

                Surface(
                    modifier = Modifier
                        .clip(CircleShape)
                        .clickable(onClick = onPreview),
                    shape = CircleShape,
                    color = if (isPreviewing) BrightGold else ChampagneGold,
                    border = BorderStroke(1.dp, AntiqueGold.copy(alpha = 0.65f))
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.VolumeUp,
                        contentDescription = "Preview sound",
                        tint = RoyalPurple,
                        modifier = Modifier
                            .padding(10.dp)
                            .size(20.dp)
                    )
                }
            }

            Spacer(Modifier.height(10.dp))
            Text(
                text = instrument.description,
                style = MaterialTheme.typography.bodyMedium,
                color = InkSecondary,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
            Spacer(Modifier.height(8.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Craft: ${instrument.material.substringBefore(",")}",
                    style = MaterialTheme.typography.labelSmall,
                    color = DeepGold
                )
                Text(
                    text = "Details →",
                    style = MaterialTheme.typography.labelLarge,
                    color = PlumAccent
                )
            }
        }
    }
}
