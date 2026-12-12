package com.aftab.archive.ui.screens

import android.content.Intent
import android.net.Uri
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AutoAwesome
import androidx.compose.material.icons.outlined.Book
import androidx.compose.material.icons.outlined.Close
import androidx.compose.material.icons.outlined.PersonOutline
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.aftab.archive.data.AppLanguage
import com.aftab.archive.data.Essay
import com.aftab.archive.data.LocalizedUi
import com.aftab.archive.data.StarterData
import com.aftab.archive.data.UiStrings
import com.aftab.archive.ui.components.AkBookEmblem
import com.aftab.archive.ui.theme.CosmicColors
import kotlinx.coroutines.delay

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun HomeScreen(
    ui: LocalizedUi,
    language: AppLanguage,
    essays: List<Essay>,
    onExploreLibrary: () -> Unit,
    onAskAi: () -> Unit,
    onReplayIntro: () -> Unit,
    onOpenAbout: () -> Unit,
    onSelectDomain: (String) -> Unit,
    onOpenEssay: (Essay) -> Unit
) {
    var questionIdx by remember { mutableIntStateOf(0) }
    LaunchedEffect(Unit) {
        while (true) {
            delay(4500L)
            questionIdx = (questionIdx + 1) % ui.heroQuestions.size
        }
    }

    val universalEssays = remember(essays) {
        val featured = essays.filter { it.isUniversal }
        if (featured.isNotEmpty()) featured else essays.take(5)
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Hero Card
        item {
            Surface(
                shape = RoundedCornerShape(22.dp),
                color = CosmicColors.Surface.copy(alpha = 0.88f),
                border = BorderStroke(1.dp, CosmicColors.BorderSubtle)
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Surface(
                        shape = RoundedCornerShape(50),
                        color = CosmicColors.Gold.copy(alpha = 0.12f),
                        border = BorderStroke(1.dp, CosmicColors.Gold.copy(alpha = 0.35f))
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(7.dp)
                                    .clip(CircleShape)
                                    .background(CosmicColors.GoldBright)
                            )
                            Spacer(modifier = Modifier.width(7.dp))
                            Text(
                                text = ui.heroBadge,
                                style = MaterialTheme.typography.labelSmall,
                                color = CosmicColors.GoldBright,
                                letterSpacing = 1.sp
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(14.dp))

                    // Rotating Existential Question
                    AnimatedContent(
                        targetState = ui.heroQuestions[questionIdx % ui.heroQuestions.size],
                        transitionSpec = {
                            (fadeIn(tween(450)) + slideInVertically { it / 3 })
                                .togetherWith(fadeOut(tween(300)))
                        },
                        label = "rotatingQuestion"
                    ) { q ->
                        Text(
                            text = "“$q”",
                            fontFamily = FontFamily.Serif,
                            fontStyle = FontStyle.Italic,
                            fontSize = 14.5.sp,
                            lineHeight = 20.sp,
                            color = CosmicColors.Gold
                        )
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    Text(
                        text = ui.heroTitle,
                        fontFamily = FontFamily.Serif,
                        fontWeight = FontWeight.Bold,
                        fontSize = 30.sp,
                        lineHeight = 38.sp,
                        color = CosmicColors.Ink
                    )
                    Text(
                        text = ui.heroSubItalic,
                        fontFamily = FontFamily.Serif,
                        fontStyle = FontStyle.Italic,
                        fontSize = 17.sp,
                        color = CosmicColors.GoldBright
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    Text(
                        text = ui.heroLead,
                        style = MaterialTheme.typography.bodyMedium,
                        color = CosmicColors.Muted
                    )

                    Spacer(modifier = Modifier.height(14.dp))

                    // Inline Quote
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = CosmicColors.Background.copy(alpha = 0.65f),
                        border = BorderStroke(1.dp, CosmicColors.BorderMuted)
                    ) {
                        Text(
                            text = buildAnnotatedString {
                                append(ui.heroQuotePrefix)
                                withStyle(SpanStyle(color = CosmicColors.GoldBright, fontWeight = FontWeight.Medium)) {
                                    append(ui.heroQuoteHighlight)
                                }
                                append(ui.heroQuoteSuffix)
                            },
                            fontFamily = FontFamily.Serif,
                            fontSize = 13.5.sp,
                            lineHeight = 20.sp,
                            color = CosmicColors.Ink.copy(alpha = 0.9f),
                            modifier = Modifier.padding(14.dp)
                        )
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Button(
                            onClick = onExploreLibrary,
                            colors = ButtonDefaults.buttonColors(
                                containerColor = CosmicColors.Gold,
                                contentColor = CosmicColors.Background
                            ),
                            shape = RoundedCornerShape(12.dp),
                            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 10.dp)
                        ) {
                            Icon(Icons.Outlined.Book, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(ui.ctaExploreLibrary, fontWeight = FontWeight.SemiBold, fontSize = 13.sp)
                        }

                        OutlinedButton(
                            onClick = onAskAi,
                            border = BorderStroke(1.dp, CosmicColors.Gold.copy(alpha = 0.5f)),
                            colors = ButtonDefaults.outlinedButtonColors(contentColor = CosmicColors.GoldBright),
                            shape = RoundedCornerShape(12.dp),
                            contentPadding = PaddingValues(horizontal = 14.dp, vertical = 10.dp)
                        ) {
                            Icon(Icons.Outlined.AutoAwesome, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(ui.ctaAskAi, fontSize = 13.sp)
                        }

                        OutlinedButton(
                            onClick = onOpenAbout,
                            border = BorderStroke(1.dp, CosmicColors.BorderSubtle),
                            colors = ButtonDefaults.outlinedButtonColors(contentColor = CosmicColors.Ink),
                            shape = RoundedCornerShape(12.dp),
                            contentPadding = PaddingValues(horizontal = 14.dp, vertical = 10.dp)
                        ) {
                            Icon(Icons.Outlined.PersonOutline, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(ui.ctaAboutAk, fontSize = 13.sp)
                        }

                        OutlinedButton(
                            onClick = onReplayIntro,
                            border = BorderStroke(1.dp, CosmicColors.BorderMuted),
                            colors = ButtonDefaults.outlinedButtonColors(contentColor = CosmicColors.Muted),
                            shape = RoundedCornerShape(12.dp),
                            contentPadding = PaddingValues(horizontal = 12.dp, vertical = 10.dp)
                        ) {
                            Text(ui.ctaCosmicIntro, fontSize = 12.5.sp)
                        }
                    }
                }
            }
        }

        // Knowledge Domains
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = ui.domainsHeading,
                    style = MaterialTheme.typography.titleLarge,
                    color = CosmicColors.Ink
                )
                Text(
                    text = ui.allDomainsLink,
                    style = MaterialTheme.typography.labelMedium,
                    color = CosmicColors.Gold,
                    modifier = Modifier.clickable { onExploreLibrary() }
                )
            }

            Spacer(modifier = Modifier.height(10.dp))

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                StarterData.categories.forEach { domain ->
                    Surface(
                        modifier = Modifier
                            .clip(RoundedCornerShape(50))
                            .clickable { onSelectDomain(domain) },
                        shape = RoundedCornerShape(50),
                        color = CosmicColors.SurfaceElevated,
                        border = BorderStroke(1.dp, CosmicColors.BorderSubtle)
                    ) {
                        Text(
                            text = UiStrings.localizeCategory(domain, language),
                            style = MaterialTheme.typography.bodyMedium,
                            color = CosmicColors.Ink,
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp)
                        )
                    }
                }
            }
        }

        // Featured Universal Essays Header
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = ui.universalHeading,
                    style = MaterialTheme.typography.titleLarge,
                    color = CosmicColors.Ink
                )
                Text(
                    text = ui.openLibraryLink,
                    style = MaterialTheme.typography.labelMedium,
                    color = CosmicColors.Gold,
                    modifier = Modifier.clickable { onExploreLibrary() }
                )
            }
        }

        items(universalEssays, key = { it.id }) { essay ->
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(18.dp))
                    .clickable { onOpenEssay(essay) },
                shape = RoundedCornerShape(18.dp),
                color = CosmicColors.Surface.copy(alpha = 0.90f),
                border = BorderStroke(1.dp, CosmicColors.BorderSubtle)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = UiStrings.localizeCategory(essay.category, language).uppercase(),
                            style = MaterialTheme.typography.labelSmall,
                            color = CosmicColors.Gold,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            modifier = Modifier.weight(1f)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Surface(
                            shape = RoundedCornerShape(50),
                            color = CosmicColors.Copper.copy(alpha = 0.16f),
                            border = BorderStroke(1.dp, CosmicColors.Copper.copy(alpha = 0.4f))
                        ) {
                            Text(
                                text = UiStrings.localizeStatus(essay.status, language),
                                style = MaterialTheme.typography.labelSmall,
                                color = CosmicColors.GoldBright,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = essay.title(language),
                        style = MaterialTheme.typography.titleLarge,
                        color = CosmicColors.Ink
                    )

                    val summary = essay.summary(language)
                    if (summary.isNotBlank()) {
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = summary,
                            style = MaterialTheme.typography.bodyMedium,
                            color = CosmicColors.Muted,
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
            }
        }

        // Existential Manifesto Card
        item {
            Surface(
                shape = RoundedCornerShape(20.dp),
                color = CosmicColors.SurfaceElevated.copy(alpha = 0.92f),
                border = BorderStroke(1.dp, CosmicColors.Gold.copy(alpha = 0.42f))
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            Brush.linearGradient(
                                colors = listOf(
                                    CosmicColors.DeepCopper.copy(alpha = 0.35f),
                                    CosmicColors.Surface.copy(alpha = 0.95f)
                                )
                            )
                        )
                        .padding(20.dp)
                ) {
                    Column {
                        Text(
                            text = ui.manifestoKicker,
                            style = MaterialTheme.typography.labelMedium,
                            color = CosmicColors.Gold
                        )
                        Spacer(modifier = Modifier.height(10.dp))
                        Text(
                            text = buildAnnotatedString {
                                append(ui.manifestoPrefix)
                                withStyle(
                                    SpanStyle(
                                        color = CosmicColors.GoldBright,
                                        fontStyle = FontStyle.Italic,
                                        fontWeight = FontWeight.SemiBold
                                    )
                                ) {
                                    append(ui.manifestoHighlight)
                                }
                                append(ui.manifestoSuffix)
                            },
                            fontFamily = FontFamily.Serif,
                            fontSize = 16.sp,
                            lineHeight = 24.sp,
                            color = CosmicColors.Ink
                        )
                        Spacer(modifier = Modifier.height(14.dp))
                        HorizontalDivider(color = CosmicColors.BorderSubtle)
                        Spacer(modifier = Modifier.height(10.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = ui.manifestoAuthor,
                                fontFamily = FontFamily.Serif,
                                fontWeight = FontWeight.SemiBold,
                                color = CosmicColors.GoldBright,
                                fontSize = 13.sp
                            )
                            Text(
                                text = ui.manifestoFooter,
                                style = MaterialTheme.typography.labelSmall,
                                color = CosmicColors.Muted
                            )
                        }
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun AboutAftabDialog(
    ui: LocalizedUi,
    onDismiss: () -> Unit
) {
    val context = LocalContext.current
    fun openUrl(url: String) {
        runCatching {
            context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url)))
        }
    }

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Surface(
            modifier = Modifier
                .fillMaxSize()
                .padding(12.dp),
            shape = RoundedCornerShape(24.dp),
            color = CosmicColors.Surface,
            border = BorderStroke(1.dp, CosmicColors.Gold.copy(alpha = 0.45f))
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(18.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = ui.aboutKicker,
                            style = MaterialTheme.typography.labelSmall,
                            color = CosmicColors.Gold
                        )
                        Text(
                            text = ui.aboutHeading,
                            style = MaterialTheme.typography.headlineMedium,
                            color = CosmicColors.Ink
                        )
                    }
                    IconButton(onClick = onDismiss) {
                        Icon(Icons.Outlined.Close, contentDescription = "Close", tint = CosmicColors.Ink)
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))

                // Emblem + Identity
                Row(verticalAlignment = Alignment.CenterVertically) {
                    AkBookEmblem(size = 82.dp, showAstrolabeRing = true)
                    Spacer(modifier = Modifier.width(14.dp))
                    Column {
                        Text(
                            text = "Aftab Khan",
                            fontFamily = FontFamily.Serif,
                            fontWeight = FontWeight.Bold,
                            fontSize = 21.sp,
                            color = CosmicColors.IvoryGold
                        )
                        Spacer(modifier = Modifier.height(3.dp))
                        Text(
                            text = ui.aboutRoleLine,
                            style = MaterialTheme.typography.bodyMedium,
                            fontSize = 12.5.sp,
                            color = CosmicColors.Gold
                        )
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Verified Credentials Pills Grid
                Text(
                    text = ui.aboutCredentialsHeading,
                    style = MaterialTheme.typography.labelSmall,
                    color = CosmicColors.Gold
                )
                Spacer(modifier = Modifier.height(8.dp))
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(7.dp),
                    verticalArrangement = Arrangement.spacedBy(7.dp)
                ) {
                    ui.aboutCredentials.forEach { cred ->
                        Surface(
                            shape = RoundedCornerShape(50),
                            color = CosmicColors.SurfaceElevated,
                            border = BorderStroke(1.dp, CosmicColors.Gold.copy(alpha = 0.35f))
                        ) {
                            Text(
                                text = cred,
                                fontSize = 11.5.sp,
                                fontWeight = FontWeight.Medium,
                                color = CosmicColors.GoldBright,
                                modifier = Modifier.padding(horizontal = 11.dp, vertical = 6.dp)
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Signature Creeds
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = CosmicColors.Background.copy(alpha = 0.72f),
                    border = BorderStroke(1.dp, CosmicColors.BorderSubtle)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = ui.aboutCreed1,
                            fontFamily = FontFamily.Serif,
                            fontWeight = FontWeight.Bold,
                            fontSize = 15.5.sp,
                            color = CosmicColors.IvoryGold
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = ui.aboutCreed2,
                            fontFamily = FontFamily.Serif,
                            fontStyle = FontStyle.Italic,
                            fontSize = 14.sp,
                            color = CosmicColors.Gold
                        )
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // The Unscripted Path Narrative
                Surface(
                    shape = RoundedCornerShape(18.dp),
                    color = CosmicColors.Background.copy(alpha = 0.65f),
                    border = BorderStroke(1.dp, CosmicColors.BorderMuted)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = ui.aboutPathHeading,
                            style = MaterialTheme.typography.labelMedium,
                            color = CosmicColors.Gold
                        )
                        Spacer(modifier = Modifier.height(10.dp))
                        Text(
                            text = ui.aboutPathPara1,
                            style = MaterialTheme.typography.bodyMedium,
                            color = CosmicColors.Ink,
                            lineHeight = 21.sp
                        )
                        Spacer(modifier = Modifier.height(10.dp))
                        Text(
                            text = ui.aboutPathPara2,
                            style = MaterialTheme.typography.bodyMedium,
                            color = CosmicColors.Ink.copy(alpha = 0.92f),
                            lineHeight = 21.sp
                        )
                        Spacer(modifier = Modifier.height(10.dp))
                        Text(
                            text = ui.aboutPathPara3,
                            style = MaterialTheme.typography.bodyMedium,
                            color = CosmicColors.Muted,
                            lineHeight = 21.sp
                        )
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Illuminated Shayari / Personal Verse Card
                Surface(
                    shape = RoundedCornerShape(18.dp),
                    color = CosmicColors.SurfaceElevated,
                    border = BorderStroke(1.2.dp, CosmicColors.Gold.copy(alpha = 0.55f))
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(
                                Brush.linearGradient(
                                    colors = listOf(
                                        CosmicColors.DeepCopper.copy(alpha = 0.36f),
                                        CosmicColors.Surface.copy(alpha = 0.96f)
                                    )
                                )
                            )
                            .padding(18.dp)
                    ) {
                        Column {
                            Text(
                                text = "✦ ${ui.aboutShayariHeading}",
                                style = MaterialTheme.typography.labelMedium,
                                color = CosmicColors.GoldBright
                            )
                            Spacer(modifier = Modifier.height(10.dp))
                            Text(
                                text = ui.aboutShayariVerse,
                                fontFamily = FontFamily.Serif,
                                fontStyle = FontStyle.Italic,
                                fontSize = 14.5.sp,
                                lineHeight = 23.sp,
                                color = CosmicColors.IvoryGold
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Digital Legacy Charter
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = CosmicColors.SurfaceElevated,
                    border = BorderStroke(1.dp, CosmicColors.BorderMuted)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = ui.aboutCharterKicker,
                            style = MaterialTheme.typography.labelSmall,
                            color = CosmicColors.Gold
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = ui.aboutCharterHeading,
                            style = MaterialTheme.typography.titleLarge,
                            color = CosmicColors.Ink
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = ui.aboutCharterBody,
                            style = MaterialTheme.typography.bodyMedium,
                            color = CosmicColors.Muted
                        )
                    }
                }

                Spacer(modifier = Modifier.height(18.dp))

                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Button(
                        onClick = { openUrl("https://aftabkhanldh.github.io/aftab-khan/") },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = CosmicColors.Gold,
                            contentColor = CosmicColors.Background
                        ),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text(ui.aboutPortfolio, fontWeight = FontWeight.SemiBold)
                    }
                    OutlinedButton(
                        onClick = { openUrl("https://github.com/aftabkhanldh") },
                        border = BorderStroke(1.dp, CosmicColors.BorderSubtle),
                        colors = ButtonDefaults.outlinedButtonColors(contentColor = CosmicColors.Ink),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text(ui.aboutGithub)
                    }
                    OutlinedButton(
                        onClick = { openUrl("https://www.instagram.com/aftab.khan.in/") },
                        border = BorderStroke(1.dp, CosmicColors.BorderSubtle),
                        colors = ButtonDefaults.outlinedButtonColors(contentColor = CosmicColors.Ink),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text(ui.aboutInstagram)
                    }
                    OutlinedButton(
                        onClick = { openUrl("mailto:help.24x7.ak@gmail.com") },
                        border = BorderStroke(1.dp, CosmicColors.BorderSubtle),
                        colors = ButtonDefaults.outlinedButtonColors(contentColor = CosmicColors.Ink),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text(ui.aboutEmail)
                    }
                }
            }
        }
    }
}
