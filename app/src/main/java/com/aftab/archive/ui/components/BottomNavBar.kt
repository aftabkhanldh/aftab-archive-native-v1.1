package com.aftab.archive.ui.components

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AutoAwesome
import androidx.compose.material.icons.outlined.Book
import androidx.compose.material.icons.outlined.ChatBubbleOutline
import androidx.compose.material.icons.outlined.Collections
import androidx.compose.material.icons.outlined.GraphicEq
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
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
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.aftab.archive.data.ArchiveTab
import com.aftab.archive.ui.theme.CosmicColors

@Composable
fun ArchiveTopBar(
    batterySaver: Boolean,
    onToggleBatterySaver: () -> Unit,
    onOpenAbout: () -> Unit,
    onLogoClick: () -> Unit
) {
    // Live diagonal golden light-sheen sweep across the brand wordmark
    val infinite = rememberInfiniteTransition(label = "brandSheen")
    val sheenPos by infinite.animateFloat(
        initialValue = -0.3f,
        targetValue = 1.4f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 4200, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "sheenPos"
    )

    val wordmarkBrush = Brush.linearGradient(
        colorStops = arrayOf(
            0.0f to CosmicColors.Gold,
            (sheenPos - 0.14f).coerceIn(0f, 1f) to CosmicColors.Gold,
            sheenPos.coerceIn(0f, 1f) to CosmicColors.IvoryGold,
            (sheenPos + 0.14f).coerceIn(0f, 1f) to CosmicColors.GoldBright,
            1.0f to CosmicColors.Copper
        ),
        start = Offset(0f, 0f),
        end = Offset(420f, 90f)
    )

    Surface(
        color = CosmicColors.DeepObsidian.copy(alpha = 0.78f)
    ) {
        Column {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .statusBarsPadding()
                    .padding(horizontal = 14.dp, vertical = 9.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    modifier = Modifier
                        .weight(1f)
                        .clip(RoundedCornerShape(12.dp))
                        .clickable { onLogoClick() }
                        .padding(vertical = 2.dp, horizontal = 2.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    AftabArchiveLogo(size = 40.dp, animatePulse = !batterySaver)
                    Spacer(modifier = Modifier.width(10.dp))
                    Column {
                        Text(
                            text = "The Aftab Archive",
                            style = TextStyle(
                                fontFamily = FontFamily.Serif,
                                fontWeight = FontWeight.Bold,
                                fontSize = 16.sp,
                                brush = wordmarkBrush
                            ),
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(5.dp)
                        ) {
                            Text(
                                text = "INTELLECTUAL LEGACY",
                                style = MaterialTheme.typography.labelSmall,
                                color = CosmicColors.Gold.copy(alpha = 0.85f),
                                letterSpacing = 1.2.sp,
                                maxLines = 1
                            )
                            Text(
                                text = "✦",
                                fontSize = 9.sp,
                                color = CosmicColors.IvoryGold.copy(alpha = 0.85f)
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.width(8.dp))

                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // Battery Saver Starfield Toggle
                    Surface(
                        modifier = Modifier
                            .size(36.dp)
                            .clip(CircleShape)
                            .clickable { onToggleBatterySaver() },
                        shape = CircleShape,
                        color = if (batterySaver) CosmicColors.Surface else CosmicColors.SurfaceElevated,
                        border = BorderStroke(
                            1.dp,
                            if (batterySaver) CosmicColors.BorderMuted else CosmicColors.Gold.copy(alpha = 0.6f)
                        )
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Text(
                                text = "✦",
                                fontSize = 15.sp,
                                color = if (batterySaver) CosmicColors.Muted else CosmicColors.IvoryGold
                            )
                        }
                    }

                    // About AK button
                    Surface(
                        modifier = Modifier
                            .height(36.dp)
                            .clip(RoundedCornerShape(50))
                            .clickable { onOpenAbout() },
                        shape = RoundedCornerShape(50),
                        color = CosmicColors.SurfaceElevated,
                        border = BorderStroke(1.dp, CosmicColors.BorderSubtle)
                    ) {
                        Box(
                            contentAlignment = Alignment.Center,
                            modifier = Modifier.padding(horizontal = 12.dp)
                        ) {
                            Text(
                                text = "AK",
                                fontFamily = FontFamily.Serif,
                                fontWeight = FontWeight.Bold,
                                fontSize = 12.sp,
                                color = CosmicColors.GoldBright
                            )
                        }
                    }
                }
            }
            HorizontalDivider(color = CosmicColors.BorderSubtle, thickness = 0.7.dp)
        }
    }
}

@Composable
fun CosmicBottomNavBar(
    currentTab: ArchiveTab,
    onSelectTab: (ArchiveTab) -> Unit
) {
    Surface(
        color = CosmicColors.DeepObsidian.copy(alpha = 0.88f)
    ) {
        Column(modifier = Modifier.navigationBarsPadding()) {
            HorizontalDivider(color = CosmicColors.BorderSubtle, thickness = 0.8.dp)
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 4.dp, vertical = 6.dp),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {
                ArchiveTab.entries.forEach { tab ->
                    val selected = tab == currentTab
                    val icon: ImageVector = when (tab) {
                        ArchiveTab.HOME -> Icons.Outlined.Home
                        ArchiveTab.LIBRARY -> Icons.Outlined.Book
                        ArchiveTab.GALLERY -> Icons.Outlined.Collections
                        ArchiveTab.VOICE -> Icons.Outlined.GraphicEq
                        ArchiveTab.AI -> Icons.Outlined.AutoAwesome
                        ArchiveTab.CONNECT -> Icons.Outlined.ChatBubbleOutline
                    }

                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .clip(RoundedCornerShape(12.dp))
                            .background(
                                if (selected) CosmicColors.Gold.copy(alpha = 0.16f) else Color.Transparent
                            )
                            .clickable { onSelectTab(tab) }
                            .padding(vertical = 6.dp, horizontal = 2.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Icon(
                            imageVector = icon,
                            contentDescription = tab.label,
                            tint = if (selected) CosmicColors.GoldBright else CosmicColors.Muted,
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = tab.label,
                            fontSize = 10.sp,
                            fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Normal,
                            color = if (selected) CosmicColors.IvoryGold else CosmicColors.Muted,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
            }
        }
    }
}
