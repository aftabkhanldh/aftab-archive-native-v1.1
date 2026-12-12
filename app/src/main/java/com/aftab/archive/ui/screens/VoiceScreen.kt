package com.aftab.archive.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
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
import androidx.compose.material.icons.outlined.CloudDone
import androidx.compose.material.icons.outlined.ExpandLess
import androidx.compose.material.icons.outlined.ExpandMore
import androidx.compose.material.icons.outlined.Pause
import androidx.compose.material.icons.outlined.PlayArrow
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.withFrameNanos
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.aftab.archive.audio.VoicePlayerState
import com.aftab.archive.data.AppLanguage
import com.aftab.archive.data.LocalizedUi
import com.aftab.archive.data.UiStrings
import com.aftab.archive.data.VoiceEpisode
import com.aftab.archive.ui.theme.CosmicColors
import kotlin.math.abs
import kotlin.math.sin

@Composable
fun VoiceScreen(
    ui: LocalizedUi,
    language: AppLanguage,
    episodes: List<VoiceEpisode>,
    playerState: VoicePlayerState,
    onSelectEpisode: (VoiceEpisode) -> Unit,
    onTogglePlayPause: () -> Unit,
    onSeek: (Float) -> Unit,
    onCycleSpeed: () -> Unit
) {
    var transcriptExpanded by remember { mutableStateOf(true) }
    val active = playerState.activeEpisode ?: episodes.firstOrNull()

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Text(
                text = ui.voiceKicker,
                style = MaterialTheme.typography.labelSmall,
                color = CosmicColors.Gold
            )
            Text(
                text = ui.voiceHeading,
                style = MaterialTheme.typography.headlineMedium,
                color = CosmicColors.Ink
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = ui.voiceLead,
                style = MaterialTheme.typography.bodyMedium,
                color = CosmicColors.Muted
            )
        }

        if (active != null) {
            item {
                Surface(
                    shape = RoundedCornerShape(22.dp),
                    color = CosmicColors.Surface.copy(alpha = 0.94f),
                    border = BorderStroke(1.dp, CosmicColors.Gold.copy(alpha = 0.4f))
                ) {
                    Column(modifier = Modifier.padding(18.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = UiStrings.localizeCategory(active.category, language).uppercase(),
                                style = MaterialTheme.typography.labelSmall,
                                color = CosmicColors.Gold
                            )
                            Text(
                                text = "${playerState.currentTimeText} / ${playerState.totalTimeText}",
                                style = MaterialTheme.typography.labelSmall,
                                color = CosmicColors.Muted
                            )
                        }

                        Spacer(modifier = Modifier.height(14.dp))

                        EqualizerVisualizer(
                            isPlaying = playerState.isPlaying,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(54.dp)
                        )

                        Spacer(modifier = Modifier.height(12.dp))

                        Text(
                            text = active.title,
                            style = MaterialTheme.typography.titleLarge,
                            color = CosmicColors.Ink
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "${active.description} · ${active.date}",
                            style = MaterialTheme.typography.bodyMedium,
                            color = CosmicColors.Muted
                        )

                        if (!playerState.errorText.isNullOrBlank()) {
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = ui.voiceStreamError,
                                style = MaterialTheme.typography.bodyMedium,
                                color = CosmicColors.ErrorRed,
                                fontSize = 12.sp
                            )
                        }

                        Spacer(modifier = Modifier.height(12.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Surface(
                                modifier = Modifier
                                    .size(48.dp)
                                    .clip(CircleShape)
                                    .clickable { onTogglePlayPause() },
                                shape = CircleShape,
                                color = CosmicColors.Gold
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    if (playerState.isPreparing) {
                                        CircularProgressIndicator(
                                            modifier = Modifier.size(22.dp),
                                            color = CosmicColors.Background,
                                            strokeWidth = 2.5.dp
                                        )
                                    } else {
                                        Icon(
                                            imageVector = if (playerState.isPlaying) Icons.Outlined.Pause else Icons.Outlined.PlayArrow,
                                            contentDescription = if (playerState.isPlaying) "Pause" else "Play",
                                            tint = CosmicColors.Background,
                                            modifier = Modifier.size(26.dp)
                                        )
                                    }
                                }
                            }

                            Slider(
                                value = playerState.progress,
                                onValueChange = onSeek,
                                modifier = Modifier.weight(1f),
                                colors = SliderDefaults.colors(
                                    thumbColor = CosmicColors.GoldBright,
                                    activeTrackColor = CosmicColors.Gold,
                                    inactiveTrackColor = CosmicColors.SurfaceElevated
                                )
                            )

                            Surface(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(50))
                                    .clickable { onCycleSpeed() },
                                shape = RoundedCornerShape(50),
                                color = CosmicColors.SurfaceElevated,
                                border = BorderStroke(1.dp, CosmicColors.BorderSubtle)
                            ) {
                                val speedLabel = when (playerState.speed) {
                                    1.25f -> "1.25×"
                                    1.5f -> "1.5×"
                                    else -> "1.0×"
                                }
                                Text(
                                    text = speedLabel,
                                    style = MaterialTheme.typography.labelMedium,
                                    color = CosmicColors.GoldBright,
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp)
                                )
                            }
                        }

                        if (active.transcript.isNotBlank()) {
                            Spacer(modifier = Modifier.height(12.dp))
                            Surface(
                                shape = RoundedCornerShape(14.dp),
                                color = CosmicColors.Background.copy(alpha = 0.6f),
                                border = BorderStroke(1.dp, CosmicColors.BorderMuted)
                            ) {
                                Column {
                                    Row(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .clickable { transcriptExpanded = !transcriptExpanded }
                                            .padding(horizontal = 14.dp, vertical = 10.dp),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Text(
                                            text = ui.voiceTranscriptLabel,
                                            style = MaterialTheme.typography.titleMedium,
                                            color = CosmicColors.GoldBright,
                                            fontSize = 13.5.sp
                                        )
                                        Icon(
                                            imageVector = if (transcriptExpanded) Icons.Outlined.ExpandLess else Icons.Outlined.ExpandMore,
                                            contentDescription = "Toggle transcript",
                                            tint = CosmicColors.Gold
                                        )
                                    }

                                    AnimatedVisibility(visible = transcriptExpanded) {
                                        Text(
                                            text = active.transcript,
                                            fontFamily = FontFamily.Serif,
                                            fontSize = 14.sp,
                                            lineHeight = 22.sp,
                                            color = CosmicColors.Ink.copy(alpha = 0.9f),
                                            modifier = Modifier.padding(start = 14.dp, end = 14.dp, bottom = 14.dp)
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        item {
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "${ui.voiceAllEpisodes} (${episodes.size})",
                style = MaterialTheme.typography.titleLarge,
                color = CosmicColors.Ink
            )
        }

        items(episodes, key = { it.id }) { ep ->
            val isSelected = active?.id == ep.id
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(16.dp))
                    .clickable { onSelectEpisode(ep) },
                shape = RoundedCornerShape(16.dp),
                color = if (isSelected) CosmicColors.SurfaceElevated else CosmicColors.Surface.copy(alpha = 0.9f),
                border = BorderStroke(
                    1.dp,
                    if (isSelected) CosmicColors.Gold else CosmicColors.BorderSubtle
                )
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = UiStrings.localizeCategory(ep.category, language).uppercase(),
                                style = MaterialTheme.typography.labelSmall,
                                color = CosmicColors.Gold
                            )
                            if (ep.isFromCloud) {
                                Spacer(modifier = Modifier.width(6.dp))
                                Icon(
                                    imageVector = Icons.Outlined.CloudDone,
                                    contentDescription = "Cloud recording",
                                    tint = CosmicColors.CosmicBlue,
                                    modifier = Modifier.size(13.dp)
                                )
                            }
                        }
                        Text(
                            text = ep.duration,
                            style = MaterialTheme.typography.labelSmall,
                            color = CosmicColors.GoldBright
                        )
                    }
                    Spacer(modifier = Modifier.height(5.dp))
                    Text(
                        text = ep.title,
                        fontFamily = FontFamily.Serif,
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 16.sp,
                        color = CosmicColors.Ink
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "${ep.description} · ${ep.date}",
                        style = MaterialTheme.typography.bodyMedium,
                        color = CosmicColors.Muted
                    )
                }
            }
        }
    }
}

@Composable
private fun EqualizerVisualizer(
    isPlaying: Boolean,
    modifier: Modifier = Modifier
) {
    var phase by remember { mutableFloatStateOf(0f) }

    LaunchedEffect(isPlaying) {
        if (!isPlaying) return@LaunchedEffect
        var lastNs = 0L
        while (true) {
            withFrameNanos { ns ->
                if (lastNs != 0L) {
                    val dt = ((ns - lastNs) / 1_000_000_000f).coerceAtMost(0.05f)
                    phase += dt * 7.5f
                }
                lastNs = ns
            }
        }
    }

    Canvas(modifier = modifier) {
        val barCount = 30
        val gap = 4.dp.toPx()
        val totalGap = gap * (barCount - 1)
        val barWidth = ((size.width - totalGap) / barCount).coerceAtLeast(3f)
        val maxH = size.height

        for (i in 0 until barCount) {
            val hFrac = if (isPlaying) {
                0.22f + 0.72f * abs(sin(phase + i * 0.48f)) * (0.65f + 0.35f * abs(sin(phase * 0.5f + i)))
            } else {
                0.14f + 0.16f * abs(sin(i * 0.55f))
            }
            val barH = (maxH * hFrac).coerceAtLeast(6f)
            val x = i * (barWidth + gap)
            val y = (maxH - barH) / 2f

            drawRoundRect(
                brush = Brush.verticalGradient(
                    colors = listOf(CosmicColors.GoldBright, CosmicColors.Copper)
                ),
                topLeft = Offset(x, y),
                size = Size(barWidth, barH),
                cornerRadius = CornerRadius(barWidth / 2f, barWidth / 2f)
            )
        }
    }
}
