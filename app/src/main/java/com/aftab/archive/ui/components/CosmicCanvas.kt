package com.aftab.archive.ui.components

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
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
import com.aftab.archive.ui.theme.CosmicColors
import kotlin.math.PI
import kotlin.math.abs
import kotlin.math.cos
import kotlin.math.hypot
import kotlin.math.pow
import kotlin.math.sin
import kotlin.random.Random

private data class DeepStar(
    val xFrac: Float,
    val yFrac: Float,
    val radius: Float,
    val phase: Float,
    val speed: Float,
    val layer: Int, // 0 = distant, 1 = medium, 2 = bright hero sparkle
    val color: Color
)

private data class DustMote(
    val xFrac: Float,
    val yFrac: Float,
    val vx: Float,
    val vy: Float,
    val radius: Float,
    val phase: Float,
    val warm: Boolean
)

private data class MeteorState(
    var active: Boolean = false,
    var x: Float = 0f,
    var y: Float = 0f,
    var vx: Float = 0f,
    var vy: Float = 0f,
    var life: Float = 0f,
    var length: Float = 90f,
    var warm: Boolean = true
)

/**
 * True "Zinda Feel" 60fps Live Deep Universe Canvas:
 * - 4 visible slow-drifting warm amber, burnt bronze & deep-space indigo nebula clouds
 * - 135 multi-depth twinkling stars + bright 4-point hero sparkle glints
 * - 32 drifting golden cosmic dust motes
 * - Periodic shooting stars / meteors every ~4 seconds
 */
@Composable
fun CosmicSkyBackdrop(
    paused: Boolean,
    modifier: Modifier = Modifier
) {
    val stars = remember {
        val rng = Random(13800)
        List(135) { i ->
            val layer = when {
                i < 75 -> 0
                i < 120 -> 1
                else -> 2
            }
            val pick = rng.nextFloat()
            val c = when {
                pick > 0.84f -> CosmicColors.CosmicBlue
                pick > 0.48f -> CosmicColors.GoldBright
                pick > 0.28f -> CosmicColors.IvoryGold
                else -> CosmicColors.Ink
            }
            DeepStar(
                xFrac = rng.nextFloat(),
                yFrac = rng.nextFloat(),
                radius = when (layer) {
                    0 -> 0.7f + rng.nextFloat() * 0.6f
                    1 -> 1.15f + rng.nextFloat() * 1.0f
                    else -> 1.9f + rng.nextFloat() * 0.9f
                },
                phase = rng.nextFloat() * (2f * PI.toFloat()),
                speed = 0.7f + rng.nextFloat() * 1.8f,
                layer = layer,
                color = c
            )
        }
    }

    val dustMotes = remember {
        val rng = Random(4279)
        List(32) {
            DustMote(
                xFrac = rng.nextFloat(),
                yFrac = rng.nextFloat(),
                vx = 0.005f + rng.nextFloat() * 0.009f,
                vy = -(0.007f + rng.nextFloat() * 0.012f),
                radius = 1.2f + rng.nextFloat() * 1.8f,
                phase = rng.nextFloat() * (2f * PI.toFloat()),
                warm = rng.nextFloat() > 0.25f
            )
        }
    }

    val meteors = remember { List(2) { MeteorState() } }
    var timeSec by remember { mutableFloatStateOf(0f) }

    LaunchedEffect(paused) {
        if (paused) return@LaunchedEffect
        var lastNs = 0L
        var nextMeteorAt = 1.6f
        val rng = Random(8831)
        while (true) {
            withFrameNanos { ns ->
                if (lastNs != 0L) {
                    val dt = ((ns - lastNs) / 1_000_000_000f).coerceAtMost(0.05f)
                    timeSec += dt
                    if (timeSec >= nextMeteorAt) {
                        val slot = meteors.firstOrNull { !it.active }
                        if (slot != null) {
                            val fromRight = rng.nextBoolean()
                            slot.active = true
                            slot.x = if (fromRight) 0.55f + rng.nextFloat() * 0.42f else rng.nextFloat() * 0.45f
                            slot.y = 0.04f + rng.nextFloat() * 0.30f
                            val speed = 0.52f + rng.nextFloat() * 0.28f
                            val angle = if (fromRight) 2.38f else 0.72f
                            slot.vx = cos(angle) * speed
                            slot.vy = sin(angle) * speed
                            slot.life = 1.0f
                            slot.length = 72f + rng.nextFloat() * 58f
                            slot.warm = rng.nextFloat() > 0.3f
                        }
                        nextMeteorAt = timeSec + 3.4f + rng.nextFloat() * 2.1f
                    }
                    for (m in meteors) {
                        if (m.active) {
                            m.x += m.vx * dt
                            m.y += m.vy * dt
                            m.life -= dt * 1.15f
                            if (m.life <= 0f || m.x < -0.15f || m.x > 1.15f || m.y > 1.15f) {
                                m.active = false
                            }
                        }
                    }
                }
                lastNs = ns
            }
        }
    }

    Canvas(
        modifier = modifier
            .fillMaxSize()
            .background(CosmicColors.DeepObsidian)
    ) {
        val w = size.width
        val h = size.height
        val minDim = minOf(w, h)

        // 1. Drifting Translucent Nebula Clouds (Warm Amber, Crimson-Bronze, Deep Indigo, Golden Core)
        val dx1 = sin(timeSec * 0.16f) * w * 0.08f
        val dy1 = cos(timeSec * 0.13f) * h * 0.06f
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(
                    CosmicColors.Copper.copy(alpha = 0.21f),
                    Color(0xFF7C2F16).copy(alpha = 0.12f),
                    Color.Transparent
                ),
                center = Offset(w * 0.20f + dx1, h * 0.24f + dy1),
                radius = minDim * 0.82f
            ),
            radius = minDim * 0.82f,
            center = Offset(w * 0.20f + dx1, h * 0.24f + dy1)
        )

        val dx2 = cos(timeSec * 0.14f) * w * 0.07f
        val dy2 = sin(timeSec * 0.17f) * h * 0.07f
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(
                    Color(0xFF233064).copy(alpha = 0.20f),
                    Color(0xFF473068).copy(alpha = 0.10f),
                    Color.Transparent
                ),
                center = Offset(w * 0.84f + dx2, h * 0.62f + dy2),
                radius = minDim * 0.85f
            ),
            radius = minDim * 0.85f,
            center = Offset(w * 0.84f + dx2, h * 0.62f + dy2)
        )

        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(
                    CosmicColors.GoldBright.copy(alpha = 0.13f),
                    Color(0xFF6E2C14).copy(alpha = 0.10f),
                    Color.Transparent
                ),
                center = Offset(w * 0.56f - dx1 * 0.7f, h * 0.82f + dy2 * 0.6f),
                radius = minDim * 0.72f
            ),
            radius = minDim * 0.72f,
            center = Offset(w * 0.56f - dx1 * 0.7f, h * 0.82f + dy2 * 0.6f)
        )

        // Subtle central golden cosmic breath
        val coreBreath = 0.85f + 0.15f * sin(timeSec * 0.6f)
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(
                    CosmicColors.Gold.copy(alpha = 0.12f * coreBreath),
                    Color.Transparent
                ),
                center = Offset(w * 0.5f, h * 0.40f),
                radius = minDim * 0.65f
            ),
            radius = minDim * 0.65f,
            center = Offset(w * 0.5f, h * 0.40f)
        )

        // 2. Multi-Depth Twinkling Stars + Hero Cross-Sparkles
        for (star in stars) {
            val layerMult = when (star.layer) {
                0 -> 0.45f
                1 -> 0.85f
                else -> 1.25f
            }
            val driftX = (star.xFrac + timeSec * 0.0042f * layerMult) % 1f
            val driftY = (star.yFrac - timeSec * 0.0022f * layerMult + 10f) % 1f
            val px = driftX * w
            val py = driftY * h
            val twinkle = 0.35f + 0.65f * abs(sin(timeSec * star.speed + star.phase))
            val rPx = star.radius * density * 0.68f

            if (star.layer == 2) {
                // Soft halo + 4-point hero sparkle glint
                drawCircle(
                    color = star.color.copy(alpha = twinkle * 0.28f),
                    radius = rPx * 3.0f,
                    center = Offset(px, py)
                )
                val flare = rPx * (2.6f + 1.4f * twinkle)
                drawLine(
                    color = star.color.copy(alpha = twinkle * 0.75f),
                    start = Offset(px - flare, py),
                    end = Offset(px + flare, py),
                    strokeWidth = 0.8.dp.toPx(),
                    cap = StrokeCap.Round
                )
                drawLine(
                    color = star.color.copy(alpha = twinkle * 0.75f),
                    start = Offset(px, py - flare),
                    end = Offset(px, py + flare),
                    strokeWidth = 0.8.dp.toPx(),
                    cap = StrokeCap.Round
                )
            }

            drawCircle(
                color = star.color.copy(alpha = (0.45f + 0.55f * twinkle)),
                radius = rPx,
                center = Offset(px, py)
            )
        }

        // 3. Floating Golden Cosmic Dust Motes
        for (mote in dustMotes) {
            val mx = ((mote.xFrac + timeSec * mote.vx) % 1f + 1f) % 1f * w
            val my = ((mote.yFrac + timeSec * mote.vy) % 1f + 1f) % 1f * h
            val pulse = 0.38f + 0.62f * abs(sin(timeSec * 1.3f + mote.phase))
            val col = if (mote.warm) CosmicColors.GoldBright else CosmicColors.CosmicBlue
            drawCircle(
                color = col.copy(alpha = 0.36f * pulse),
                radius = mote.radius * density * 0.55f,
                center = Offset(mx, my)
            )
        }

        // 4. Live Shooting Stars / Meteors
        for (m in meteors) {
            if (!m.active || m.life <= 0f) continue
            val hx = m.x * w
            val hy = m.y * h
            val mag = hypot(m.vx, m.vy).coerceAtLeast(0.001f)
            val tailLen = m.length * density * 0.65f
            val tx = hx - (m.vx / mag) * tailLen
            val ty = hy - (m.vy / mag) * tailLen
            val headColor = if (m.warm) CosmicColors.IvoryGold else CosmicColors.CosmicBlue
            val alpha = m.life.coerceIn(0f, 1f) * 0.9f

            drawLine(
                brush = Brush.linearGradient(
                    colors = listOf(headColor.copy(alpha = alpha), Color.Transparent),
                    start = Offset(hx, hy),
                    end = Offset(tx, ty)
                ),
                start = Offset(hx, hy),
                end = Offset(tx, ty),
                strokeWidth = 2.0.dp.toPx(),
                cap = StrokeCap.Round
            )
            drawCircle(
                color = CosmicColors.IvoryGold.copy(alpha = alpha),
                radius = 2.2.dp.toPx(),
                center = Offset(hx, hy)
            )
        }
    }
}

/**
 * Exact port of live website's sleek Obsidian & Antique-Gold Medallion Logo (`assets/icon.svg` / `.brand-emblem`):
 * - Dark obsidian medallion with ONE tightly-fitted brushed-gold border (zero colliding outer rings)
 * - Upward golden knowledge rays behind the book
 * - Pulsing 4-point celestial diamond star
 * - Architectural AK monogram + silky optional light-sheen sweep
 * - Gold-trimmed Open Ancient Book with dark obsidian inner pages & glowing spine
 */
@Composable
fun AftabArchiveLogo(
    size: Dp = 42.dp,
    animatePulse: Boolean = false,
    sheenProgress: Float = -1f
) {
    val starPulse = if (animatePulse) {
        val inf = rememberInfiniteTransition(label = "logoStarPulse")
        val p by inf.animateFloat(
            initialValue = 0.72f,
            targetValue = 1.12f,
            animationSpec = infiniteRepeatable(
                animation = tween(1900, easing = LinearEasing),
                repeatMode = RepeatMode.Reverse
            ),
            label = "starPulse"
        )
        p
    } else {
        1f
    }

    Canvas(modifier = Modifier.size(size)) {
        val w = this.size.width
        val h = this.size.height
        val cx = w / 2f
        val cy = h / 2f
        val r = minOf(w, h) * 0.465f
        val s = w / 64f // Exact 64x64 viewBox coordinate system from website header!

        val goldBrush = Brush.linearGradient(
            colors = listOf(
                CosmicColors.IvoryGold,
                CosmicColors.GoldBright,
                CosmicColors.Copper,
                CosmicColors.AntiqueBronze
            ),
            start = Offset(10f * s, 8f * s),
            end = Offset(54f * s, 56f * s)
        )

        // 1. Inner Obsidian Medallion (#24150c -> #120905 -> #070403)
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(
                    Color(0xFF24150C),
                    Color(0xFF120905),
                    CosmicColors.DeepObsidian
                ),
                center = Offset(cx * 0.88f, cy * 0.68f),
                radius = r * 1.45f
            ),
            radius = r,
            center = Offset(cx, cy)
        )

        // Single clean brushed-gold outer rim + delicate inner hairline
        drawCircle(
            brush = goldBrush,
            radius = r,
            center = Offset(cx, cy),
            style = Stroke(width = 1.45f * s)
        )
        drawCircle(
            color = CosmicColors.GoldBright.copy(alpha = 0.22f),
            radius = r * 0.91f,
            center = Offset(cx, cy),
            style = Stroke(width = 0.6f * s)
        )

        // 2. Upward Golden Knowledge Rays Behind Book (M32 41 L21.5 16 L42.5 16 Z)
        val rays = Path().apply {
            moveTo(32f * s, 41f * s)
            lineTo(21.5f * s, 16f * s)
            lineTo(42.5f * s, 16f * s)
            close()
        }
        drawPath(
            path = rays,
            brush = Brush.verticalGradient(
                colors = listOf(
                    Color.Transparent,
                    CosmicColors.GoldBright.copy(alpha = 0.34f)
                ),
                startY = 16f * s,
                endY = 41f * s
            )
        )

        // 3. Crowning 4-Point Celestial Diamond Star
        val starR = starPulse.coerceIn(0.8f, 1.15f)
        val star = Path().apply {
            moveTo(32f * s, (13.3f - 3.8f * starR) * s)
            lineTo((32f + 1.1f * starR) * s, (13.3f - 1.1f * starR) * s)
            lineTo((32f + 3.8f * starR) * s, 13.3f * s)
            lineTo((32f + 1.1f * starR) * s, (13.3f + 1.1f * starR) * s)
            lineTo(32f * s, (13.3f + 3.8f * starR) * s)
            lineTo((32f - 1.1f * starR) * s, (13.3f + 1.1f * starR) * s)
            lineTo((32f - 3.8f * starR) * s, 13.3f * s)
            lineTo((32f - 1.1f * starR) * s, (13.3f - 1.1f * starR) * s)
            close()
        }
        drawPath(star, brush = goldBrush)

        // 4. Architectural Serif AK Monogram (Shadow + Brushed Gold)
        val pathA = Path().apply {
            moveTo(24.7f * s, 21.8f * s)
            lineTo(26.6f * s, 21.8f * s)
            lineTo(30.9f * s, 34.4f * s)
            lineTo(28.9f * s, 34.4f * s)
            lineTo(27.6f * s, 30.7f * s)
            lineTo(22.2f * s, 30.7f * s)
            lineTo(21.1f * s, 34.4f * s)
            lineTo(19.6f * s, 34.4f * s)
            close()
        }
        val pathAShadow = Path().apply { addPath(pathA, Offset(0f, 0.7f * s)) }
        drawPath(pathAShadow, color = Color(0xCC040201))
        drawPath(pathA, brush = goldBrush)

        val cutA = Path().apply {
            moveTo(25.3f * s, 24.3f * s)
            lineTo(22.8f * s, 29.4f * s)
            lineTo(27.1f * s, 29.4f * s)
            close()
        }
        drawPath(cutA, color = Color(0xFF160B06))

        // Foot serifs A
        drawRect(color = CosmicColors.GoldBright, topLeft = Offset(18.5f * s, 33.8f * s), size = Size(3.6f * s, 1.0f * s))
        drawRect(color = CosmicColors.Copper, topLeft = Offset(27.8f * s, 33.8f * s), size = Size(4.0f * s, 1.0f * s))

        val pathK = Path().apply {
            moveTo(34.7f * s, 21.8f * s)
            lineTo(36.7f * s, 21.8f * s)
            lineTo(36.7f * s, 27.6f * s)
            lineTo(43.2f * s, 21.8f * s)
            lineTo(45.1f * s, 21.8f * s)
            lineTo(38.9f * s, 27.3f * s)
            lineTo(45.8f * s, 34.4f * s)
            lineTo(43.6f * s, 34.4f * s)
            lineTo(37.6f * s, 28.3f * s)
            lineTo(36.7f * s, 29.2f * s)
            lineTo(36.7f * s, 34.4f * s)
            lineTo(34.7f * s, 34.4f * s)
            close()
        }
        val pathKShadow = Path().apply { addPath(pathK, Offset(0f, 0.7f * s)) }
        drawPath(pathKShadow, color = Color(0xCC040201))
        drawPath(pathK, brush = goldBrush)

        // K serifs
        drawRect(color = CosmicColors.IvoryGold, topLeft = Offset(33.5f * s, 21.8f * s), size = Size(4.3f * s, 1.0f * s))
        drawRect(color = CosmicColors.IvoryGold, topLeft = Offset(42.2f * s, 21.8f * s), size = Size(3.9f * s, 1.0f * s))
        drawRect(color = CosmicColors.Copper, topLeft = Offset(33.5f * s, 33.8f * s), size = Size(4.3f * s, 1.0f * s))
        drawRect(color = CosmicColors.AntiqueBronze, topLeft = Offset(42.6f * s, 33.8f * s), size = Size(4.1f * s, 1.0f * s))

        // Silky diagonal sheen sweep across medallion
        if (sheenProgress in 0f..1f) {
            val sx = (12f + sheenProgress * 40f) * s
            drawLine(
                color = CosmicColors.IvoryGold.copy(alpha = 0.58f * sin(sheenProgress * PI.toFloat())),
                start = Offset(sx - 7f * s, 44f * s),
                end = Offset(sx + 7f * s, 16f * s),
                strokeWidth = 3.2f * s,
                cap = StrokeCap.Round
            )
        }

        // 5. Sculpted Open Ancient Book (Gold Outer Silhouette + Dark Recessed Inner Pages)
        val bookOuter = Path().apply {
            moveTo(15.5f * s, 40.5f * s)
            quadraticBezierTo(23.8f * s, 36.8f * s, 32.0f * s, 41.2f * s)
            quadraticBezierTo(40.2f * s, 36.8f * s, 48.5f * s, 40.5f * s)
            lineTo(46.8f * s, 48.2f * s)
            quadraticBezierTo(39.5f * s, 44.6f * s, 32.0f * s, 48.4f * s)
            quadraticBezierTo(24.5f * s, 44.6f * s, 17.2f * s, 48.2f * s)
            close()
        }
        drawPath(bookOuter, brush = goldBrush, alpha = 0.96f)

        val leftInner = Path().apply {
            moveTo(17.2f * s, 41.6f * s)
            quadraticBezierTo(24.4f * s, 38.4f * s, 31.4f * s, 42.1f * s)
            lineTo(31.4f * s, 47.2f * s)
            quadraticBezierTo(24.4f * s, 43.8f * s, 18.4f * s, 47.0f * s)
            close()
        }
        drawPath(leftInner, color = Color(0xFF140B06), alpha = 0.92f)

        val rightInner = Path().apply {
            moveTo(46.8f * s, 41.6f * s)
            quadraticBezierTo(39.6f * s, 38.4f * s, 32.6f * s, 42.1f * s)
            lineTo(32.6f * s, 47.2f * s)
            quadraticBezierTo(39.6f * s, 43.8f * s, 45.6f * s, 47.0f * s)
            close()
        }
        drawPath(rightInner, color = Color(0xFF140B06), alpha = 0.92f)

        // Glowing central spine + delicate page lines
        drawLine(
            color = CosmicColors.IvoryGold,
            start = Offset(32f * s, 41.2f * s),
            end = Offset(32f * s, 48.4f * s),
            strokeWidth = 0.95f * s,
            cap = StrokeCap.Round
        )
        val lines = Path().apply {
            moveTo(19.6f * s, 43.4f * s)
            quadraticBezierTo(25.2f * s, 41.3f * s, 29.8f * s, 43.7f * s)
            moveTo(44.4f * s, 43.4f * s)
            quadraticBezierTo(38.8f * s, 41.3f * s, 34.2f * s, 43.7f * s)
        }
        drawPath(
            path = lines,
            color = CosmicColors.GoldBright.copy(alpha = 0.55f),
            style = Stroke(width = 0.65f * s, cap = StrokeCap.Round)
        )
    }
}

/**
 * Fixed 3-Act Big Bang Splash Screen (~5.8s, instant skippable, replayable):
 * - Act 1 (0.0-1.0s): Singularity compression & inward light streaks
 * - Act 2 (1.0-2.5s): Big Bang plasma blast, expanding shockwave, lens flare, 160 3D warp-speed star trails
 * - Act 3 (2.5-5.2s): Clean centered AftabArchiveLogo (ZERO colliding extra rings!) + responsive single-line title
 * - Velvet cross-fade exit (5.2-5.8s)
 */
@Composable
fun CosmicSplashScreen(
    onFinished: () -> Unit
) {
    var elapsedSec by remember { mutableFloatStateOf(0f) }

    LaunchedEffect(Unit) {
        val totalSec = 5.8f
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

    val act1P = (elapsedSec / 1.0f).coerceIn(0f, 1f)
    val act2P = ((elapsedSec - 1.0f) / 1.5f).coerceIn(0f, 1f)
    val act3P = ((elapsedSec - 2.5f) / 2.7f).coerceIn(0f, 1f)
    val exitP = ((elapsedSec - 5.2f) / 0.6f).coerceIn(0f, 1f)

    val exitAlpha = (1f - exitP).coerceIn(0f, 1f)
    val exitScale = 1f + exitP * 0.08f

    val inwardStreaks = remember {
        val rng = Random(3104)
        List(44) {
            Triple(
                rng.nextFloat() * 2f * PI.toFloat(),
                0.35f + rng.nextFloat() * 0.65f,
                rng.nextFloat() > 0.35f
            )
        }
    }

    // 160 3D Warp-speed stars flying outward during Big Bang & settling into deep sky
    val warpStars = remember {
        val rng = Random(9402)
        List(160) {
            val ang = rng.nextFloat() * 2f * PI.toFloat()
            val spd = 0.25f + rng.nextFloat().pow(1.35f) * 1.15f
            val colPick = rng.nextFloat()
            val c = when {
                colPick > 0.78f -> CosmicColors.CosmicBlue
                colPick > 0.38f -> CosmicColors.GoldBright
                else -> CosmicColors.IvoryGold
            }
            Triple(ang, spd, c)
        }
    }

    val embers = remember {
        val rng = Random(7721)
        List(30) {
            Triple(
                (rng.nextFloat() - 0.5f) * 1.8f,
                0.5f + rng.nextFloat() * 0.9f,
                rng.nextFloat() * 0.9f
            )
        }
    }

    // Logo emergence from 2.4s onward with easeOutCubic
    val logoT = ((elapsedSec - 2.35f) / 0.95f).coerceIn(0f, 1f)
    val logoEase = 1f - (1f - logoT).pow(3)
    val logoScale = 0.68f + 0.32f * logoEase
    val logoAlpha = (logoT * 1.4f).coerceIn(0f, 1f)
    val sheenProgress = if (elapsedSec in 2.95f..3.95f) ((elapsedSec - 2.95f) / 1.0f) else -1f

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
            val cy = h * 0.42f
            val maxDim = maxOf(w, h)
            val minDim = minOf(w, h)

            // Subtle ambient warm nebula after Act 2 begins
            if (elapsedSec >= 1.0f) {
                val nebAlpha = ((elapsedSec - 1.0f) / 1.6f).coerceIn(0f, 1f)
                drawCircle(
                    brush = Brush.radialGradient(
                        colors = listOf(
                            CosmicColors.Copper.copy(alpha = 0.16f * nebAlpha),
                            Color(0xFF233064).copy(alpha = 0.10f * nebAlpha),
                            Color.Transparent
                        ),
                        center = Offset(cx, cy),
                        radius = minDim * 0.95f
                    ),
                    radius = minDim * 0.95f,
                    center = Offset(cx, cy)
                )
            }

            // ACT 1 (0.0s - 1.0s): Singularity Compression + Inward Light Streaks
            if (elapsedSec < 1.15f) {
                val compFade = if (elapsedSec < 1.0f) 1f else (1f - (elapsedSec - 1.0f) / 0.15f).coerceIn(0f, 1f)
                val coreR = (28f * (1f - act1P * 0.72f) + 6f) * density * 0.55f
                drawCircle(
                    brush = Brush.radialGradient(
                        colors = listOf(
                            CosmicColors.IvoryGold.copy(alpha = compFade),
                            CosmicColors.GoldBright.copy(alpha = 0.85f * compFade),
                            CosmicColors.Copper.copy(alpha = 0.35f * compFade),
                            Color.Transparent
                        ),
                        center = Offset(cx, cy),
                        radius = coreR * 6f
                    ),
                    radius = coreR * 6f,
                    center = Offset(cx, cy)
                )
                for ((ang, distFrac, warm) in inwardStreaks) {
                    val pull = (1f - act1P * 0.92f).coerceAtLeast(0.04f)
                    val outerD = distFrac * minDim * 0.75f * pull
                    val innerD = (outerD - 36.dp.toPx() * pull).coerceAtLeast(2f)
                    drawLine(
                        color = (if (warm) CosmicColors.GoldBright else CosmicColors.CosmicBlue).copy(alpha = 0.65f * compFade),
                        start = Offset(cx + cos(ang) * outerD, cy + sin(ang) * outerD),
                        end = Offset(cx + cos(ang) * innerD, cy + sin(ang) * innerD),
                        strokeWidth = 1.4.dp.toPx(),
                        cap = StrokeCap.Round
                    )
                }
            }

            // ACT 2 (1.0s - 2.5s+): Big Bang Blast, Expanding Shockwave, Lens Flare & 160 3D Warp Stars
            if (elapsedSec >= 1.0f) {
                val bt = elapsedSec - 1.0f

                // Explosive plasma flash
                val flashAlpha = (1f - bt * 1.15f).coerceIn(0f, 1f)
                if (flashAlpha > 0f) {
                    drawCircle(
                        brush = Brush.radialGradient(
                            colors = listOf(
                                CosmicColors.IvoryGold.copy(alpha = flashAlpha),
                                CosmicColors.GoldBright.copy(alpha = flashAlpha * 0.72f),
                                CosmicColors.Copper.copy(alpha = flashAlpha * 0.28f),
                                Color.Transparent
                            ),
                            center = Offset(cx, cy),
                            radius = maxDim * 0.68f
                        ),
                        radius = maxDim * 0.68f,
                        center = Offset(cx, cy)
                    )
                }

                // Horizontal anamorphic lens flare
                val flareAlpha = (0.92f - bt * 0.65f).coerceIn(0f, 1f)
                if (flareAlpha > 0f) {
                    drawRect(
                        brush = Brush.horizontalGradient(
                            colors = listOf(
                                Color.Transparent,
                                CosmicColors.GoldBright.copy(alpha = flareAlpha * 0.38f),
                                CosmicColors.IvoryGold.copy(alpha = flareAlpha),
                                CosmicColors.CosmicBlue.copy(alpha = flareAlpha * 0.35f),
                                Color.Transparent
                            )
                        ),
                        topLeft = Offset(0f, cy - 2.dp.toPx()),
                        size = Size(w, 4.dp.toPx())
                    )
                }

                // Expanding shockwave ring (purely blast wave, disappears before logo settles)
                val waveAge = (bt / 1.55f).coerceIn(0f, 1f)
                val waveAlpha = (1f - waveAge).pow(1.4f) * 0.75f
                if (waveAlpha > 0.01f) {
                    drawCircle(
                        color = CosmicColors.GoldBright.copy(alpha = waveAlpha),
                        radius = waveAge * maxDim * 0.68f,
                        center = Offset(cx, cy),
                        style = Stroke(width = (3.4f * (1f - waveAge * 0.65f)).dp.toPx())
                    )
                }

                // 160 3D Warp-speed star trails decelerating cleanly into deep starry cosmos
                val warpDecel = 1f - (1f - (bt / 2.2f).coerceIn(0f, 1f)).pow(2.2f)
                val trailFade = (1f - (bt - 1.1f).coerceAtLeast(0f) * 0.85f).coerceIn(0f, 1f)
                for ((ang, spd, col) in warpStars) {
                    val dist = (0.04f + warpDecel * 0.96f) * spd * maxDim * 0.65f
                    val px = cx + cos(ang) * dist
                    val py = cy + sin(ang) * dist
                    if (trailFade > 0.05f) {
                        val tail = (dist - (18f + spd * 44f) * trailFade * density * 0.5f).coerceAtLeast(0f)
                        drawLine(
                            color = col.copy(alpha = 0.78f * trailFade),
                            start = Offset(cx + cos(ang) * tail, cy + sin(ang) * tail),
                            end = Offset(px, py),
                            strokeWidth = (1.0f + spd * 0.8f).dp.toPx(),
                            cap = StrokeCap.Round
                        )
                    } else {
                        val twinkle = 0.5f + 0.5f * abs(sin(elapsedSec * 1.6f + ang))
                        drawCircle(
                            color = col.copy(alpha = twinkle * 0.82f),
                            radius = (1.1f + spd * 0.9f) * density * 0.55f,
                            center = Offset(px, py)
                        )
                    }
                }
            }

            // ACT 3 (2.5s+): Soft radial golden bloom behind centered Logo + Rising golden embers
            if (logoAlpha > 0f) {
                drawCircle(
                    brush = Brush.radialGradient(
                        colors = listOf(
                            CosmicColors.GoldBright.copy(alpha = 0.24f * logoAlpha),
                            CosmicColors.Copper.copy(alpha = 0.09f * logoAlpha),
                            Color.Transparent
                        ),
                        center = Offset(cx, cy),
                        radius = 128.dp.toPx()
                    ),
                    radius = 128.dp.toPx(),
                    center = Offset(cx, cy)
                )

                for ((xSpread, spd, delayFrac) in embers) {
                    val localT = ((elapsedSec - 2.5f - delayFrac) / 2.6f).coerceIn(0f, 1f)
                    if (localT > 0f && localT < 1f) {
                        val ex = cx + xSpread * 96.dp.toPx()
                        val ey = cy + 36.dp.toPx() - localT * 130.dp.toPx() * spd
                        drawCircle(
                            color = CosmicColors.IvoryGold.copy(alpha = (1f - localT) * 0.72f),
                            radius = (1.1f + spd * 0.8f) * density * 0.55f,
                            center = Offset(ex, ey)
                        )
                    }
                }
            }
        }

        // Centered Logo + Aligned Responsive Typography (ZERO colliding extra rings, ZERO wrapping/clipping)
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding()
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
                AftabArchiveLogo(
                    size = 124.dp,
                    animatePulse = false,
                    sheenProgress = sheenProgress
                )
            }

            Spacer(modifier = Modifier.height(26.dp))

            val titleFade = ((elapsedSec - 2.75f) / 0.85f).coerceIn(0f, 1f)
            val dividerExpand = ((elapsedSec - 2.85f) / 0.85f).coerceIn(0f, 1f)

            Column(
                modifier = Modifier.alpha(titleFade),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "FROM SINGULARITY TO CONSCIOUSNESS",
                    style = MaterialTheme.typography.labelSmall,
                    fontSize = 10.5.sp,
                    color = Color(0xFFD8A86C),
                    letterSpacing = 2.2.sp,
                    maxLines = 1,
                    softWrap = false,
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(12.dp))

                // Centered thin animated gold divider line (140.dp expanding outward from glowing ✦ star)
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center,
                    modifier = Modifier.width((140f * dividerExpand + 18f).dp)
                ) {
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .height(1.dp)
                            .background(
                                Brush.horizontalGradient(
                                    colors = listOf(Color.Transparent, CosmicColors.GoldBright)
                                )
                            )
                    )
                    Text(
                        text = " ✦ ",
                        color = CosmicColors.IvoryGold,
                        fontSize = 11.sp
                    )
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .height(1.dp)
                            .background(
                                Brush.horizontalGradient(
                                    colors = listOf(CosmicColors.GoldBright, Color.Transparent)
                                )
                            )
                    )
                }

                Spacer(modifier = Modifier.height(14.dp))

                // Responsive single-line title guaranteed to never wrap or clip
                BoxWithConstraints(
                    modifier = Modifier.fillMaxWidth(),
                    contentAlignment = Alignment.Center
                ) {
                    val titleSp = minOf(27f, maxWidth.value / 13.5f).sp
                    Text(
                        text = "THE AFTAB ARCHIVE",
                        maxLines = 1,
                        softWrap = false,
                        textAlign = TextAlign.Center,
                        style = TextStyle(
                            fontFamily = FontFamily.Serif,
                            fontWeight = FontWeight.Bold,
                            fontSize = titleSp,
                            letterSpacing = 2.2.sp,
                            brush = Brush.linearGradient(
                                colors = listOf(
                                    CosmicColors.IvoryGold,
                                    CosmicColors.GoldBright,
                                    CosmicColors.Gold
                                )
                            )
                        )
                    )
                }

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = "BY AFTAB KHAN · A MIND · A UNIVERSE",
                    fontSize = 12.sp,
                    letterSpacing = 1.2.sp,
                    color = Color(0xFFEAE0D0),
                    maxLines = 1,
                    softWrap = false,
                    textAlign = TextAlign.Center
                )
            }
        }

        // Frosted Obsidian-Gold Skip Button pinned cleanly at BottomEnd
        Surface(
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .navigationBarsPadding()
                .padding(20.dp)
                .clickable { onFinished() },
            shape = RoundedCornerShape(50),
            color = CosmicColors.Surface,
            border = BorderStroke(1.dp, CosmicColors.BorderSubtle)
        ) {
            Text(
                text = "Enter Archive ↗",
                style = MaterialTheme.typography.labelMedium,
                color = CosmicColors.GoldBright,
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 9.dp)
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

        // Rich star dust backdrop for every cosmic artwork
        for (i in 0 until 48) {
            val sx = rng.nextFloat() * w
            val sy = rng.nextFloat() * h
            val sr = (0.7f + rng.nextFloat() * 1.5f) * density * 0.6f
            val alpha = 0.25f + rng.nextFloat() * 0.65f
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
                            CosmicColors.GoldBright.copy(alpha = 0.6f),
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
                    color = CosmicColors.Gold.copy(alpha = 0.78f),
                    topLeft = Offset(cx - r * 1.25f, cy - r * 0.32f),
                    size = Size(r * 2.5f, r * 0.64f),
                    style = Stroke(width = 3.dp.toPx())
                )
                drawCircle(color = Color(0xFF030202), radius = r * 0.52f, center = Offset(cx, cy))
                drawCircle(
                    color = CosmicColors.GoldBright.copy(alpha = 0.85f),
                    radius = r * 0.52f,
                    center = Offset(cx, cy),
                    style = Stroke(width = 1.6.dp.toPx())
                )
            }

            "earth" -> {
                drawCircle(
                    brush = Brush.radialGradient(
                        colors = listOf(CosmicColors.CosmicBlue.copy(alpha = 0.48f), Color.Transparent),
                        center = Offset(cx, cy),
                        radius = r * 1.25f
                    ),
                    radius = r * 1.25f,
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
                    color = CosmicColors.GoldBright.copy(alpha = 0.28f),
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
                            colors = listOf(col.copy(alpha = 0.42f), Color.Transparent),
                            center = Offset(ox, oy),
                            radius = rad
                        ),
                        radius = rad,
                        center = Offset(ox, oy)
                    )
                }
            }

            "dna", "evolution" -> {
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
                            color = CosmicColors.Gold.copy(alpha = 0.48f),
                            start = Offset(x1, y),
                            end = Offset(x2, y),
                            strokeWidth = 1.2.dp.toPx()
                        )
                    }
                }
                drawPath(strandA, color = CosmicColors.GoldBright, style = Stroke(width = 2.dp.toPx(), cap = StrokeCap.Round))
                drawPath(strandB, color = CosmicColors.CosmicBlue, style = Stroke(width = 2.dp.toPx(), cap = StrokeCap.Round))
            }

            "clock", "time", "entropy" -> {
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
                drawPath(coneTop, color = CosmicColors.Gold.copy(alpha = 0.22f))
                drawPath(coneBot, color = CosmicColors.CosmicBlue.copy(alpha = 0.16f))
                drawPath(coneTop, color = CosmicColors.GoldBright.copy(alpha = 0.78f), style = Stroke(width = 1.5.dp.toPx()))
                drawPath(coneBot, color = CosmicColors.CosmicBlue.copy(alpha = 0.68f), style = Stroke(width = 1.5.dp.toPx()))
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
                        color = (if (ring == 2) CosmicColors.CosmicBlue else CosmicColors.Gold).copy(alpha = 0.60f),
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
                                color = CosmicColors.Gold.copy(alpha = 0.32f),
                                start = pts[i],
                                end = pts[j],
                                strokeWidth = 1.dp.toPx()
                            )
                        }
                    }
                    drawCircle(color = CosmicColors.GoldBright.copy(alpha = 0.88f), radius = 3.dp.toPx(), center = pts[i])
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
                        color = (if (row % 2 == 0) CosmicColors.Gold else CosmicColors.CosmicBlue).copy(alpha = 0.52f),
                        style = Stroke(width = 1.4.dp.toPx(), cap = StrokeCap.Round)
                    )
                }
            }

            "eclipse", "cave", "abyss" -> {
                drawCircle(
                    brush = Brush.radialGradient(
                        colors = listOf(CosmicColors.GoldBright.copy(alpha = 0.70f), Color.Transparent),
                        center = Offset(cx, cy),
                        radius = r * 1.05f
                    ),
                    radius = r * 1.05f,
                    center = Offset(cx, cy)
                )
                drawCircle(color = Color(0xFF070504), radius = r * 0.56f, center = Offset(cx, cy))
                drawCircle(
                    color = CosmicColors.GoldBright.copy(alpha = 0.88f),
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
                drawPath(tri, color = CosmicColors.Gold.copy(alpha = 0.16f))
                drawPath(tri, color = CosmicColors.GoldBright.copy(alpha = 0.82f), style = Stroke(width = 1.8.dp.toPx()))
                drawLine(CosmicColors.Ink.copy(alpha = 0.7f), Offset(0f, cy), Offset(cx - r * 0.25f, cy), strokeWidth = 2.dp.toPx())
                drawLine(CosmicColors.GoldBright.copy(alpha = 0.78f), Offset(cx + r * 0.25f, cy), Offset(w, cy - r * 0.25f), strokeWidth = 1.8.dp.toPx())
                drawLine(CosmicColors.CosmicBlue.copy(alpha = 0.78f), Offset(cx + r * 0.25f, cy), Offset(w, cy + r * 0.28f), strokeWidth = 1.8.dp.toPx())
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
            colors = listOf(CosmicColors.Gold.copy(alpha = 0.32f), CosmicColors.Copper.copy(alpha = 0.14f), Color.Transparent),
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
                    (if (i % 2 == 0) CosmicColors.GoldBright else CosmicColors.CosmicBlue).copy(alpha = 0.58f),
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
