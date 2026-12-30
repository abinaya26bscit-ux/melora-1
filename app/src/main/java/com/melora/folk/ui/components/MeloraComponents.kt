package com.melora.folk.ui.components

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.SkipNext
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.melora.folk.model.FolkTrack
import com.melora.folk.ui.theme.AntiqueGold
import com.melora.folk.ui.theme.BrightGold
import com.melora.folk.ui.theme.ChampagneGold
import com.melora.folk.ui.theme.CreamCanvas
import com.melora.folk.ui.theme.CreamElevated
import com.melora.folk.ui.theme.DeepAubergine
import com.melora.folk.ui.theme.DeepGold
import com.melora.folk.ui.theme.InkMutedOnDark
import com.melora.folk.ui.theme.InkOnDark
import com.melora.folk.ui.theme.InkPrimary
import com.melora.folk.ui.theme.InkSecondary
import com.melora.folk.ui.theme.PlumAccent
import com.melora.folk.ui.theme.RoyalPurple
import com.melora.folk.ui.theme.SandBorder
import com.melora.folk.ui.theme.VelvetNight
import com.melora.folk.ui.theme.WarmAlabaster
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

/** Subtle golden mandala lotus ornament drawn via Compose Canvas. */
@Composable
fun MandalaOrnament(
    modifier: Modifier = Modifier,
    color: Color = BrightGold.copy(alpha = 0.25f),
    petalCount: Int = 12,
    spinning: Boolean = false
) {
    val angle = if (spinning) {
        val transition = rememberInfiniteTransition(label = "mandalaSpin")
        val a by transition.animateFloat(
            initialValue = 0f,
            targetValue = 360f,
            animationSpec = infiniteRepeatable(
                animation = tween(22000, easing = LinearEasing),
                repeatMode = RepeatMode.Restart
            ),
            label = "angle"
        )
        a
    } else 0f

    Canvas(modifier = modifier) {
        val radius = size.minDimension / 2f
        val center = Offset(size.width / 2f, size.height / 2f)
        rotate(angle, pivot = center) {
            drawCircle(color = color, radius = radius * 0.96f, center = center, style = Stroke(width = 1.6f))
            drawCircle(color = color, radius = radius * 0.72f, center = center, style = Stroke(width = 1.2f))
            drawCircle(color = color, radius = radius * 0.38f, center = center, style = Stroke(width = 1.4f))

            for (i in 0 until petalCount) {
                val theta = (2.0 * PI * i) / petalCount
                val pInner = Offset(
                    center.x + (radius * 0.38f * cos(theta)).toFloat(),
                    center.y + (radius * 0.38f * sin(theta)).toFloat()
                )
                val pOuter = Offset(
                    center.x + (radius * 0.92f * cos(theta)).toFloat(),
                    center.y + (radius * 0.92f * sin(theta)).toFloat()
                )
                drawLine(color = color, start = pInner, end = pOuter, strokeWidth = 1.1f)
                drawCircle(color = color, radius = radius * 0.045f, center = pOuter)
            }
        }
    }
}

/** Animated gold equalizer bars shown on playing tracks. */
@Composable
fun EqualizerBars(
    isPlaying: Boolean,
    modifier: Modifier = Modifier,
    color: Color = BrightGold,
    barWidth: Dp = 3.dp,
    maxHeight: Dp = 18.dp
) {
    val transition = rememberInfiniteTransition(label = "eq")
    val b1 by transition.animateFloat(
        initialValue = 0.25f, targetValue = 0.95f,
        animationSpec = infiniteRepeatable(tween(420, easing = FastOutSlowInEasing), RepeatMode.Reverse),
        label = "b1"
    )
    val b2 by transition.animateFloat(
        initialValue = 0.85f, targetValue = 0.3f,
        animationSpec = infiniteRepeatable(tween(520, easing = FastOutSlowInEasing), RepeatMode.Reverse),
        label = "b2"
    )
    val b3 by transition.animateFloat(
        initialValue = 0.4f, targetValue = 1f,
        animationSpec = infiniteRepeatable(tween(360, easing = FastOutSlowInEasing), RepeatMode.Reverse),
        label = "b3"
    )
    val b4 by transition.animateFloat(
        initialValue = 0.7f, targetValue = 0.2f,
        animationSpec = infiniteRepeatable(tween(480, easing = FastOutSlowInEasing), RepeatMode.Reverse),
        label = "b4"
    )

    val heights = if (isPlaying) listOf(b1, b2, b3, b4) else listOf(0.28f, 0.55f, 0.38f, 0.22f)
    Row(
        modifier = modifier.height(maxHeight),
        horizontalArrangement = Arrangement.spacedBy(2.dp),
        verticalAlignment = Alignment.Bottom
    ) {
        heights.forEach { frac ->
            Box(
                modifier = Modifier
                    .width(barWidth)
                    .height(maxHeight * frac)
                    .clip(RoundedCornerShape(2.dp))
                    .background(color)
            )
        }
    }
}

/** Elegant serif section header with gold accent rule and optional action label. */
@Composable
fun SectionHeader(
    title: String,
    subtitle: String? = null,
    actionLabel: String? = null,
    onAction: (() -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.Bottom,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(width = 4.dp, height = 18.dp)
                        .clip(RoundedCornerShape(2.dp))
                        .background(
                            Brush.verticalGradient(listOf(BrightGold, AntiqueGold))
                        )
                )
                Spacer(Modifier.width(8.dp))
                Text(
                    text = title,
                    style = MaterialTheme.typography.headlineMedium,
                    color = InkPrimary
                )
            }
            if (!subtitle.isNullOrBlank()) {
                Spacer(Modifier.height(2.dp))
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = InkSecondary,
                    modifier = Modifier.padding(start = 12.dp)
                )
            }
        }
        if (actionLabel != null && onAction != null) {
            Text(
                text = actionLabel,
                style = MaterialTheme.typography.labelLarge,
                color = PlumAccent,
                modifier = Modifier
                    .clip(RoundedCornerShape(12.dp))
                    .clickable(onClick = onAction)
                    .padding(horizontal = 8.dp, vertical = 4.dp)
            )
        }
    }
}

/** Modern pill chip in Cream/Purple/Gold styling. */
@Composable
fun MeloraFilterChip(
    label: String,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier
            .clip(RoundedCornerShape(50))
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(50),
        color = if (selected) RoyalPurple else WarmAlabaster,
        border = BorderStroke(
            width = 1.dp,
            color = if (selected) AntiqueGold else SandBorder
        ),
        shadowElevation = if (selected) 3.dp else 0.dp
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelLarge,
            color = if (selected) ChampagneGold else InkSecondary,
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
        )
    }
}

/** Compact gold tonal badge for moods, states, seasons, and categories. */
@Composable
fun GoldBadge(
    text: String,
    onDark: Boolean = false,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(50),
        color = if (onDark) AntiqueGold.copy(alpha = 0.24f) else ChampagneGold,
        border = BorderStroke(
            width = 0.8.dp,
            color = if (onDark) BrightGold.copy(alpha = 0.55f) else AntiqueGold.copy(alpha = 0.45f)
        )
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.labelSmall,
            color = if (onDark) BrightGold else DeepGold,
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
            maxLines = 1
        )
    }
}

/** Playable folk track row card with artwork thumbnail, equalizer, and favorite toggle. */
@Composable
fun FolkTrackCard(
    track: FolkTrack,
    isActive: Boolean,
    isPlaying: Boolean,
    isFavorite: Boolean,
    onPlayClick: () -> Unit,
    onFavoriteClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(18.dp))
            .clickable(onClick = onPlayClick),
        shape = RoundedCornerShape(18.dp),
        color = if (isActive) Color(0xFFF6EEFA) else WarmAlabaster,
        border = BorderStroke(
            width = if (isActive) 1.3.dp else 1.dp,
            color = if (isActive) AntiqueGold else SandBorder
        ),
        shadowElevation = if (isActive) 4.dp else 1.dp
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(58.dp)
                    .clip(RoundedCornerShape(14.dp))
                    .background(VelvetNight),
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(track.artworkRes),
                    contentDescription = track.title,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.size(58.dp)
                )
                if (isActive) {
                    Box(
                        modifier = Modifier
                            .size(58.dp)
                            .background(VelvetNight.copy(alpha = 0.55f)),
                        contentAlignment = Alignment.Center
                    ) {
                        EqualizerBars(isPlaying = isPlaying, color = BrightGold)
                    }
                }
            }

            Spacer(Modifier.width(12.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = track.title,
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontWeight = if (isActive) FontWeight.Bold else FontWeight.SemiBold
                    ),
                    color = if (isActive) RoyalPurple else InkPrimary,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(Modifier.height(2.dp))
                Text(
                    text = "${track.artist} • ${track.state}",
                    style = MaterialTheme.typography.bodySmall,
                    color = InkSecondary,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(Modifier.height(5.dp))
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    GoldBadge(text = track.mood.substringBefore(" •"))
                    Text(
                        text = formatDuration(track.durationSec),
                        style = MaterialTheme.typography.labelSmall,
                        color = InkSecondary.copy(alpha = 0.8f)
                    )
                }
            }

            IconButton(onClick = onFavoriteClick, modifier = Modifier.size(36.dp)) {
                Icon(
                    imageVector = if (isFavorite) Icons.Filled.Favorite else Icons.Outlined.FavoriteBorder,
                    contentDescription = "Save track",
                    tint = if (isFavorite) AntiqueGold else InkSecondary.copy(alpha = 0.65f),
                    modifier = Modifier.size(20.dp)
                )
            }

            Box(
                modifier = Modifier
                    .size(38.dp)
                    .clip(CircleShape)
                    .background(
                        if (isActive && isPlaying) {
                            Brush.linearGradient(listOf(AntiqueGold, BrightGold))
                        } else {
                            Brush.linearGradient(listOf(RoyalPurple, PlumAccent))
                        }
                    ),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = if (isActive && isPlaying) Icons.Filled.Pause else Icons.Filled.PlayArrow,
                    contentDescription = "Play or pause",
                    tint = if (isActive && isPlaying) VelvetNight else CreamCanvas,
                    modifier = Modifier.size(20.dp)
                )
            }
        }
    }
}

/** Floating royal-purple persistent mini-player bar above the bottom navigation. */
@Composable
fun MiniPlayerBar(
    track: FolkTrack,
    isPlaying: Boolean,
    positionSec: Int,
    onTogglePlay: () -> Unit,
    onSkipNext: () -> Unit,
    onExpand: () -> Unit,
    modifier: Modifier = Modifier
) {
    val progress = if (track.durationSec > 0) {
        (positionSec.toFloat() / track.durationSec.toFloat()).coerceIn(0f, 1f)
    } else 0f

    Surface(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 14.dp, vertical = 6.dp)
            .clip(RoundedCornerShape(20.dp))
            .clickable(onClick = onExpand),
        shape = RoundedCornerShape(20.dp),
        color = VelvetNight,
        border = BorderStroke(1.dp, AntiqueGold.copy(alpha = 0.55f)),
        shadowElevation = 10.dp
    ) {
        Column(
            modifier = Modifier.background(
                Brush.horizontalGradient(listOf(VelvetNight, RoyalPurple, DeepAubergine))
            )
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp, vertical = 9.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Image(
                    painter = painterResource(track.artworkRes),
                    contentDescription = track.title,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .size(44.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .border(1.dp, BrightGold.copy(alpha = 0.6f), RoundedCornerShape(12.dp))
                )
                Spacer(Modifier.width(12.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = track.title,
                        style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                        color = InkOnDark,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        EqualizerBars(
                            isPlaying = isPlaying,
                            color = BrightGold,
                            barWidth = 2.dp,
                            maxHeight = 10.dp
                        )
                        Spacer(Modifier.width(6.dp))
                        Text(
                            text = "${track.state} • ${track.tradition}",
                            style = MaterialTheme.typography.labelSmall.copy(fontSize = 11.sp),
                            color = InkMutedOnDark,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
                IconButton(onClick = onTogglePlay) {
                    Box(
                        modifier = Modifier
                            .size(34.dp)
                            .clip(CircleShape)
                            .background(BrightGold),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = if (isPlaying) Icons.Filled.Pause else Icons.Filled.PlayArrow,
                            contentDescription = "Play pause",
                            tint = VelvetNight,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }
                IconButton(onClick = onSkipNext) {
                    Icon(
                        imageVector = Icons.Filled.SkipNext,
                        contentDescription = "Next track",
                        tint = ChampagneGold,
                        modifier = Modifier.size(24.dp)
                    )
                }
            }
            LinearProgressIndicator(
                progress = { progress },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(2.5.dp),
                color = BrightGold,
                trackColor = CreamElevated.copy(alpha = 0.16f),
                strokeCap = StrokeCap.Butt
            )
        }
    }
}

fun formatDuration(seconds: Int): String {
    val safe = seconds.coerceAtLeast(0)
    val min = safe / 60
    val sec = safe % 60
    return "$min:${sec.toString().padStart(2, '0')}"
}
