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
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.GraphicEq
import androidx.compose.material.icons.filled.HistoryEdu
import androidx.compose.material.icons.filled.MusicNote
import androidx.compose.material.icons.filled.PanTool
import androidx.compose.material.icons.filled.Place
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
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.melora.folk.R
import com.melora.folk.data.FolkRepository
import com.melora.folk.model.TamilNaduInstrument
import com.melora.folk.ui.components.EqualizerBars
import com.melora.folk.ui.components.GoldBadge
import com.melora.folk.ui.components.MandalaOrnament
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
fun TamilNaduInstrumentsScreen(
    previewingInstrumentId: String?,
    onPreviewInstrument: (TamilNaduInstrument) -> Unit,
    onBack: () -> Unit,
    contentBottomPadding: PaddingValues
) {
    var selectedInstrumentId by remember { mutableStateOf<String?>(null) }
    val allInstruments = FolkRepository.tamilNaduInstruments
    val displayed = remember(selectedInstrumentId) {
        if (selectedInstrumentId == null) allInstruments
        else allInstruments.filter { it.id == selectedInstrumentId }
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
        // Header with Back Arrow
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
                        text = "Tamil Nadu Instruments",
                        style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Bold),
                        color = RoyalPurple
                    )
                    Text(
                        text = "தமிழ்நாட்டு இசைக்கருவிகள் • 5 Iconic Folk Voices",
                        style = MaterialTheme.typography.bodySmall,
                        color = InkSecondary,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
        }

        // Royal Purple Hero Showcase Banner
        item {
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp),
                shape = RoundedCornerShape(26.dp),
                color = VelvetNight,
                border = BorderStroke(1.3.dp, BrightGold.copy(alpha = 0.65f)),
                shadowElevation = 8.dp
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(176.dp)
                ) {
                    Image(
                        painter = painterResource(R.drawable.photo_south_nadaswaram_perf),
                        contentDescription = "Tamil Nadu Nadaswaram and Thavil",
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
                                        VelvetNight.copy(alpha = 0.30f)
                                    )
                                )
                            )
                    )
                    MandalaOrnament(
                        modifier = Modifier
                            .size(140.dp)
                            .align(Alignment.TopEnd)
                            .offset(x = 38.dp, y = (-26).dp),
                        color = BrightGold.copy(alpha = 0.24f)
                    )
                    Column(
                        modifier = Modifier
                            .align(Alignment.CenterStart)
                            .padding(18.dp)
                            .fillMaxWidth(0.76f)
                    ) {
                        GoldBadge(text = "AUTHENTIC PHOTO GALLERY", onDark = true)
                        Spacer(Modifier.height(8.dp))
                        Text(
                            text = "Parai, Thavil, Nadaswaram,\nUrumi & Thappu",
                            style = MaterialTheme.typography.headlineMedium.copy(
                                fontWeight = FontWeight.Bold,
                                lineHeight = 25.sp
                            ),
                            color = InkOnDark
                        )
                        Spacer(Modifier.height(6.dp))
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Filled.GraphicEq,
                                contentDescription = null,
                                tint = BrightGold,
                                modifier = Modifier.size(15.dp)
                            )
                            Spacer(Modifier.width(5.dp))
                            Text(
                                text = "Each instrument with its own photo & live sound",
                                style = MaterialTheme.typography.labelSmall,
                                color = ChampagneGold
                            )
                        }
                    }
                }
            }
        }

        // Quick Instrument Filter Chips
        item {
            LazyRow(
                contentPadding = PaddingValues(horizontal = 20.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                item {
                    MeloraFilterChip(
                        label = "All (5)",
                        selected = selectedInstrumentId == null,
                        onClick = { selectedInstrumentId = null }
                    )
                }
                items(allInstruments, key = { it.id }) { inst ->
                    MeloraFilterChip(
                        label = inst.name,
                        selected = selectedInstrumentId == inst.id,
                        onClick = {
                            selectedInstrumentId = if (selectedInstrumentId == inst.id) null else inst.id
                        }
                    )
                }
            }
        }

        // Full Individual Cards with Realistic Photos
        items(displayed, key = { it.id }) { instrument ->
            val isPreviewing = previewingInstrumentId == instrument.id
            TamilNaduInstrumentCard(
                instrument = instrument,
                isPreviewing = isPreviewing,
                onPreview = { onPreviewInstrument(instrument) },
                modifier = Modifier.padding(horizontal = 20.dp)
            )
        }
    }
}

@Composable
private fun TamilNaduInstrumentCard(
    instrument: TamilNaduInstrument,
    isPreviewing: Boolean,
    onPreview: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        color = WarmAlabaster,
        border = BorderStroke(
            width = if (isPreviewing) 1.6.dp else 1.dp,
            color = if (isPreviewing) AntiqueGold else SandBorder
        ),
        shadowElevation = if (isPreviewing) 7.dp else 3.dp
    ) {
        Column {
            // Individual Realistic Photo Frame
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(236.dp)
                    .background(VelvetNight)
            ) {
                Image(
                    painter = painterResource(instrument.photoRes),
                    contentDescription = "${instrument.name} (${instrument.tamilName}) traditional Tamil Nadu instrument",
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
                                    VelvetNight.copy(alpha = 0.22f),
                                    VelvetNight.copy(alpha = 0.88f)
                                )
                            )
                        )
                )
                GoldBadge(
                    text = instrument.category.uppercase(),
                    onDark = true,
                    modifier = Modifier
                        .align(Alignment.TopStart)
                        .padding(12.dp)
                )
                Surface(
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(12.dp)
                        .clip(CircleShape)
                        .clickable(onClick = onPreview),
                    shape = CircleShape,
                    color = if (isPreviewing) BrightGold else VelvetNight.copy(alpha = 0.7f),
                    border = BorderStroke(1.dp, BrightGold.copy(alpha = 0.85f))
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.VolumeUp,
                        contentDescription = "Hear ${instrument.name}",
                        tint = if (isPreviewing) VelvetNight else BrightGold,
                        modifier = Modifier
                            .padding(10.dp)
                            .size(20.dp)
                    )
                }

                Column(
                    modifier = Modifier
                        .align(Alignment.BottomStart)
                        .padding(16.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = instrument.name,
                            style = MaterialTheme.typography.displayMedium.copy(
                                fontSize = 26.sp,
                                fontWeight = FontWeight.Bold
                            ),
                            color = InkOnDark
                        )
                        Text(
                            text = instrument.tamilName,
                            style = MaterialTheme.typography.titleMedium,
                            color = BrightGold
                        )
                    }
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Filled.Place,
                            contentDescription = null,
                            tint = BrightGold,
                            modifier = Modifier.size(13.dp)
                        )
                        Spacer(Modifier.width(4.dp))
                        Text(
                            text = instrument.originRegion,
                            style = MaterialTheme.typography.labelSmall,
                            color = ChampagneGold
                        )
                    }
                }
            }

            // Rich Details Panel
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Button(
                    onClick = onPreview,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (isPreviewing) AntiqueGold else RoyalPurple,
                        contentColor = if (isPreviewing) VelvetNight else BrightGold
                    ),
                    shape = RoundedCornerShape(50),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    if (isPreviewing) {
                        EqualizerBars(isPlaying = true, color = VelvetNight, maxHeight = 16.dp)
                        Spacer(Modifier.width(8.dp))
                        Text("Playing ${instrument.name} Live Sound…", fontWeight = FontWeight.Bold)
                    } else {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.VolumeUp,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(Modifier.width(8.dp))
                        Text("Listen to ${instrument.name} Live Sound", fontWeight = FontWeight.Bold)
                    }
                }

                Text(
                    text = instrument.description,
                    style = MaterialTheme.typography.bodyMedium,
                    color = InkPrimary
                )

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
                                text = "HISTORY",
                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                color = RoyalPurple
                            )
                        }
                        Text(
                            text = instrument.history,
                            style = MaterialTheme.typography.bodySmall,
                            color = InkPrimary,
                            lineHeight = 18.sp
                        )
                    }
                }

                InstrumentSpecRow(Icons.Filled.Build, "MATERIALS & CRAFT", instrument.materials)
                InstrumentSpecRow(Icons.Filled.PanTool, "PLAYING TECHNIQUE", instrument.playingTechnique)
                InstrumentSpecRow(Icons.Filled.MusicNote, "CULTURAL ROLE", instrument.culturalRole)
            }
        }
    }
}

@Composable
private fun InstrumentSpecRow(
    icon: ImageVector,
    label: String,
    value: String
) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        color = CreamCanvas,
        border = BorderStroke(0.8.dp, SandBorder)
    ) {
        Row(
            modifier = Modifier.padding(11.dp),
            verticalAlignment = Alignment.Top
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = AntiqueGold,
                modifier = Modifier
                    .padding(top = 2.dp)
                    .size(16.dp)
            )
            Spacer(Modifier.width(9.dp))
            Column {
                Text(
                    text = label,
                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                    color = DeepGold
                )
                Spacer(Modifier.height(2.dp))
                Text(
                    text = value,
                    style = MaterialTheme.typography.bodySmall,
                    color = InkSecondary
                )
            }
        }
    }
}
