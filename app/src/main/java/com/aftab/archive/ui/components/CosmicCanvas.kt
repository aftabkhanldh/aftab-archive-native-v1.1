package com.aftab.archive.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.withFrameNanos
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.scale
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.aftab.archive.data.LocalizedUi
import com.aftab.archive.ui.theme.CosmicColors
import kotlin.math.PI
import kotlin.math.abs
import kotlin.math.cos
import kotlin.math.pow
import kotlin.math.sin
import kotlin.random.Random

private data class StarNode(
    val xFrac: Float,
    val yFrac: Float,
    val radius: Float,
    val phase: Float,
    val speed: Float,
    val color: Color
)

@Composable
fun AnimatedStarfieldBackground(
    paused: Boolean,
    modifier: Modifier = Modifier
) {
    val stars = remember {
        val rng = Random(13800)
        List(95) {
            val pick = rng.nextFloat()
            val c = when {
                pick > 0.85f -> CosmicColors.CosmicBlue
                pick > 0.55f -> CosmicColors.GoldBright
                pick > 0.35f -> CosmicColors.Gold
                else -> CosmicColors.Ink
            }
            StarNode(
                xFrac = rng.nextFloat(),
                yFrac = rng.nextFloat(),
                radius = 0.8f + rng.nextFloat() * 1.9f,
                phase = rng.nextFloat() * (2f * PI.toFloat()),
                speed = 0.5f + rng.nextFloat() * 1.6f,
                color = c
            )
        }
    }

    var timeSec by remember { mutableFloatStateOf(0f) }

    LaunchedEffect(paused) {
        if (paused) return@LaunchedEffect
        var lastNs = 0L
        while (true) {
            withFrameNanos { ns ->
                if (lastNs != 0L) {
                    val dt = ((ns - lastNs) / 1_000_000_000f).coerceAtMost(0.05f)
                    timeSec += dt
                }
                lastNs = ns
            }
        }
    }

    Canvas(
        modifier = modifier
            .fillMaxSize()
            .background(CosmicColors.Background)
    ) {
        val w = size.width
        val h = size.height

        // Top-right warm copper nebula glow
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(
                    CosmicColors.Copper.copy(alpha = 0.14f),
                    CosmicColors.DeepCopper.copy(alpha = 0.05f),
                    Color.Transparent
                ),
                center = Offset(w * 0.86f, h * 0.14f),
                radius = w * 0.72f
            ),
            radius = w * 0.72f,
            center = Offset(w * 0.86f, h * 0.14f)
        )

        // Bottom-left cosmic blue-gold ambient depth
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(
                    CosmicColors.Gold.copy(alpha = 0.09f),
                    CosmicColors.CosmicBlue.copy(alpha = 0.04f),
                    Color.Transparent
                ),
                center = Offset(w * 0.14f, h * 0.80f),
                radius = w * 0.68f
            ),
            radius = w * 0.68f,
            center = Offset(w * 0.14f, h * 0.80f)
        )

        // Drifting twinkling stars
        for (star in stars) {
            val driftX = (star.xFrac + timeSec * 0.0028f * star.speed) % 1f
            val driftY = (star.yFrac - timeSec * 0.0014f * star.speed + 10f) % 1f
            val twinkle = 0.30f + 0.70f * abs(sin(timeSec * star.speed + star.phase))
            drawCircle(
                color = star.color.copy(alpha = twinkle * 0.78f),
                radius = star.radius * density * 0.6f,
                center = Offset(driftX * w, driftY * h)
            )
        }
    }
}

/**
 * Heirloom Obsidian & Brushed Antique Gold "AK + Open Ancient Book" Emblem.
 * Matches the flagship adaptive launcher icon cleanly across Top Bar, Splash, and About AK.
 */
@Composable
fun AkBookEmblem(
    size: Dp = 42.dp,
    showAstrolabeRing: Boolean = true,
    auraIntensity: Float = 1f,
    sheenProgress: Float = -1f
) {
    Canvas(modifier = Modifier.size(size)) {
        val w = this.size.width
        val h = this.size.height
        val cx = w / 2f
        val cy = h / 2f
        val r = minOf(w, h) * 0.46f
        val scale = w / 108f

        // Deep cosmic obsidian radial orb
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(
                    Color(0xFF1E110A),
                    Color(0xFF0E0805),
                    CosmicColors.DeepObsidian
                ),
                center = Offset(cx, cy * 0.88f),
                radius = r * 1.15f
            ),
            radius = r,
            center = Offset(cx, cy)
        )

        // Concentric astrolabe orbital hairlines
        if (showAstrolabeRing) {
            drawCircle(
                color = CosmicColors.Gold.copy(alpha = 0.48f),
                radius = r,
                center = Offset(cx, cy),
                style = Stroke(width = w * 0.018f)
            )
            drawCircle(
                color = CosmicColors.GoldBright.copy(alpha = 0.24f),
                radius = r * 0.82f,
                center = Offset(cx, cy),
                style = Stroke(width = w * 0.01f)
            )
        }

        // Upward golden aura fan radiating from book spine
        if (auraIntensity > 0f) {
            val auraPath = Path().apply {
                moveTo(31f * scale, 63f * scale)
                lineTo(54f * scale, 26f * scale)
                lineTo(77f * scale, 63f * scale)
                close()
            }
            drawPath(
                path = auraPath,
                brush = Brush.verticalGradient(
                    colors = listOf(
                        Color.Transparent,
                        CosmicColors.AntiqueBronze.copy(alpha = 0.14f * auraIntensity),
                        CosmicColors.GoldBright.copy(alpha = 0.34f * auraIntensity)
                    ),
                    startY = 26f * scale,
                    endY = 64f * scale
                )
            )
        }

        // Luminous 4-point celestial star crowning the apex
        val starPath = Path().apply {
            moveTo(54f * scale, 19.6f * scale)
            lineTo(55.1f * scale, 22.8f * scale)
            lineTo(58.3f * scale, 23.9f * scale)
            lineTo(55.1f * scale, 25.0f * scale)
            lineTo(54f * scale, 28.2f * scale)
            lineTo(52.9f * scale, 25.0f * scale)
            lineTo(49.7f * scale, 23.9f * scale)
            lineTo(52.9f * scale, 22.8f * scale)
            close()
        }
        drawPath(starPath, color = CosmicColors.IvoryGold)

        // Brushed antique-gold gradient for AK
        val goldBrush = Brush.linearGradient(
            colors = listOf(
                CosmicColors.IvoryGold,
                CosmicColors.GoldBright,
                CosmicColors.AntiqueBronze
            ),
            start = Offset(28f * scale, 30f * scale),
            end = Offset(78f * scale, 56f * scale)
        )

        // Subtle dark bevel shadow under A & K
        val bevelDx = 0.8f * scale
        val bevelDy = 1.0f * scale
        val pathA = Path().apply {
            moveTo(39.6f * scale, 31.5f * scale)
            lineTo(42.8f * scale, 31.5f * scale)
            lineTo(50.6f * scale, 54.3f * scale)
            lineTo(47.1f * scale, 54.3f * scale)
            lineTo(44.8f * scale, 47.7f * scale)
            lineTo(35.1f * scale, 47.7f * scale)
            lineTo(33.0f * scale, 54.3f * scale)
            lineTo(30.6f * scale, 54.3f * scale)
            close()
        }
        val pathAShadow = Path().apply {
            addPath(pathA, Offset(bevelDx, bevelDy))
        }
        drawPath(pathAShadow, color = Color(0xAA241004))
        drawPath(pathA, brush = goldBrush)

        // Inner cutout of A
        val cutA = Path().apply {
            moveTo(40.8f * scale, 35.8f * scale)
            lineTo(36.1f * scale, 45.7f * scale)
            lineTo(44.1f * scale, 45.7f * scale)
            close()
        }
        drawPath(cutA, color = Color(0xFF170D07))

        // Foot serifs of A
        drawRect(
            color = CosmicColors.GoldBright,
            topLeft = Offset(28.6f * scale, 53.2f * scale),
            size = Size(6.6f * scale, 1.6f * scale)
        )
        drawRect(
            color = CosmicColors.Gold,
            topLeft = Offset(45.0f * scale, 53.2f * scale),
            size = Size(7.3f * scale, 1.6f * scale)
        )

        // Bold Architectural Serif "K"
        val pathK = Path().apply {
            moveTo(57.2f * scale, 31.5f * scale)
            lineTo(60.6f * scale, 31.5f * scale)
            lineTo(60.6f * scale, 42.1f * scale)
            lineTo(72.4f * scale, 31.5f * scale)
            lineTo(75.6f * scale, 31.5f * scale)
            lineTo(64.5f * scale, 41.4f * scale)
            lineTo(76.8f * scale, 54.3f * scale)
            lineTo(73.0f * scale, 54.3f * scale)
            lineTo(62.3f * scale, 43.3f * scale)
            lineTo(60.6f * scale, 44.9f * scale)
            lineTo(60.6f * scale, 54.3f * scale)
            lineTo(57.2f * scale, 54.3f * scale)
            close()
        }
        val pathKShadow = Path().apply {
            addPath(pathK, Offset(bevelDx, bevelDy))
        }
        drawPath(pathKShadow, color = Color(0xAA241004))
        drawPath(pathK, brush = goldBrush)

        // Top & Bottom serifs of K
        drawRect(
            color = CosmicColors.IvoryGold,
            topLeft = Offset(55.0f * scale, 31.5f * scale),
            size = Size(7.8f * scale, 1.6f * scale)
        )
        drawRect(
            color = CosmicColors.IvoryGold,
            topLeft = Offset(70.5f * scale, 31.5f * scale),
            size = Size(6.9f * scale, 1.6f * scale)
        )
        drawRect(
            color = CosmicColors.Gold,
            topLeft = Offset(55.0f * scale, 53.2f * scale),
            size = Size(7.8f * scale, 1.6f * scale)
        )
        drawRect(
            color = CosmicColors.AntiqueBronze,
            topLeft = Offset(71.3f * scale, 53.2f * scale),
            size = Size(7.3f * scale, 1.6f * scale)
        )

        // Optional diagonal metallic light-sheen sweep across AK
        if (sheenProgress in 0f..1f) {
            val sx = (22f + sheenProgress * 64f) * scale
            drawLine(
                color = CosmicColors.IvoryGold.copy(alpha = 0.65f * sin(sheenProgress * PI.toFloat())),
                start = Offset(sx - 10f * scale, 56f * scale),
                end = Offset(sx + 10f * scale, 28f * scale),
                strokeWidth = 4.5f * scale,
                cap = StrokeCap.Round
            )
        }

        // Sculpted Open Ancient Book Cradle
        val coverCradle = Path().apply {
            moveTo(24.8f * scale, 64.2f * scale)
            lineTo(27.6f * scale, 63.2f * scale)
            lineTo(27.6f * scale, 75.8f * scale)
            cubicTo(35.8f * scale, 73.2f * scale, 46.2f * scale, 74.5f * scale, 54.0f * scale, 79.0f * scale)
            cubicTo(61.8f * scale, 74.5f * scale, 72.2f * scale, 73.2f * scale, 80.4f * scale, 75.8f * scale)
            lineTo(80.4f * scale, 63.2f * scale)
            lineTo(83.2f * scale, 64.2f * scale)
            lineTo(83.2f * scale, 78.4f * scale)
            cubicTo(73.6f * scale, 75.1f * scale, 62.4f * scale, 76.4f * scale, 54.0f * scale, 81.4f * scale)
            cubicTo(45.6f * scale, 76.4f * scale, 34.4f * scale, 75.1f * scale, 24.8f * scale, 78.4f * scale)
            close()
        }
        drawPath(coverCradle, color = CosmicColors.AntiqueBronze)

        // Secondary page stack layer
        val leftStack = Path().apply {
            moveTo(27.6f * scale, 63.4f * scale)
            cubicTo(35.2f * scale, 60.8f * scale, 45.6f * scale, 62.0f * scale, 53.3f * scale, 66.2f * scale)
            lineTo(53.3f * scale, 77.6f * scale)
            cubicTo(45.6f * scale, 73.8f * scale, 35.2f * scale, 72.8f * scale, 27.6f * scale, 75.4f * scale)
            close()
        }
        drawPath(leftStack, color = Color(0xFFA66530))

        val rightStack = Path().apply {
            moveTo(80.4f * scale, 63.4f * scale)
            cubicTo(72.8f * scale, 60.8f * scale, 62.4f * scale, 62.0f * scale, 54.7f * scale, 66.2f * scale)
            lineTo(54.7f * scale, 77.6f * scale)
            cubicTo(62.4f * scale, 73.8f * scale, 72.8f * scale, 72.8f * scale, 80.4f * scale, 75.4f * scale)
            close()
        }
        drawPath(rightStack, color = Color(0xFF8C5123))

        // Top sculpted ivory-gold pages
        val leftPage = Path().apply {
            moveTo(29.4f * scale, 61.6f * scale)
            cubicTo(36.6f * scale, 58.6f * scale, 46.4f * scale, 59.8f * scale, 53.3f * scale, 64.5f * scale)
            lineTo(53.3f * scale, 76.2f * scale)
            cubicTo(46.4f * scale, 72.0f * scale, 36.6f * scale, 71.0f * scale, 29.4f * scale, 73.8f * scale)
            close()
        }
        drawPath(
            path = leftPage,
            brush = Brush.linearGradient(
                colors = listOf(CosmicColors.IvoryGold, CosmicColors.GoldBright, Color(0xFFD49552))
            )
        )

        val rightPage = Path().apply {
            moveTo(78.6f * scale, 61.6f * scale)
            cubicTo(71.4f * scale, 58.6f * scale, 61.6f * scale, 59.8f * scale, 54.7f * scale, 64.5f * scale)
            lineTo(54.7f * scale, 76.2f * scale)
            cubicTo(61.6f * scale, 72.0f * scale, 71.4f * scale, 71.0f * scale, 78.6f * scale, 73.8f * scale)
            close()
        }
        drawPath(
            path = rightPage,
            brush = Brush.linearGradient(
                colors = listOf(CosmicColors.GoldBright, CosmicColors.Gold, CosmicColors.AntiqueBronze)
            )
        )

        // Binding crease + tiny diamond spine clasp
        drawLine(
            color = Color(0xFF3A1B0A),
            start = Offset(54f * scale, 64.4f * scale),
            end = Offset(54f * scale, 79.6f * scale),
            strokeWidth = 1.2f * scale
        )
        val clasp = Path().apply {
            moveTo(54f * scale, 77.6f * scale)
            lineTo(55.5f * scale, 79.4f * scale)
            lineTo(54f * scale, 81.2f * scale)
            lineTo(52.5f * scale, 79.4f * scale)
            close()
        }
        drawPath(clasp, color = CosmicColors.IvoryGold)
    }
}

/**
 * 4-Act Native 60fps Cinematic Splash Sequence (~5.0 seconds total) built around the new AK + Open Book emblem.
 */
@Composable
fun CosmicSplashScreen(
    ui: LocalizedUi,
    onFinished: () -> Unit
) {
    var elapsedSec by remember { mutableFloatStateOf(0f) }

    LaunchedEffect(Unit) {
        val totalSec = 5.0f
        var lastNs = 0L
        while (elapsedSec < totalSec) {
            withFrameNanos { ns ->
                if (lastNs != 0L) {
                    val dt = ((ns - lastNs) / 1_000_000_000f).coerceAtMost(0.05f)
                    elapsedSec += dt
                }
                lastNs = ns
            }
        }
        onFinished()
    }

    // 4 Acts timing:
    // Act 1: 0.0 - 1.2s (Astrolabe rings draw & inward stardust spiral)
    // Act 2: 1.2 - 2.7s (Supernova shockwave, AK+Book emblem ignition, light-ray fan, metallic sheen, embers)
    // Act 3: 2.7 - 4.3s (3D starfield parallax, horizon arc, regal title reveal & letter-spacing contraction)
    // Act 4: 4.3 - 5.0s (Velvet zoom-through fade-out)
    val act1P = (elapsedSec / 1.2f).coerceIn(0f, 1f)
    val act2P = ((elapsedSec - 1.2f) / 1.5f).coerceIn(0f, 1f)
    val act3P = ((elapsedSec - 2.7f) / 1.6f).coerceIn(0f, 1f)
    val act4P = ((elapsedSec - 4.3f) / 0.7f).coerceIn(0f, 1f)

    val exitScale = 1f + act4P * 0.14f
    val exitAlpha = (1f - act4P).coerceIn(0f, 1f)

    val spiralStars = remember {
        val rng = Random(9187)
        List(75) {
            Triple(
                rng.nextFloat() * 2f * PI.toFloat(),
                0.35f + rng.nextFloat() * 0.85f,
                if (rng.nextFloat() > 0.65f) CosmicColors.IvoryGold else CosmicColors.CosmicBlue
            )
        }
    }
    val parallaxStars = remember {
        val rng = Random(4419)
        List(90) {
            Triple(
                rng.nextFloat(),
                rng.nextFloat(),
                0.4f + rng.nextFloat() * 1.4f
            )
        }
    }
    val embers = remember {
        val rng = Random(7721)
        List(32) {
            Triple(
                (rng.nextFloat() - 0.5f) * 2f,
                0.4f + rng.nextFloat() * 0.9f,
                rng.nextFloat() * 0.8f
            )
        }
    }

    // EaseOutCubic helper
    val logoEase = 1f - (1f - (act2P * 1.35f).coerceIn(0f, 1f)).pow(3)
    val logoScale = if (elapsedSec < 1.2f) 0f else (0.52f + 0.48f * logoEase)
    val logoAlpha = if (elapsedSec < 1.2f) 0f else (act2P * 2.5f).coerceIn(0f, 1f)
    val sheenProgress = if (elapsedSec in 1.7f..2.6f) ((elapsedSec - 1.7f) / 0.9f) else -1f

    Box(
        modifier = Modifier
            .fillMaxSize()
            .alpha(exitAlpha)
            .scale(exitScale)
            .background(CosmicColors.DeepObsidian)
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val w = size.width
            val h = size.height
            val cx = w / 2f
            val cy = h * 0.43f
            val baseR = minOf(w, h) * 0.32f

            // Subtle warm nebula mist
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(
                        CosmicColors.AntiqueBronze.copy(alpha = 0.16f + act2P * 0.12f),
                        CosmicColors.DeepCopper.copy(alpha = 0.08f),
                        Color.Transparent
                    ),
                    center = Offset(cx, cy),
                    radius = baseR * 2.2f
                ),
                radius = baseR * 2.2f,
                center = Offset(cx, cy)
            )

            // ACT 1: Concentric golden astrolabe rings drawing themselves + inward spiraling stardust
            val sweep1 = act1P * 360f
            val ringFade = (1f - act4P * 0.8f)
            drawArc(
                color = CosmicColors.Gold.copy(alpha = 0.45f * ringFade),
                startAngle = -90f,
                sweepAngle = sweep1,
                useCenter = false,
                topLeft = Offset(cx - baseR * 0.82f, cy - baseR * 0.82f),
                size = Size(baseR * 1.64f, baseR * 1.64f),
                style = Stroke(width = 1.4.dp.toPx(), cap = StrokeCap.Round)
            )
            val sweep2 = ((act1P - 0.18f) / 0.82f).coerceIn(0f, 1f) * 360f
            if (sweep2 > 0f) {
                drawArc(
                    color = CosmicColors.GoldBright.copy(alpha = 0.30f * ringFade),
                    startAngle = 90f,
                    sweepAngle = -sweep2,
                    useCenter = false,
                    topLeft = Offset(cx - baseR * 1.06f, cy - baseR * 1.06f),
                    size = Size(baseR * 2.12f, baseR * 2.12f),
                    style = Stroke(width = 1.dp.toPx(), cap = StrokeCap.Round)
                )
            }

            // Inward spiraling stardust during Act 1 & early Act 2
            val spiralAlpha = if (elapsedSec < 1.5f) 1f else (1f - (elapsedSec - 1.5f) / 0.8f).coerceIn(0f, 1f)
            if (spiralAlpha > 0f) {
                for ((ang0, distFrac, col) in spiralStars) {
                    val pull = (1f - act1P * 0.85f).coerceAtLeast(0.05f)
                    val ang = ang0 + act1P * 2.8f
                    val dist = distFrac * baseR * 1.9f * pull
                    val px = cx + cos(ang) * dist
                    val py = cy + sin(ang) * dist
                    drawCircle(
                        color = col.copy(alpha = 0.72f * spiralAlpha),
                        radius = (1.1f + distFrac) * density * 0.65f,
                        center = Offset(px, py)
                    )
                }
            }

            // ACT 2: Golden Supernova Shockwave + Upward Spine Light Rays + Rising Embers
            if (act2P > 0f) {
                val waveR = act2P * maxOf(w, h) * 0.82f
                val waveAlpha = (1f - act2P).pow(1.4f) * 0.68f
                if (waveAlpha > 0.01f) {
                    drawCircle(
                        color = CosmicColors.GoldBright.copy(alpha = waveAlpha),
                        radius = waveR,
                        center = Offset(cx, cy),
                        style = Stroke(width = (3.2f * (1f - act2P * 0.7f)).dp.toPx())
                    )
                }

                // Unfolding golden light-ray fan from book spine
                val rayStrength = sin(act2P.coerceAtMost(0.85f) * PI.toFloat()).coerceAtLeast(0.25f * (1f - act4P))
                val rayFan = Path().apply {
                    moveTo(cx - 26.dp.toPx(), cy + 12.dp.toPx())
                    lineTo(cx - 88.dp.toPx(), cy - 125.dp.toPx())
                    lineTo(cx + 88.dp.toPx(), cy - 125.dp.toPx())
                    lineTo(cx + 26.dp.toPx(), cy + 12.dp.toPx())
                    close()
                }
                drawPath(
                    path = rayFan,
                    brush = Brush.verticalGradient(
                        colors = listOf(
                            Color.Transparent,
                            CosmicColors.GoldBright.copy(alpha = 0.22f * rayStrength)
                        ),
                        startY = cy - 125.dp.toPx(),
                        endY = cy + 12.dp.toPx()
                    )
                )

                // Delicate rising ember sparks
                for ((xSpread, speed, delayFrac) in embers) {
                    val localT = ((elapsedSec - 1.25f - delayFrac) / 2.2f).coerceIn(0f, 1f)
                    if (localT > 0f && localT < 1f) {
                        val ex = cx + xSpread * baseR * 0.85f
                        val ey = cy + 28.dp.toPx() - localT * 140.dp.toPx() * speed
                        drawCircle(
                            color = CosmicColors.IvoryGold.copy(alpha = (1f - localT) * 0.78f),
                            radius = (1.2f + speed) * density * 0.55f,
                            center = Offset(ex, ey)
                        )
                    }
                }
            }

            // ACT 3: Deep Starfield Parallax + Soft Glowing Cosmic Horizon Arc
            if (act3P > 0f) {
                for ((xf, yf, depth) in parallaxStars) {
                    val px = ((xf + act3P * 0.04f * depth) % 1f) * w
                    val py = ((yf - act3P * 0.025f * depth + 2f) % 1f) * h
                    drawCircle(
                        color = CosmicColors.Ink.copy(alpha = 0.52f * act3P * (depth / 1.8f).coerceAtMost(1f)),
                        radius = depth * density * 0.55f,
                        center = Offset(px, py)
                    )
                }

                // Soft horizon arc behind title
                val horizonY = h * 0.76f
                drawCircle(
                    brush = Brush.radialGradient(
                        colors = listOf(
                            CosmicColors.Gold.copy(alpha = 0.22f * act3P),
                            CosmicColors.Copper.copy(alpha = 0.06f * act3P),
                            Color.Transparent
                        ),
                        center = Offset(cx, horizonY + baseR * 1.45f),
                        radius = baseR * 2.1f
                    ),
                    radius = baseR * 2.1f,
                    center = Offset(cx, horizonY + baseR * 1.45f)
                )
            }
        }

        // Centered Logo + Act 3 Regal Title Reveal
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 24.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier
                    .scale(logoScale)
                    .alpha(logoAlpha),
                contentAlignment = Alignment.Center
            ) {
                AkBookEmblem(
                    size = 148.dp,
                    showAstrolabeRing = true,
                    auraIntensity = act2P.coerceAtLeast(0.4f),
                    sheenProgress = sheenProgress
                )
            }

            Spacer(modifier = Modifier.height(26.dp))

            val titleAlpha = (act3P * 1.8f).coerceIn(0f, 1f)
            val contractedSpacing = (7.5f - act3P * 5.0f).coerceAtLeast(2.4f).sp
            val lineWidthFraction = (act3P * 1.4f).coerceIn(0f, 1f)

            Column(
                modifier = Modifier.alpha(titleAlpha),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = ui.splashKicker,
                    style = MaterialTheme.typography.labelSmall,
                    color = CosmicColors.Gold.copy(alpha = 0.88f),
                    letterSpacing = 1.8.sp,
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = ui.splashTitle,
                    style = TextStyle(
                        fontFamily = FontFamily.Serif,
                        fontWeight = FontWeight.Bold,
                        fontSize = 25.sp,
                        letterSpacing = contractedSpacing,
                        brush = Brush.linearGradient(
                            colors = listOf(
                                CosmicColors.IvoryGold,
                                CosmicColors.GoldBright,
                                CosmicColors.Gold
                            )
                        )
                    ),
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(10.dp))

                // Expanding Gold Hairline Ornaments (✦)
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center,
                    modifier = Modifier.fillMaxWidth(0.68f * lineWidthFraction + 0.05f)
                ) {
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .height(1.dp)
                            .background(
                                Brush.horizontalGradient(
                                    colors = listOf(Color.Transparent, CosmicColors.Gold)
                                )
                            )
                    )
                    Text(
                        text = " ✦ ",
                        color = CosmicColors.IvoryGold,
                        fontSize = 12.sp
                    )
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .height(1.dp)
                            .background(
                                Brush.horizontalGradient(
                                    colors = listOf(CosmicColors.Gold, Color.Transparent)
                                )
                            )
                    )
                }

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = ui.splashSubtitle,
                    style = MaterialTheme.typography.bodyMedium,
                    color = CosmicColors.Muted,
                    textAlign = TextAlign.Center
                )
            }
        }

        // Instant Skip Button
        Surface(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 44.dp)
                .clickable { onFinished() },
            shape = RoundedCornerShape(50),
            color = CosmicColors.Surface.copy(alpha = 0.9f),
            border = BorderStroke(1.dp, CosmicColors.BorderSubtle)
        ) {
            Text(
                text = ui.splashEnterBtn,
                style = MaterialTheme.typography.labelMedium,
                color = CosmicColors.GoldBright,
                modifier = Modifier.padding(horizontal = 20.dp, vertical = 10.dp)
            )
        }
    }
}

@Composable
fun CosmicArtifactArtwork(
    artType: String,
    seedKey: String,
    modifier: Modifier = Modifier
) {
    val seed = remember(seedKey) { seedKey.hashCode() }
    Canvas(modifier = modifier.background(Color(0xFF0A0705))) {
        val w = size.width
        val h = size.height
        val cx = w / 2f
        val cy = h / 2f
        val r = minOf(w, h) * 0.42f
        val rng = Random(seed)

        // Background star dust for every cosmic artwork
        for (i in 0 until 42) {
            val sx = rng.nextFloat() * w
            val sy = rng.nextFloat() * h
            val sr = (0.7f + rng.nextFloat() * 1.4f) * density * 0.6f
            val alpha = 0.25f + rng.nextFloat() * 0.6f
            drawCircle(
                color = (if (i % 5 == 0) CosmicColors.CosmicBlue else CosmicColors.Ink).copy(alpha = alpha),
                radius = sr,
                center = Offset(sx, sy)
            )
        }

        when (artType) {
            "blackhole", "hawking" -> {
                drawCircle(
                    brush = Brush.radialGradient(
                        colors = listOf(
                            Color(0x00000000),
                            CosmicColors.GoldBright.copy(alpha = 0.55f),
                            CosmicColors.Copper.copy(alpha = 0.35f),
                            Color.Transparent
                        ),
                        center = Offset(cx, cy),
                        radius = r * 1.45f
                    ),
                    radius = r * 1.45f,
                    center = Offset(cx, cy)
                )
                drawOval(
                    color = CosmicColors.Gold.copy(alpha = 0.72f),
                    topLeft = Offset(cx - r * 1.25f, cy - r * 0.32f),
                    size = Size(r * 2.5f, r * 0.64f),
                    style = Stroke(width = 3.dp.toPx())
                )
                drawCircle(color = Color(0xFF030202), radius = r * 0.52f, center = Offset(cx, cy))
                drawCircle(
                    color = CosmicColors.GoldBright.copy(alpha = 0.8f),
                    radius = r * 0.52f,
                    center = Offset(cx, cy),
                    style = Stroke(width = 1.6.dp.toPx())
                )
            }

            "earth" -> {
                drawCircle(
                    brush = Brush.radialGradient(
                        colors = listOf(CosmicColors.CosmicBlue.copy(alpha = 0.45f), Color.Transparent),
                        center = Offset(cx, cy),
                        radius = r * 1.2f
                    ),
                    radius = r * 1.2f,
                    center = Offset(cx, cy)
                )
                drawCircle(
                    brush = Brush.radialGradient(
                        colors = listOf(Color(0xFF6BB6FF), Color(0xFF1D4E89), Color(0xFF081A33)),
                        center = Offset(cx - r * 0.18f, cy - r * 0.18f),
                        radius = r * 0.8f
                    ),
                    radius = r * 0.62f,
                    center = Offset(cx, cy)
                )
                drawLine(
                    color = CosmicColors.GoldBright.copy(alpha = 0.25f),
                    start = Offset(0f, h * 0.18f),
                    end = Offset(w, h * 0.85f),
                    strokeWidth = r * 0.36f
                )
            }

            "nebula", "multiverse" -> {
                val colors = listOf(CosmicColors.Copper, CosmicColors.Gold, CosmicColors.CosmicBlue)
                for (i in 0 until 5) {
                    val ox = cx + (rng.nextFloat() - 0.5f) * w * 0.45f
                    val oy = cy + (rng.nextFloat() - 0.5f) * h * 0.45f
                    val rad = r * (0.55f + rng.nextFloat() * 0.65f)
                    val col = colors[i % colors.size]
                    drawCircle(
                        brush = Brush.radialGradient(
                            colors = listOf(col.copy(alpha = 0.36f), Color.Transparent),
                            center = Offset(ox, oy),
                            radius = rad
                        ),
                        radius = rad,
                        center = Offset(ox, oy)
                    )
                }
            }

            "evolution" -> {
                // Golden DNA double helix
                val strandA = Path()
                val strandB = Path()
                val steps = 28
                for (s in 0..steps) {
                    val t = s.toFloat() / steps
                    val y = h * 0.14f + t * h * 0.72f
                    val amp = r * 0.45f * sin(t * PI.toFloat() * 2.5f)
                    val x1 = cx + amp
                    val x2 = cx - amp
                    if (s == 0) {
                        strandA.moveTo(x1, y)
                        strandB.moveTo(x2, y)
                    } else {
                        strandA.lineTo(x1, y)
                        strandB.lineTo(x2, y)
                    }
                    if (s % 3 == 0) {
                        drawLine(
                            color = CosmicColors.Gold.copy(alpha = 0.42f),
                            start = Offset(x1, y),
                            end = Offset(x2, y),
                            strokeWidth = 1.2.dp.toPx()
                        )
                    }
                }
                drawPath(strandA, color = CosmicColors.GoldBright, style = Stroke(width = 2.dp.toPx(), cap = StrokeCap.Round))
                drawPath(strandB, color = CosmicColors.CosmicBlue, style = Stroke(width = 2.dp.toPx(), cap = StrokeCap.Round))
            }

            "time" -> {
                // Relativistic light cones & hourglass arcs
                val coneTop = Path().apply {
                    moveTo(cx, cy)
                    lineTo(cx - r * 0.75f, cy - r * 0.85f)
                    lineTo(cx + r * 0.75f, cy - r * 0.85f)
                    close()
                }
                val coneBot = Path().apply {
                    moveTo(cx, cy)
                    lineTo(cx - r * 0.75f, cy + r * 0.85f)
                    lineTo(cx + r * 0.75f, cy + r * 0.85f)
                    close()
                }
                drawPath(coneTop, color = CosmicColors.Gold.copy(alpha = 0.18f))
                drawPath(coneBot, color = CosmicColors.CosmicBlue.copy(alpha = 0.14f))
                drawPath(coneTop, color = CosmicColors.GoldBright.copy(alpha = 0.75f), style = Stroke(width = 1.5.dp.toPx()))
                drawPath(coneBot, color = CosmicColors.CosmicBlue.copy(alpha = 0.65f), style = Stroke(width = 1.5.dp.toPx()))
                drawCircle(color = CosmicColors.IvoryGold, radius = 4.dp.toPx(), center = Offset(cx, cy))
            }

            "quantum", "orbital", "pulsar" -> {
                drawCircle(
                    brush = Brush.radialGradient(
                        colors = listOf(CosmicColors.GoldBright, CosmicColors.Copper.copy(alpha = 0.4f), Color.Transparent),
                        center = Offset(cx, cy),
                        radius = r * 0.85f
                    ),
                    radius = r * 0.85f,
                    center = Offset(cx, cy)
                )
                for (ring in 1..3) {
                    drawCircle(
                        color = (if (ring == 2) CosmicColors.CosmicBlue else CosmicColors.Gold).copy(alpha = 0.55f),
                        radius = r * (0.36f + ring * 0.24f),
                        center = Offset(cx, cy),
                        style = Stroke(width = 1.3.dp.toPx())
                    )
                }
                drawCircle(color = CosmicColors.GoldBright, radius = 4.dp.toPx(), center = Offset(cx - r * 0.6f, cy))
                drawCircle(color = CosmicColors.CosmicBlue, radius = 4.dp.toPx(), center = Offset(cx + r * 0.6f, cy))
            }

            "neural", "cosmicweb" -> {
                val pts = List(14) {
                    Offset(w * (0.14f + rng.nextFloat() * 0.72f), h * (0.14f + rng.nextFloat() * 0.72f))
                }
                for (i in pts.indices) {
                    for (j in i + 1 until pts.size) {
                        val dx = pts[i].x - pts[j].x
                        val dy = pts[i].y - pts[j].y
                        if (dx * dx + dy * dy < (r * 1.5f) * (r * 1.5f)) {
                            drawLine(
                                color = CosmicColors.Gold.copy(alpha = 0.28f),
                                start = pts[i],
                                end = pts[j],
                                strokeWidth = 1.dp.toPx()
                            )
                        }
                    }
                    drawCircle(color = CosmicColors.GoldBright.copy(alpha = 0.85f), radius = 3.dp.toPx(), center = pts[i])
                }
            }

            "waves", "tunnel", "cmb" -> {
                for (row in -3..3) {
                    val baseY = cy + row * (h * 0.08f)
                    val path = Path()
                    val steps = 36
                    for (s in 0..steps) {
                        val px = (s.toFloat() / steps) * w
                        val py = baseY + sin(s * 0.45f + row * 0.7f) * (h * 0.055f)
                        if (s == 0) path.moveTo(px, py) else path.lineTo(px, py)
                    }
                    drawPath(
                        path = path,
                        color = (if (row % 2 == 0) CosmicColors.Gold else CosmicColors.CosmicBlue).copy(alpha = 0.48f),
                        style = Stroke(width = 1.4.dp.toPx(), cap = StrokeCap.Round)
                    )
                }
            }

            "eclipse", "cave", "abyss" -> {
                drawCircle(
                    brush = Brush.radialGradient(
                        colors = listOf(CosmicColors.GoldBright.copy(alpha = 0.65f), Color.Transparent),
                        center = Offset(cx, cy),
                        radius = r * 1.05f
                    ),
                    radius = r * 1.05f,
                    center = Offset(cx, cy)
                )
                drawCircle(color = Color(0xFF070504), radius = r * 0.56f, center = Offset(cx, cy))
                drawCircle(
                    color = CosmicColors.GoldBright.copy(alpha = 0.85f),
                    radius = r * 0.56f,
                    center = Offset(cx, cy),
                    style = Stroke(width = 2.dp.toPx())
                )
            }

            "prism" -> {
                val tri = Path().apply {
                    moveTo(cx, cy - r * 0.62f)
                    lineTo(cx - r * 0.58f, cy + r * 0.48f)
                    lineTo(cx + r * 0.58f, cy + r * 0.48f)
                    close()
                }
                drawPath(tri, color = CosmicColors.Gold.copy(alpha = 0.14f))
                drawPath(tri, color = CosmicColors.GoldBright.copy(alpha = 0.8f), style = Stroke(width = 1.8.dp.toPx()))
                drawLine(CosmicColors.Ink.copy(alpha = 0.7f), Offset(0f, cy), Offset(cx - r * 0.25f, cy), strokeWidth = 2.dp.toPx())
                drawLine(CosmicColors.GoldBright.copy(alpha = 0.75f), Offset(cx + r * 0.25f, cy), Offset(w, cy - r * 0.25f), strokeWidth = 1.8.dp.toPx())
                drawLine(CosmicColors.CosmicBlue.copy(alpha = 0.75f), Offset(cx + r * 0.25f, cy), Offset(w, cy + r * 0.28f), strokeWidth = 1.8.dp.toPx())
            }

            else -> {
                drawDeepFieldOrHorizon(cx, cy, r, w, h, rng)
            }
        }
    }
}

private fun DrawScope.drawDeepFieldOrHorizon(
    cx: Float,
    cy: Float,
    r: Float,
    w: Float,
    h: Float,
    rng: Random
) {
    drawCircle(
        brush = Brush.radialGradient(
            colors = listOf(CosmicColors.Gold.copy(alpha = 0.28f), CosmicColors.Copper.copy(alpha = 0.12f), Color.Transparent),
            center = Offset(cx, cy),
            radius = r * 1.25f
        ),
        radius = r * 1.25f,
        center = Offset(cx, cy)
    )
    for (i in 0 until 8) {
        val gx = w * (0.18f + rng.nextFloat() * 0.64f)
        val gy = h * (0.18f + rng.nextFloat() * 0.64f)
        val gr = r * (0.08f + rng.nextFloat() * 0.14f)
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(
                    (if (i % 2 == 0) CosmicColors.GoldBright else CosmicColors.CosmicBlue).copy(alpha = 0.55f),
                    Color.Transparent
                ),
                center = Offset(gx, gy),
                radius = gr
            ),
            radius = gr,
            center = Offset(gx, gy)
        )
    }
}
