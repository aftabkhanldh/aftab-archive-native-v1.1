package com.aftab.archive.ui.components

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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.aftab.archive.data.AppLanguage
import com.aftab.archive.data.ArchiveTab
import com.aftab.archive.data.LocalizedUi
import com.aftab.archive.ui.theme.CosmicColors

@Composable
fun ArchiveTopBar(
    ui: LocalizedUi,
    language: AppLanguage,
    batterySaver: Boolean,
    onToggleLanguage: () -> Unit,
    onToggleBatterySaver: () -> Unit,
    onOpenAbout: () -> Unit,
    onLogoClick: () -> Unit
) {
    Surface(
        color = CosmicColors.Background.copy(alpha = 0.88f)
    ) {
        Column {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .statusBarsPadding()
                    .padding(horizontal = 12.dp, vertical = 9.dp),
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
                    AkBookEmblem(size = 38.dp, showAstrolabeRing = true)
                    Spacer(modifier = Modifier.width(9.dp))
                    Column {
                        Text(
                            text = ui.appTitle,
                            fontFamily = FontFamily.Serif,
                            fontWeight = FontWeight.Bold,
                            fontSize = 15.5.sp,
                            color = CosmicColors.Ink,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Text(
                            text = ui.appSubtitle,
                            style = MaterialTheme.typography.labelSmall,
                            color = CosmicColors.Gold.copy(alpha = 0.85f),
                            letterSpacing = 1.1.sp,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }

                Spacer(modifier = Modifier.width(6.dp))

                Row(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // Instant Language Toggle: EN / हिं
                    Surface(
                        modifier = Modifier
                            .height(34.dp)
                            .clip(RoundedCornerShape(50))
                            .clickable { onToggleLanguage() },
                        shape = RoundedCornerShape(50),
                        color = CosmicColors.SurfaceElevated,
                        border = BorderStroke(1.dp, CosmicColors.Gold.copy(alpha = 0.45f))
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 9.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "EN",
                                fontSize = 11.sp,
                                fontWeight = if (language == AppLanguage.EN) FontWeight.Bold else FontWeight.Normal,
                                color = if (language == AppLanguage.EN) CosmicColors.GoldBright else CosmicColors.Muted
                            )
                            Text(
                                text = " / ",
                                fontSize = 11.sp,
                                color = CosmicColors.Muted.copy(alpha = 0.6f)
                            )
                            Text(
                                text = "हिं",
                                fontSize = 11.sp,
                                fontWeight = if (language == AppLanguage.HI) FontWeight.Bold else FontWeight.Normal,
                                color = if (language == AppLanguage.HI) CosmicColors.GoldBright else CosmicColors.Muted
                            )
                        }
                    }

                    // Battery Saver Starfield Toggle
                    Surface(
                        modifier = Modifier
                            .size(34.dp)
                            .clip(CircleShape)
                            .clickable { onToggleBatterySaver() },
                        shape = CircleShape,
                        color = if (batterySaver) CosmicColors.Surface else CosmicColors.SurfaceElevated,
                        border = BorderStroke(
                            1.dp,
                            if (batterySaver) CosmicColors.BorderMuted else CosmicColors.Gold.copy(alpha = 0.55f)
                        )
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Text(
                                text = "✦",
                                fontSize = 14.sp,
                                color = if (batterySaver) CosmicColors.Muted else CosmicColors.GoldBright
                            )
                        }
                    }

                    // About AK button
                    Surface(
                        modifier = Modifier
                            .height(34.dp)
                            .clip(RoundedCornerShape(50))
                            .clickable { onOpenAbout() },
                        shape = RoundedCornerShape(50),
                        color = CosmicColors.SurfaceElevated,
                        border = BorderStroke(1.dp, CosmicColors.BorderSubtle)
                    ) {
                        Box(
                            contentAlignment = Alignment.Center,
                            modifier = Modifier.padding(horizontal = 10.dp)
                        ) {
                            Text(
                                text = "AK",
                                fontFamily = FontFamily.Serif,
                                fontWeight = FontWeight.Bold,
                                fontSize = 12.sp,
                                color = CosmicColors.Gold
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
    ui: LocalizedUi,
    currentTab: ArchiveTab,
    onSelectTab: (ArchiveTab) -> Unit
) {
    Surface(
        color = CosmicColors.Surface.copy(alpha = 0.96f)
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
                    val (label, icon: ImageVector) = when (tab) {
                        ArchiveTab.HOME -> ui.navHome to Icons.Outlined.Home
                        ArchiveTab.LIBRARY -> ui.navLibrary to Icons.Outlined.Book
                        ArchiveTab.GALLERY -> ui.navGallery to Icons.Outlined.Collections
                        ArchiveTab.VOICE -> ui.navVoice to Icons.Outlined.GraphicEq
                        ArchiveTab.AI -> ui.navAi to Icons.Outlined.AutoAwesome
                        ArchiveTab.CONNECT -> ui.navConnect to Icons.Outlined.ChatBubbleOutline
                    }

                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .clip(RoundedCornerShape(12.dp))
                            .background(
                                if (selected) CosmicColors.Gold.copy(alpha = 0.14f) else Color.Transparent
                            )
                            .clickable { onSelectTab(tab) }
                            .padding(vertical = 6.dp, horizontal = 2.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Icon(
                            imageVector = icon,
                            contentDescription = label,
                            tint = if (selected) CosmicColors.Gold else CosmicColors.Muted,
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = label,
                            fontSize = 10.sp,
                            fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Normal,
                            color = if (selected) CosmicColors.GoldBright else CosmicColors.Muted,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
            }
        }
    }
}
