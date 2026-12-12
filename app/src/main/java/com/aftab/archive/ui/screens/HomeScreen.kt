package com.aftab.archive.ui.screens

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowForward
import androidx.compose.material.icons.outlined.AutoAwesome
import androidx.compose.material.icons.outlined.Close
import androidx.compose.material.icons.outlined.ContentCopy
import androidx.compose.material.icons.outlined.Email
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.PlayCircleOutline
import androidx.compose.material.icons.outlined.Public
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.withFrameNanos
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.aftab.archive.data.AboutContent
import com.aftab.archive.data.AboutLang
import com.aftab.archive.data.ContentMode
import com.aftab.archive.data.Essay
import com.aftab.archive.data.StarterData
import com.aftab.archive.data.StoryChapter
import com.aftab.archive.ui.components.AftabArchiveLogo
import com.aftab.archive.ui.components.CosmicSkyBackdrop
import com.aftab.archive.ui.theme.CosmicColors
import kotlinx.coroutines.delay
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin
import kotlin.random.Random

private data class SparkBurst(
    val x: Float,
    val y: Float,
    val vx: Float,
    val vy: Float,
    val life: Float,
    val maxLife: Float,
    val size: Float,
    val color: Color
)

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun HomeScreen(
    essays: List<Essay>,
    batterySaver: Boolean,
    onExploreLibrary: () -> Unit,
    onAskAi: () -> Unit,
    onReplayIntro: () -> Unit,
    onOpenAbout: () -> Unit,
    onSelectDomain: (String) -> Unit,
    onOpenEssay: (Essay) -> Unit
) {
    val questions = remember { StarterData.heroQuestions }
    var questionIndex by remember { mutableIntStateOf(0) }

    LaunchedEffect(batterySaver, questions.size) {
        if (questions.isEmpty()) return@LaunchedEffect
        while (true) {
            delay(if (batterySaver) 6500L else 4300L)
            questionIndex = (questionIndex + 1) % questions.size
        }
    }

    val infinite = rememberInfiniteTransition(label = "homePulse")
    val liveDotAlpha by infinite.animateFloat(
        initialValue = 0.35f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(1200, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "liveDot"
    )
    val ctaShimmer by infinite.animateFloat(
        initialValue = -0.35f,
        targetValue = 1.35f,
        animationSpec = infiniteRepeatable(
            animation = tween(3200, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "ctaShimmer"
    )

    val universalEssays = remember(essays) {
        val uni = essays.filter { it.isUniversal }
        if (uni.isNotEmpty()) uni.take(5) else essays.take(5)
    }

    val domains = remember { StarterData.categories.filter { it != "All" } }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Hero Obsidian-Glass Card
        item {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(24.dp))
                    .background(CosmicColors.Surface)
                    .background(
                        Brush.radialGradient(
                            colors = listOf(
                                CosmicColors.Copper.copy(alpha = 0.22f),
                                Color.Transparent
                            ),
                            center = Offset(120f, 60f),
                            radius = 520f
                        )
                    )
                    .border(1.dp, CosmicColors.BorderSubtle, RoundedCornerShape(24.dp))
                    .padding(20.dp)
            ) {
                Column {
                    // Live archive badge
                    Surface(
                        shape = RoundedCornerShape(50),
                        color = CosmicColors.DeepObsidian.copy(alpha = 0.72f),
                        border = BorderStroke(1.dp, CosmicColors.Gold.copy(alpha = 0.42f))
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(7.dp)
                                    .clip(CircleShape)
                                    .background(
                                        CosmicColors.GoldBright.copy(
                                            alpha = if (batterySaver) 0.9f else liveDotAlpha
                                        )
                                    )
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "THE AFTAB ARCHIVE · LIVING ARCHIVE",
                                style = MaterialTheme.typography.labelSmall,
                                color = CosmicColors.GoldBright,
                                letterSpacing = 1.sp
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(14.dp))

                    Text(
                        text = "एक दिमाग़। एक ब्रह्मांड।",
                        fontFamily = FontFamily.Serif,
                        fontWeight = FontWeight.Bold,
                        fontSize = 27.sp,
                        lineHeight = 35.sp,
                        color = CosmicColors.IvoryGold
                    )

                    Spacer(modifier = Modifier.height(4.dp))

                    Text(
                        text = "A Mind · A Universe · An Everlasting Archive",
                        fontFamily = FontFamily.Serif,
                        fontStyle = FontStyle.Italic,
                        fontSize = 14.sp,
                        color = CosmicColors.Gold
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    Text(
                        text = "AFTAB KHAN · INDEPENDENT THINKER · COSMOLOGY, MIND & PHILOSOPHY",
                        style = MaterialTheme.typography.labelSmall,
                        color = CosmicColors.Muted,
                        letterSpacing = 0.8.sp
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    Text(
                        text = "Yahan woh sawal, notes, cosmic tasveerein aur aawaazein mehfooz hain jo waqt aur shor se pare hain — taaki har khoji bina darr ke soch sake.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = CosmicColors.Ink.copy(alpha = 0.88f),
                        lineHeight = 21.sp
                    )

                    Spacer(modifier = Modifier.height(14.dp))

                    // Auto-cycling Universal Question ticker
                    Surface(
                        shape = RoundedCornerShape(16.dp),
                        color = CosmicColors.DeepObsidian.copy(alpha = 0.72f),
                        border = BorderStroke(1.dp, CosmicColors.Gold.copy(alpha = 0.3f))
                    ) {
                        Column(modifier = Modifier.padding(14.dp)) {
                            Text(
                                text = "✦ EXISTENTIAL QUESTION IN ORBIT",
                                style = MaterialTheme.typography.labelSmall,
                                color = CosmicColors.Gold,
                                letterSpacing = 1.sp
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            AnimatedContent(
                                targetState = questions.getOrElse(questionIndex) { "" },
                                transitionSpec = {
                                    (fadeIn(tween(450)) + slideInVertically { it / 3 })
                                        .togetherWith(fadeOut(tween(320)) + slideOutVertically { -it / 3 })
                                },
                                label = "heroQuestion"
                            ) { q ->
                                Text(
                                    text = "“$q”",
                                    fontFamily = FontFamily.Serif,
                                    fontStyle = FontStyle.Italic,
                                    fontSize = 15.sp,
                                    lineHeight = 22.sp,
                                    color = CosmicColors.Ink
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    // Primary + Secondary CTA Row
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Button(
                            onClick = onExploreLibrary,
                            modifier = Modifier.weight(1.15f),
                            shape = RoundedCornerShape(50),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = CosmicColors.Gold,
                                contentColor = CosmicColors.DeepObsidian
                            ),
                            contentPadding = PaddingValues(vertical = 12.dp, horizontal = 14.dp)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Text(
                                        text = "Explore Library",
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 13.5.sp
                                    )
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Icon(
                                        imageVector = Icons.AutoMirrored.Outlined.ArrowForward,
                                        contentDescription = null,
                                        modifier = Modifier.size(16.dp)
                                    )
                                }
                                if (!batterySaver) {
                                    Canvas(modifier = Modifier.matchParentSize()) {
                                        val sx = size.width * ctaShimmer
                                        drawLine(
                                            color = Color.White.copy(alpha = 0.25f),
                                            start = Offset(sx - 18f, 0f),
                                            end = Offset(sx + 10f, size.height),
                                            strokeWidth = 10f
                                        )
                                    }
                                }
                            }
                        }

                        OutlinedButton(
                            onClick = onAskAi,
                            modifier = Modifier.weight(0.95f),
                            shape = RoundedCornerShape(50),
                            border = BorderStroke(1.dp, CosmicColors.Gold.copy(alpha = 0.55f)),
                            colors = ButtonDefaults.outlinedButtonColors(
                                contentColor = CosmicColors.GoldBright
                            ),
                            contentPadding = PaddingValues(vertical = 12.dp, horizontal = 12.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.AutoAwesome,
                                contentDescription = null,
                                modifier = Modifier.size(15.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = "Ask Aftab AI",
                                fontWeight = FontWeight.SemiBold,
                                fontSize = 13.sp
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    // About AK + Cosmic Intro Replay Row
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Surface(
                            modifier = Modifier
                                .weight(1f)
                                .clip(RoundedCornerShape(50))
                                .clickable { onOpenAbout() },
                            shape = RoundedCornerShape(50),
                            color = CosmicColors.SurfaceElevated,
                            border = BorderStroke(1.dp, CosmicColors.BorderSubtle)
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 9.dp),
                                horizontalArrangement = Arrangement.Center,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    imageVector = Icons.Outlined.Person,
                                    contentDescription = null,
                                    tint = CosmicColors.GoldBright,
                                    modifier = Modifier.size(15.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = "About AK",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = CosmicColors.Ink,
                                    fontWeight = FontWeight.SemiBold
                                )
                            }
                        }

                        Surface(
                            modifier = Modifier
                                .weight(1f)
                                .clip(RoundedCornerShape(50))
                                .clickable { onReplayIntro() },
                            shape = RoundedCornerShape(50),
                            color = CosmicColors.DeepObsidian.copy(alpha = 0.72f),
                            border = BorderStroke(1.dp, CosmicColors.Gold.copy(alpha = 0.42f))
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 9.dp),
                                horizontalArrangement = Arrangement.Center,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    imageVector = Icons.Outlined.PlayCircleOutline,
                                    contentDescription = null,
                                    tint = CosmicColors.Gold,
                                    modifier = Modifier.size(15.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = "✦ Cosmic Intro",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = CosmicColors.GoldBright,
                                    fontWeight = FontWeight.SemiBold
                                )
                            }
                        }
                    }
                }
            }
        }

        // Knowledge Domains
        item {
            Column {
                Text(
                    text = "KNOWLEDGE DOMAINS",
                    style = MaterialTheme.typography.labelSmall,
                    color = CosmicColors.Gold,
                    letterSpacing = 1.2.sp
                )
                Spacer(modifier = Modifier.height(6.dp))
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    domains.forEach { domain ->
                        Surface(
                            modifier = Modifier
                                .clip(RoundedCornerShape(50))
                                .clickable { onSelectDomain(domain) },
                            shape = RoundedCornerShape(50),
                            color = CosmicColors.Surface,
                            border = BorderStroke(1.dp, CosmicColors.BorderSubtle)
                        ) {
                            Text(
                                text = "✦ $domain",
                                style = MaterialTheme.typography.bodyMedium,
                                fontSize = 12.5.sp,
                                color = CosmicColors.Ink,
                                modifier = Modifier.padding(horizontal = 13.dp, vertical = 7.dp)
                            )
                        }
                    }
                }
            }
        }

        // Featured Universal Essays Header
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Bottom
            ) {
                Column {
                    Text(
                        text = "UNIVERSAL QUESTIONS",
                        style = MaterialTheme.typography.labelSmall,
                        color = CosmicColors.Gold,
                        letterSpacing = 1.2.sp
                    )
                    Text(
                        text = "Featured Essays",
                        style = MaterialTheme.typography.titleLarge,
                        color = CosmicColors.Ink
                    )
                }
                Text(
                    text = "All ${essays.size} →",
                    style = MaterialTheme.typography.labelMedium,
                    color = CosmicColors.GoldBright,
                    modifier = Modifier
                        .clip(RoundedCornerShape(50))
                        .clickable { onExploreLibrary() }
                        .padding(horizontal = 8.dp, vertical = 4.dp)
                )
            }
        }

        itemsIndexed(universalEssays, key = { _, e -> e.id }) { _, essay ->
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(18.dp))
                    .clickable { onOpenEssay(essay) },
                shape = RoundedCornerShape(18.dp),
                color = CosmicColors.Surface,
                border = BorderStroke(1.dp, CosmicColors.BorderSubtle)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = essay.category.uppercase(),
                            style = MaterialTheme.typography.labelSmall,
                            color = CosmicColors.Gold
                        )
                        Text(
                            text = "${essay.readTime} · ${essay.date}",
                            style = MaterialTheme.typography.labelSmall,
                            color = CosmicColors.Muted
                        )
                    }
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = essay.title(ContentMode.DEFAULT),
                        fontFamily = FontFamily.Serif,
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 17.sp,
                        lineHeight = 23.sp,
                        color = CosmicColors.IvoryGold
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = essay.summary(ContentMode.DEFAULT),
                        style = MaterialTheme.typography.bodyMedium,
                        color = CosmicColors.Ink.copy(alpha = 0.85f),
                        maxLines = 3,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
        }

        // Manifesto Card
        item {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(22.dp))
                    .background(CosmicColors.Surface)
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(
                                CosmicColors.DeepCopper.copy(alpha = 0.34f),
                                Color.Transparent
                            )
                        )
                    )
                    .border(1.dp, CosmicColors.Gold.copy(alpha = 0.42f), RoundedCornerShape(22.dp))
                    .padding(18.dp)
            ) {
                Column {
                    Text(
                        text = "✦ ARCHIVE MANIFESTO",
                        style = MaterialTheme.typography.labelSmall,
                        color = CosmicColors.Gold,
                        letterSpacing = 1.2.sp
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "“Main yeh archive kisi algorithm ki race jeetne ke liye nahi bana raha — balki isliye ki sach puchhne ki himmat aur khoj ka silsila zinda rahe.”",
                        fontFamily = FontFamily.Serif,
                        fontStyle = FontStyle.Italic,
                        fontSize = 15.5.sp,
                        lineHeight = 24.sp,
                        color = CosmicColors.Ink
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "— Aftab Khan",
                            style = MaterialTheme.typography.labelMedium,
                            color = CosmicColors.GoldBright
                        )
                        Text(
                            text = "Read Aftab's Story →",
                            style = MaterialTheme.typography.labelMedium,
                            color = CosmicColors.Gold,
                            modifier = Modifier
                                .clip(RoundedCornerShape(50))
                                .clickable { onOpenAbout() }
                                .padding(horizontal = 8.dp, vertical = 4.dp)
                        )
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun AboutAftabDialog(
    aboutLang: AboutLang,
    onAboutLangChange: (AboutLang) -> Unit,
    onCopyToast: (String) -> Unit,
    onDismiss: () -> Unit
) {
    val uriHandler = LocalUriHandler.current
    val clipboardManager = LocalClipboardManager.current
    val scrollState = rememberScrollState()

    val chapters = if (aboutLang == AboutLang.HI) AboutContent.chaptersHi else AboutContent.chaptersEn
    val shayariLines = if (aboutLang == AboutLang.HI) AboutContent.shayariHi else AboutContent.shayariEn
    val legacy = if (aboutLang == AboutLang.HI) AboutContent.legacyHi else AboutContent.legacyEn

    var activeChapter by remember { mutableIntStateOf(1) }
    var highlightedShayariLine by remember { mutableIntStateOf(-1) }

    val infinite = rememberInfiniteTransition(label = "aboutInfinite")
    val ringRotation by infinite.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            animation = tween(22000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "portraitRing"
    )
    val nodePulse by infinite.animateFloat(
        initialValue = 0.45f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(1500, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "nodePulse"
    )

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(CosmicColors.DeepObsidian)
        ) {
            // Live starfield behind About screen
            CosmicSkyBackdrop(paused = false, modifier = Modifier.fillMaxSize())

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .statusBarsPadding()
                    .navigationBarsPadding()
            ) {
                // Header Bar
                Surface(
                    color = CosmicColors.Surface,
                    border = BorderStroke(0.5.dp, CosmicColors.BorderSubtle)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 10.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text(
                                text = "IDENTITY & LIVING MANIFESTO",
                                style = MaterialTheme.typography.labelSmall,
                                color = CosmicColors.Gold,
                                letterSpacing = 1.2.sp
                            )
                            Text(
                                text = "About Aftab Khan",
                                fontFamily = FontFamily.Serif,
                                fontWeight = FontWeight.Bold,
                                fontSize = 18.sp,
                                color = CosmicColors.IvoryGold
                            )
                        }
                        IconButton(onClick = onDismiss) {
                            Icon(
                                imageVector = Icons.Outlined.Close,
                                contentDescription = "Close About AK",
                                tint = CosmicColors.GoldBright
                            )
                        }
                    }
                }

                Column(
                    modifier = Modifier
                        .weight(1f)
                        .verticalScroll(scrollState)
                        .padding(horizontal = 16.dp, vertical = 16.dp),
                    verticalArrangement = Arrangement.spacedBy(18.dp)
                ) {
                    // 1. Portrait & Verified Credentials Matrix
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(24.dp))
                            .background(CosmicColors.Surface)
                            .background(
                                Brush.radialGradient(
                                    colors = listOf(
                                        CosmicColors.Copper.copy(alpha = 0.2f),
                                        Color.Transparent
                                    ),
                                    center = Offset(240f, 80f),
                                    radius = 520f
                                )
                            )
                            .border(1.dp, CosmicColors.Gold.copy(alpha = 0.42f), RoundedCornerShape(24.dp))
                            .padding(20.dp)
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Box(
                                modifier = Modifier.size(116.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Canvas(modifier = Modifier.fillMaxSize()) {
                                    val c = Offset(size.width / 2f, size.height / 2f)
                                    val r = size.minDimension / 2f - 4.dp.toPx()
                                    rotate(ringRotation, pivot = c) {
                                        drawArc(
                                            brush = Brush.sweepGradient(
                                                listOf(
                                                    CosmicColors.GoldBright,
                                                    Color.Transparent,
                                                    CosmicColors.Copper,
                                                    Color.Transparent,
                                                    CosmicColors.GoldBright
                                                )
                                            ),
                                            startAngle = 0f,
                                            sweepAngle = 360f,
                                            useCenter = false,
                                            topLeft = Offset(c.x - r, c.y - r),
                                            size = Size(r * 2f, r * 2f),
                                            style = Stroke(width = 1.6.dp.toPx(), cap = StrokeCap.Round)
                                        )
                                    }
                                    drawCircle(
                                        color = CosmicColors.Gold.copy(alpha = 0.25f),
                                        radius = r - 6.dp.toPx(),
                                        center = c,
                                        style = Stroke(width = 0.8.dp.toPx())
                                    )
                                }
                                AftabArchiveLogo(size = 86.dp, animatePulse = true)
                            }

                            Spacer(modifier = Modifier.height(14.dp))

                            Text(
                                text = "Aftab Khan",
                                fontFamily = FontFamily.Serif,
                                fontWeight = FontWeight.Bold,
                                fontSize = 24.sp,
                                color = CosmicColors.IvoryGold
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "Cybersecurity Analyst & Penetration Tester · Malware Researcher · Independent Thinker",
                                style = MaterialTheme.typography.bodyMedium,
                                color = CosmicColors.Gold,
                                textAlign = TextAlign.Center
                            )

                            Spacer(modifier = Modifier.height(12.dp))

                            // Creeds
                            Surface(
                                shape = RoundedCornerShape(14.dp),
                                color = CosmicColors.DeepObsidian.copy(alpha = 0.72f),
                                border = BorderStroke(1.dp, CosmicColors.BorderSubtle)
                            ) {
                                Column(
                                    modifier = Modifier.padding(12.dp),
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                    verticalArrangement = Arrangement.spacedBy(4.dp)
                                ) {
                                    Text(
                                        text = "“I break things to make them stronger. Break. Learn. Rebuild.”",
                                        fontFamily = FontFamily.Serif,
                                        fontStyle = FontStyle.Italic,
                                        fontSize = 13.5.sp,
                                        color = CosmicColors.Ink,
                                        textAlign = TextAlign.Center
                                    )
                                    Text(
                                        text = "“Security gets attention. Depth earns trust.”",
                                        fontFamily = FontFamily.Serif,
                                        fontStyle = FontStyle.Italic,
                                        fontSize = 12.5.sp,
                                        color = CosmicColors.GoldBright,
                                        textAlign = TextAlign.Center
                                    )
                                }
                            }

                            Spacer(modifier = Modifier.height(14.dp))

                            // Credentials Grid
                            FlowRow(
                                horizontalArrangement = Arrangement.spacedBy(7.dp, Alignment.CenterHorizontally),
                                verticalArrangement = Arrangement.spacedBy(7.dp),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                AboutContent.credentials.forEach { cred ->
                                    Surface(
                                        shape = RoundedCornerShape(50),
                                        color = CosmicColors.SurfaceElevated,
                                        border = BorderStroke(1.dp, CosmicColors.Gold.copy(alpha = 0.35f))
                                    ) {
                                        Text(
                                            text = "✦ $cred",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = CosmicColors.Ink,
                                            modifier = Modifier.padding(horizontal = 11.dp, vertical = 6.dp)
                                        )
                                    }
                                }
                            }

                            Spacer(modifier = Modifier.height(14.dp))

                            // Official Links
                            FlowRow(
                                horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.CenterHorizontally),
                                verticalArrangement = Arrangement.spacedBy(8.dp),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                AboutLinkPill("Portfolio", Icons.Outlined.Public) {
                                    uriHandler.openUri("https://aftabkhanldh.github.io/aftab-khan/")
                                }
                                AboutLinkPill("GitHub", Icons.Outlined.AutoAwesome) {
                                    uriHandler.openUri("https://github.com/aftabkhanldh")
                                }
                                AboutLinkPill("Instagram", Icons.Outlined.Person) {
                                    uriHandler.openUri("https://www.instagram.com/aftab.khan.in/")
                                }
                                AboutLinkPill("Email", Icons.Outlined.Email) {
                                    uriHandler.openUri("mailto:help.24x7.ak@gmail.com")
                                }
                            }
                        }
                    }

                    // 2. Local हिन्दी | English Toggle RIGHT ABOVE Chapter I
                    Surface(
                        shape = RoundedCornerShape(18.dp),
                        color = CosmicColors.Surface,
                        border = BorderStroke(1.dp, CosmicColors.Gold.copy(alpha = 0.42f))
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 14.dp, vertical = 12.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = if (aboutLang == AboutLang.HI) "अनकही कहानी · ७ अध्याय" else "THE UNSCRIPTED PATH · 7 CHAPTERS",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = CosmicColors.Gold,
                                    letterSpacing = 1.sp
                                )
                                Text(
                                    text = if (aboutLang == AboutLang.HI) "मेरे अपने लफ़्ज़ों में" else "In My Own Words",
                                    fontFamily = FontFamily.Serif,
                                    fontWeight = FontWeight.SemiBold,
                                    fontSize = 17.sp,
                                    color = CosmicColors.IvoryGold
                                )
                            }

                            AboutLangPillSwitch(
                                selected = aboutLang,
                                onSelect = onAboutLangChange
                            )
                        }
                    }

                    // 3. 7-Chapter Glowing Golden Timeline with Interactive Ember Spark Burst
                    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        chapters.forEachIndexed { idx, chapter ->
                            TimelineChapterCard(
                                chapter = chapter,
                                isLast = idx == chapters.lastIndex,
                                isSelected = activeChapter == chapter.number,
                                pulseAlpha = nodePulse,
                                onTap = { activeChapter = chapter.number }
                            )
                        }
                    }

                    // 4. Illuminated "Khamoshi Aur Sachaai" Shayari Manuscript Card
                    IlluminatedShayariCard(
                        aboutLang = aboutLang,
                        lines = shayariLines,
                        highlightedIndex = highlightedShayariLine,
                        onLineTap = { idx ->
                            highlightedShayariLine = if (highlightedShayariLine == idx) -1 else idx
                        },
                        onCopy = {
                            clipboardManager.setText(AnnotatedString(shayariLines.joinToString("\n")))
                            onCopyToast(
                                if (aboutLang == AboutLang.HI) "शायरी कॉपी हो गई" else "Verse copied to clipboard"
                            )
                        }
                    )

                    // 5. LIVE ANIMATED "MEMENTO MORI × ASTRAL SOUL (AATMA)" DIGITAL LEGACY CARD
                    MementoMoriLegacyCard(
                        legacyKicker = legacy.kicker,
                        legacyTitle = legacy.title,
                        legacyBody = legacy.body,
                        legacySeal = legacy.seal,
                        isHindi = aboutLang == AboutLang.HI
                    )

                    Spacer(modifier = Modifier.height(14.dp))
                }
            }
        }
    }
}

@Composable
private fun AboutLinkPill(
    label: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    onClick: () -> Unit
) {
    Surface(
        modifier = Modifier
            .clip(RoundedCornerShape(50))
            .clickable { onClick() },
        shape = RoundedCornerShape(50),
        color = CosmicColors.DeepObsidian.copy(alpha = 0.72f),
        border = BorderStroke(1.dp, CosmicColors.Gold.copy(alpha = 0.45f))
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = icon,
                contentDescription = label,
                tint = CosmicColors.GoldBright,
                modifier = Modifier.size(14.dp)
            )
            Spacer(modifier = Modifier.width(6.dp))
            Text(
                text = label,
                style = MaterialTheme.typography.labelMedium,
                color = CosmicColors.Ink
            )
        }
    }
}

@Composable
private fun AboutLangPillSwitch(
    selected: AboutLang,
    onSelect: (AboutLang) -> Unit
) {
    Surface(
        shape = RoundedCornerShape(50),
        color = CosmicColors.DeepObsidian.copy(alpha = 0.85f),
        border = BorderStroke(1.dp, CosmicColors.Gold.copy(alpha = 0.45f))
    ) {
        Row(modifier = Modifier.padding(3.dp)) {
            AboutLang.entries.forEach { lang ->
                val isSelected = selected == lang
                Surface(
                    modifier = Modifier
                        .clip(RoundedCornerShape(50))
                        .clickable { onSelect(lang) },
                    shape = RoundedCornerShape(50),
                    color = if (isSelected) CosmicColors.Gold else Color.Transparent
                ) {
                    Text(
                        text = lang.label,
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                        color = if (isSelected) CosmicColors.DeepObsidian else CosmicColors.Muted,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun TimelineChapterCard(
    chapter: StoryChapter,
    isLast: Boolean,
    isSelected: Boolean,
    pulseAlpha: Float,
    onTap: () -> Unit
) {
    val sparks = remember { mutableStateListOf<SparkBurst>() }
    var tapTrigger by remember { mutableIntStateOf(0) }

    LaunchedEffect(tapTrigger) {
        if (tapTrigger == 0) return@LaunchedEffect
        sparks.clear()
        val rng = Random(tapTrigger * 131 + chapter.number)
        repeat(16) {
            val angle = rng.nextFloat() * 2f * PI.toFloat()
            val speed = 45f + rng.nextFloat() * 140f
            sparks += SparkBurst(
                x = 0.5f,
                y = 0.5f,
                vx = cos(angle) * speed,
                vy = sin(angle) * speed - 35f,
                life = 0f,
                maxLife = 0.55f + rng.nextFloat() * 0.45f,
                size = 2f + rng.nextFloat() * 3.5f,
                color = if (it % 3 == 0) CosmicColors.IvoryGold else CosmicColors.GoldBright
            )
        }
        var lastNs = 0L
        while (sparks.isNotEmpty()) {
            withFrameNanos { ns ->
                if (lastNs != 0L) {
                    val dt = ((ns - lastNs) / 1_000_000_000f).coerceAtMost(0.05f)
                    val iter = sparks.listIterator()
                    while (iter.hasNext()) {
                        val s = iter.next()
                        val nextLife = s.life + dt
                        if (nextLife >= s.maxLife) {
                            iter.remove()
                        } else {
                            iter.set(s.copy(life = nextLife))
                        }
                    }
                }
                lastNs = ns
            }
        }
    }

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(IntrinsicSize.Min)
    ) {
        // Vertical glowing antique-gold timeline column
        Column(
            modifier = Modifier.width(26.dp).fillMaxHeight(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(14.dp))
            Box(
                modifier = Modifier
                    .size(20.dp)
                    .clip(CircleShape)
                    .background(
                        Brush.radialGradient(
                            colors = listOf(
                                CosmicColors.GoldBright.copy(alpha = if (isSelected) 0.95f else pulseAlpha * 0.7f),
                                CosmicColors.Copper.copy(alpha = 0.25f)
                            )
                        )
                    )
                    .border(
                        1.dp,
                        if (isSelected) CosmicColors.IvoryGold else CosmicColors.Gold,
                        CircleShape
                    ),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "✦",
                    fontSize = 10.sp,
                    color = CosmicColors.DeepObsidian,
                    fontWeight = FontWeight.Bold
                )
            }
            if (!isLast) {
                Box(
                    modifier = Modifier
                        .width(2.dp)
                        .weight(1f)
                        .padding(top = 4.dp)
                        .background(
                            Brush.verticalGradient(
                                colors = listOf(
                                    CosmicColors.Gold.copy(alpha = 0.75f),
                                    CosmicColors.Copper.copy(alpha = 0.25f)
                                )
                            )
                        )
                )
            }
        }

        Spacer(modifier = Modifier.width(8.dp))

        Box(
            modifier = Modifier
                .weight(1f)
                .clip(RoundedCornerShape(18.dp))
                .background(
                    if (isSelected) CosmicColors.SurfaceElevated else CosmicColors.Surface
                )
                .border(
                    width = if (isSelected) 1.3.dp else 1.dp,
                    color = if (isSelected) CosmicColors.Gold else CosmicColors.BorderSubtle,
                    shape = RoundedCornerShape(18.dp)
                )
                .clickable {
                    onTap()
                    tapTrigger++
                }
        ) {
            if (sparks.isNotEmpty()) {
                Canvas(modifier = Modifier.matchParentSize()) {
                    sparks.forEach { s ->
                        val p = (s.life / s.maxLife).coerceIn(0f, 1f)
                        val px = size.width * s.x + s.vx * s.life
                        val py = size.height * s.y + s.vy * s.life
                        drawCircle(
                            color = s.color.copy(alpha = (1f - p) * 0.9f),
                            radius = s.size * (1f - p * 0.4f),
                            center = Offset(px, py)
                        )
                    }
                }
            }

            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = chapter.kicker,
                    style = MaterialTheme.typography.labelSmall,
                    color = CosmicColors.Gold,
                    letterSpacing = 0.8.sp
                )
                Spacer(modifier = Modifier.height(5.dp))
                Text(
                    text = chapter.title,
                    fontFamily = FontFamily.Serif,
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp,
                    lineHeight = 24.sp,
                    color = CosmicColors.IvoryGold
                )
                Spacer(modifier = Modifier.height(10.dp))
                chapter.paragraphs.forEachIndexed { pIdx, para ->
                    Text(
                        text = para,
                        style = MaterialTheme.typography.bodyMedium,
                        fontSize = 14.sp,
                        lineHeight = 22.sp,
                        color = CosmicColors.Ink.copy(alpha = 0.92f)
                    )
                    if (pIdx != chapter.paragraphs.lastIndex) {
                        Spacer(modifier = Modifier.height(8.dp))
                    }
                }
                Spacer(modifier = Modifier.height(12.dp))
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = CosmicColors.DeepObsidian.copy(alpha = 0.68f),
                    border = BorderStroke(0.8.dp, CosmicColors.Gold.copy(alpha = 0.32f))
                ) {
                    Text(
                        text = "✦ “${chapter.highlightQuote}”",
                        fontFamily = FontFamily.Serif,
                        fontStyle = FontStyle.Italic,
                        fontSize = 13.sp,
                        lineHeight = 20.sp,
                        color = CosmicColors.GoldBright,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 9.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun IlluminatedShayariCard(
    aboutLang: AboutLang,
    lines: List<String>,
    highlightedIndex: Int,
    onLineTap: (Int) -> Unit,
    onCopy: () -> Unit
) {
    var emberPhase by remember { mutableFloatStateOf(0f) }
    val lineSparks = remember { mutableStateListOf<SparkBurst>() }
    var sparkKey by remember { mutableIntStateOf(0) }

    LaunchedEffect(Unit) {
        var lastNs = 0L
        while (true) {
            withFrameNanos { ns ->
                if (lastNs != 0L) {
                    val dt = ((ns - lastNs) / 1_000_000_000f).coerceAtMost(0.05f)
                    emberPhase += dt
                    val iter = lineSparks.listIterator()
                    while (iter.hasNext()) {
                        val s = iter.next()
                        val nl = s.life + dt
                        if (nl >= s.maxLife) iter.remove() else iter.set(s.copy(life = nl))
                    }
                }
                lastNs = ns
            }
        }
    }

    LaunchedEffect(sparkKey) {
        if (sparkKey == 0) return@LaunchedEffect
        val rng = Random(sparkKey * 97)
        repeat(14) {
            val angle = rng.nextFloat() * 2f * PI.toFloat()
            val spd = 35f + rng.nextFloat() * 110f
            lineSparks += SparkBurst(
                x = 0.35f + rng.nextFloat() * 0.3f,
                y = 0.45f,
                vx = cos(angle) * spd,
                vy = sin(angle) * spd - 25f,
                life = 0f,
                maxLife = 0.6f + rng.nextFloat() * 0.4f,
                size = 2f + rng.nextFloat() * 3f,
                color = CosmicColors.GoldBright
            )
        }
    }

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(22.dp))
            .background(Color(0xDA160F0A))
            .border(1.2.dp, CosmicColors.Gold.copy(alpha = 0.52f), RoundedCornerShape(22.dp))
    ) {
        // Floating rising golden embers + antique corner ornaments
        Canvas(modifier = Modifier.matchParentSize()) {
            val corner = 18.dp.toPx()
            val inset = 10.dp.toPx()
            val strokeW = 1.6.dp.toPx()
            val ornamentColor = CosmicColors.GoldBright.copy(alpha = 0.65f)

            // Top-Left corner ornament
            drawLine(ornamentColor, Offset(inset, inset + corner), Offset(inset, inset), strokeW)
            drawLine(ornamentColor, Offset(inset, inset), Offset(inset + corner, inset), strokeW)
            // Top-Right
            drawLine(ornamentColor, Offset(size.width - inset - corner, inset), Offset(size.width - inset, inset), strokeW)
            drawLine(ornamentColor, Offset(size.width - inset, inset), Offset(size.width - inset, inset + corner), strokeW)
            // Bottom-Left
            drawLine(ornamentColor, Offset(inset, size.height - inset - corner), Offset(inset, size.height - inset), strokeW)
            drawLine(ornamentColor, Offset(inset, size.height - inset), Offset(inset + corner, size.height - inset), strokeW)
            // Bottom-Right
            drawLine(ornamentColor, Offset(size.width - inset - corner, size.height - inset), Offset(size.width - inset, size.height - inset), strokeW)
            drawLine(ornamentColor, Offset(size.width - inset, size.height - inset), Offset(size.width - inset, size.height - inset - corner), strokeW)

            // Rising background golden embers
            for (i in 0 until 16) {
                val baseX = ((i * 73 + 29) % 100) / 100f
                val progress = ((emberPhase * (0.10f + (i % 4) * 0.03f) + i * 0.17f) % 1f)
                val py = size.height * (1f - progress)
                val px = size.width * baseX + sin(emberPhase * 1.6f + i) * 10f
                val alpha = sin(progress * PI.toFloat()).coerceIn(0f, 1f) * 0.5f
                drawCircle(
                    color = CosmicColors.GoldBright.copy(alpha = alpha),
                    radius = (1.5f + (i % 3)).dp.toPx() * 0.7f,
                    center = Offset(px, py)
                )
            }

            lineSparks.forEach { s ->
                val p = (s.life / s.maxLife).coerceIn(0f, 1f)
                val px = size.width * s.x + s.vx * s.life
                val py = size.height * s.y + s.vy * s.life
                drawCircle(
                    color = s.color.copy(alpha = (1f - p) * 0.9f),
                    radius = s.size * (1f - p * 0.35f),
                    center = Offset(px, py)
                )
            }
        }

        Column(modifier = Modifier.padding(20.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = if (aboutLang == AboutLang.HI) "ख़ामोशी और सच्चाई · नज़्म" else "KHAMOSHI AUR SACHAAI · VERSE",
                        style = MaterialTheme.typography.labelSmall,
                        color = CosmicColors.Gold,
                        letterSpacing = 1.sp
                    )
                    Text(
                        text = if (aboutLang == AboutLang.HI) "किसी भी सतर को छूकर रोशन करें" else "Tap any line to illuminate",
                        style = MaterialTheme.typography.bodyMedium,
                        fontSize = 11.5.sp,
                        color = CosmicColors.Muted
                    )
                }
                Surface(
                    modifier = Modifier
                        .clip(RoundedCornerShape(50))
                        .clickable { onCopy() },
                    shape = RoundedCornerShape(50),
                    color = CosmicColors.DeepObsidian.copy(alpha = 0.8f),
                    border = BorderStroke(1.dp, CosmicColors.Gold.copy(alpha = 0.45f))
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 11.dp, vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.ContentCopy,
                            contentDescription = "Copy Verse",
                            tint = CosmicColors.GoldBright,
                            modifier = Modifier.size(13.dp)
                        )
                        Spacer(modifier = Modifier.width(5.dp))
                        Text(
                            text = if (aboutLang == AboutLang.HI) "Copy" else "Copy Verse",
                            style = MaterialTheme.typography.labelMedium,
                            color = CosmicColors.GoldBright
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            lines.forEachIndexed { index, line ->
                val isLit = highlightedIndex == index
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 3.dp)
                        .clip(RoundedCornerShape(10.dp))
                        .background(
                            if (isLit) CosmicColors.Gold.copy(alpha = 0.14f) else Color.Transparent
                        )
                        .then(
                            if (isLit) {
                                Modifier.border(
                                    1.dp,
                                    CosmicColors.GoldBright.copy(alpha = 0.55f),
                                    RoundedCornerShape(10.dp)
                                )
                            } else {
                                Modifier
                            }
                        )
                        .clickable {
                            onLineTap(index)
                            sparkKey++
                        }
                        .padding(horizontal = 10.dp, vertical = 7.dp)
                ) {
                    Text(
                        text = line,
                        fontFamily = FontFamily.Serif,
                        fontStyle = FontStyle.Italic,
                        fontSize = 15.sp,
                        lineHeight = 23.sp,
                        color = if (isLit) CosmicColors.GoldBright else CosmicColors.IvoryGold
                    )
                }
            }
        }
    }
}

@Composable
private fun MementoMoriLegacyCard(
    legacyKicker: String,
    legacyTitle: String,
    legacyBody: String,
    legacySeal: String,
    isHindi: Boolean
) {
    var animTime by remember { mutableFloatStateOf(0f) }
    var tapGlow by remember { mutableFloatStateOf(0f) }
    var shockRadius by remember { mutableFloatStateOf(0f) }
    var shockAlpha by remember { mutableFloatStateOf(0f) }
    val soulBursts = remember { mutableStateListOf<SparkBurst>() }
    var tapSeq by remember { mutableIntStateOf(0) }

    LaunchedEffect(Unit) {
        var lastNs = 0L
        while (true) {
            withFrameNanos { ns ->
                if (lastNs != 0L) {
                    val dt = ((ns - lastNs) / 1_000_000_000f).coerceAtMost(0.05f)
                    animTime += dt
                    if (tapGlow > 0f) {
                        tapGlow = (tapGlow - dt * 0.45f).coerceAtLeast(0f)
                    }
                    if (shockAlpha > 0f) {
                        shockRadius += dt * 260f
                        shockAlpha = (shockAlpha - dt * 0.9f).coerceAtLeast(0f)
                    }
                    val iter = soulBursts.listIterator()
                    while (iter.hasNext()) {
                        val s = iter.next()
                        val nl = s.life + dt
                        if (nl >= s.maxLife) iter.remove() else iter.set(s.copy(life = nl))
                    }
                }
                lastNs = ns
            }
        }
    }

    LaunchedEffect(tapSeq) {
        if (tapSeq == 0) return@LaunchedEffect
        tapGlow = 1f
        shockRadius = 18f
        shockAlpha = 0.95f
        val rng = Random(tapSeq * 211)
        repeat(24) {
            val angle = -PI.toFloat() * 0.15f - rng.nextFloat() * PI.toFloat() * 0.7f
            val spd = 60f + rng.nextFloat() * 140f
            soulBursts += SparkBurst(
                x = 0.5f,
                y = 0.58f,
                vx = cos(angle) * spd,
                vy = sin(angle) * spd,
                life = 0f,
                maxLife = 0.9f + rng.nextFloat() * 0.6f,
                size = 2f + rng.nextFloat() * 3.5f,
                color = if (it % 3 == 0) CosmicColors.CosmicBlue else CosmicColors.IvoryGold
            )
        }
    }

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(24.dp))
            .background(Color(0xE00B0806))
            .background(
                Brush.radialGradient(
                    colors = listOf(
                        CosmicColors.CosmicBlue.copy(alpha = 0.08f),
                        CosmicColors.Copper.copy(alpha = 0.14f),
                        Color.Transparent
                    ),
                    center = Offset(300f, 120f),
                    radius = 650f
                )
            )
            .border(1.2.dp, CosmicColors.Gold.copy(alpha = 0.5f), RoundedCornerShape(24.dp))
            .padding(20.dp)
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            // Interactive Memento Mori Skull + Rising Astral Soul Canvas
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(210.dp)
                    .clip(RoundedCornerShape(18.dp))
                    .background(CosmicColors.DeepObsidian.copy(alpha = 0.75f))
                    .border(0.8.dp, CosmicColors.BorderSubtle, RoundedCornerShape(18.dp))
                    .clickable { tapSeq++ }
            ) {
                Canvas(modifier = Modifier.fillMaxSize()) {
                    val cx = size.width / 2f
                    val skullCenterY = size.height * 0.64f + sin(animTime * 1.9f) * 5.dp.toPx()

                    // Soft astral aura behind skull
                    drawCircle(
                        brush = Brush.radialGradient(
                            colors = listOf(
                                CosmicColors.Gold.copy(alpha = 0.24f + tapGlow * 0.22f),
                                CosmicColors.CosmicBlue.copy(alpha = 0.10f),
                                Color.Transparent
                            ),
                            center = Offset(cx, skullCenterY - 12.dp.toPx()),
                            radius = 96.dp.toPx()
                        ),
                        radius = 96.dp.toPx(),
                        center = Offset(cx, skullCenterY - 12.dp.toPx())
                    )

                    // Counter-rotating celestial rings around skull
                    val ringCenter = Offset(cx, skullCenterY - 2.dp.toPx())
                    rotate(animTime * 14f, pivot = ringCenter) {
                        val r1 = 56.dp.toPx()
                        drawArc(
                            color = CosmicColors.Gold.copy(alpha = 0.42f),
                            startAngle = 0f,
                            sweepAngle = 220f,
                            useCenter = false,
                            topLeft = Offset(ringCenter.x - r1, ringCenter.y - r1),
                            size = Size(r1 * 2f, r1 * 2f),
                            style = Stroke(width = 1.1.dp.toPx(), cap = StrokeCap.Round)
                        )
                    }
                    rotate(-animTime * 10f, pivot = ringCenter) {
                        val r2 = 66.dp.toPx()
                        drawArc(
                            color = CosmicColors.CosmicBlue.copy(alpha = 0.28f),
                            startAngle = 40f,
                            sweepAngle = 180f,
                            useCenter = false,
                            topLeft = Offset(ringCenter.x - r2, ringCenter.y - r2),
                            size = Size(r2 * 2f, r2 * 2f),
                            style = Stroke(width = 0.9.dp.toPx(), cap = StrokeCap.Round)
                        )
                    }

                    // Expanding shockwave ring on tap
                    if (shockAlpha > 0f) {
                        drawCircle(
                            color = CosmicColors.GoldBright.copy(alpha = shockAlpha * 0.7f),
                            radius = shockRadius,
                            center = ringCenter,
                            style = Stroke(width = 2.dp.toPx())
                        )
                    }

                    // Rising Ethereal Astral Soul (Aatma) wisps from skull crown
                    val crownY = skullCenterY - 30.dp.toPx()
                    for (w in 0 until 3) {
                        val path = Path()
                        val steps = 22
                        val wOffset = (w - 1) * 9.dp.toPx()
                        path.moveTo(cx + wOffset * 0.45f, crownY)
                        for (st in 1..steps) {
                            val t = st / steps.toFloat()
                            val y = crownY - t * (skullCenterY - 8.dp.toPx())
                            val sway = sin(animTime * (2.2f + w * 0.4f) - t * 5.2f + w) * (7f + t * 14f).dp.toPx()
                            val x = cx + wOffset * (1f - t * 0.35f) + sway
                            path.lineTo(x, y)
                        }
                        val wispColor = if (w == 1) {
                            CosmicColors.IvoryGold.copy(alpha = 0.44f + tapGlow * 0.25f)
                        } else {
                            CosmicColors.CosmicBlue.copy(alpha = 0.34f + tapGlow * 0.2f)
                        }
                        drawPath(
                            path = path,
                            color = wispColor,
                            style = Stroke(width = (3.4f - w * 0.6f).dp.toPx(), cap = StrokeCap.Round)
                        )
                    }

                    // Continuous rising stardust motes from skull crown
                    for (m in 0 until 18) {
                        val life = ((animTime * (0.28f + (m % 4) * 0.07f) + m * 0.13f) % 1f)
                        val py = crownY - life * (skullCenterY - 6.dp.toPx())
                        val px = cx + sin(life * 5f + m * 1.4f) * (8f + life * 24f).dp.toPx()
                        val alpha = sin(life * PI.toFloat()).coerceIn(0f, 1f) * (0.65f + tapGlow * 0.3f)
                        drawCircle(
                            color = if (m % 3 == 0) {
                                CosmicColors.CosmicBlue.copy(alpha = alpha)
                            } else {
                                CosmicColors.IvoryGold.copy(alpha = alpha)
                            },
                            radius = (1.3f + (m % 3) * 0.7f).dp.toPx() * (1f - life * 0.3f),
                            center = Offset(px, py)
                        )
                    }

                    // Engraved Antique-Gold Memento Mori Skull
                    val skullStroke = Brush.linearGradient(
                        colors = listOf(CosmicColors.IvoryGold, CosmicColors.Gold, CosmicColors.Copper)
                    )
                    val s = 1.dp.toPx()
                    val skullPath = Path().apply {
                        // Cranium dome & cheekbones tapering to jaw
                        moveTo(cx - 24f * s, skullCenterY + 6f * s)
                        cubicTo(
                            cx - 32f * s, skullCenterY - 14f * s,
                            cx - 22f * s, skullCenterY - 34f * s,
                            cx, skullCenterY - 34f * s
                        )
                        cubicTo(
                            cx + 22f * s, skullCenterY - 34f * s,
                            cx + 32f * s, skullCenterY - 14f * s,
                            cx + 24f * s, skullCenterY + 6f * s
                        )
                        // Zygomatic curve down to jaw
                        lineTo(cx + 16f * s, skullCenterY + 14f * s)
                        lineTo(cx + 14f * s, skullCenterY + 28f * s)
                        lineTo(cx - 14f * s, skullCenterY + 28f * s)
                        lineTo(cx - 16f * s, skullCenterY + 14f * s)
                        close()
                    }
                    drawPath(
                        path = skullPath,
                        color = Color(0xFF140D09)
                    )
                    drawPath(
                        path = skullPath,
                        brush = skullStroke,
                        style = Stroke(width = 2.1f * s, join = StrokeJoin.Round, cap = StrokeCap.Round)
                    )

                    // Subtle engraved crown filigree lines
                    drawArc(
                        color = CosmicColors.Gold.copy(alpha = 0.45f),
                        startAngle = 210f,
                        sweepAngle = 120f,
                        useCenter = false,
                        topLeft = Offset(cx - 16f * s, skullCenterY - 28f * s),
                        size = Size(32f * s, 20f * s),
                        style = Stroke(width = 1.1f * s, cap = StrokeCap.Round)
                    )

                    // Eye sockets (hollow obsidian + ignite with golden starlight on tap!)
                    val leftEye = Offset(cx - 10.5f * s, skullCenterY - 3f * s)
                    val rightEye = Offset(cx + 10.5f * s, skullCenterY - 3f * s)
                    listOf(leftEye, rightEye).forEach { eye ->
                        drawCircle(
                            color = Color(0xFF060403),
                            radius = 6.5f * s,
                            center = eye
                        )
                        drawCircle(
                            brush = skullStroke,
                            radius = 6.5f * s,
                            center = eye,
                            style = Stroke(width = 1.4f * s)
                        )
                        val eyeIntensity = (0.18f + tapGlow * 0.82f).coerceIn(0f, 1f)
                        drawCircle(
                            brush = Brush.radialGradient(
                                colors = listOf(
                                    CosmicColors.IvoryGold.copy(alpha = eyeIntensity),
                                    CosmicColors.GoldBright.copy(alpha = eyeIntensity * 0.55f),
                                    Color.Transparent
                                ),
                                center = eye,
                                radius = (6f + tapGlow * 10f) * s
                            ),
                            radius = (6f + tapGlow * 10f) * s,
                            center = eye
                        )
                        if (tapGlow > 0.1f) {
                            val glint = (4f + tapGlow * 4f) * s
                            drawLine(
                                color = CosmicColors.IvoryGold.copy(alpha = tapGlow),
                                start = Offset(eye.x - glint, eye.y),
                                end = Offset(eye.x + glint, eye.y),
                                strokeWidth = 1.3f * s
                            )
                            drawLine(
                                color = CosmicColors.IvoryGold.copy(alpha = tapGlow),
                                start = Offset(eye.x, eye.y - glint),
                                end = Offset(eye.x, eye.y + glint),
                                strokeWidth = 1.3f * s
                            )
                        }
                    }

                    // Nasal cavity inverted heart/triangle
                    val nosePath = Path().apply {
                        moveTo(cx, skullCenterY + 4f * s)
                        lineTo(cx + 3.6f * s, skullCenterY + 12.5f * s)
                        lineTo(cx - 3.6f * s, skullCenterY + 12.5f * s)
                        close()
                    }
                    drawPath(nosePath, color = Color(0xFF060403))
                    drawPath(nosePath, color = CosmicColors.Gold.copy(alpha = 0.85f), style = Stroke(width = 1.2f * s))

                    // Teeth notches
                    for (t in -2..2) {
                        val tx = cx + t * 4.5f * s
                        drawLine(
                            color = CosmicColors.Gold.copy(alpha = 0.78f),
                            start = Offset(tx, skullCenterY + 21f * s),
                            end = Offset(tx, skullCenterY + 28f * s),
                            strokeWidth = 1.1f * s
                        )
                    }

                    // Tap soul bursts
                    soulBursts.forEach { b ->
                        val p = (b.life / b.maxLife).coerceIn(0f, 1f)
                        val px = size.width * b.x + b.vx * b.life
                        val py = size.height * b.y + b.vy * b.life
                        drawCircle(
                            color = b.color.copy(alpha = (1f - p) * 0.95f),
                            radius = b.size * (1f - p * 0.4f),
                            center = Offset(px, py)
                        )
                    }
                }

                // Crisp engraving label at bottom of Canvas box
                Text(
                    text = "MEMENTO MORI · TAP TO AWAKEN",
                    style = MaterialTheme.typography.labelSmall,
                    color = CosmicColors.Gold.copy(alpha = 0.82f),
                    letterSpacing = 1.4.sp,
                    modifier = Modifier
                        .align(Alignment.BottomCenter)
                        .padding(bottom = 8.dp)
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = legacyKicker,
                style = MaterialTheme.typography.labelSmall,
                color = CosmicColors.Gold,
                letterSpacing = 1.2.sp,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = legacyTitle,
                fontFamily = FontFamily.Serif,
                fontWeight = FontWeight.Bold,
                fontSize = if (isHindi) 19.sp else 21.sp,
                lineHeight = 27.sp,
                color = CosmicColors.IvoryGold,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = legacyBody,
                style = MaterialTheme.typography.bodyMedium,
                fontSize = 14.sp,
                lineHeight = 22.sp,
                color = CosmicColors.Ink.copy(alpha = 0.9f),
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(14.dp))
            Surface(
                shape = RoundedCornerShape(50),
                color = CosmicColors.DeepObsidian.copy(alpha = 0.8f),
                border = BorderStroke(1.dp, CosmicColors.Gold.copy(alpha = 0.45f))
            ) {
                Text(
                    text = "✦ $legacySeal",
                    fontFamily = FontFamily.Serif,
                    fontStyle = FontStyle.Italic,
                    fontSize = 13.5.sp,
                    color = CosmicColors.GoldBright,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
                )
            }
        }
    }
}
