package com.aftab.archive.ui.components

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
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
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.aftab.archive.ui.theme.CosmicColors
import kotlinx.coroutines.delay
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

@Composable
fun AkBookEmblem(
    size: Dp = 42.dp,
    showDashedRing: Boolean = true
) {
    Canvas(modifier = Modifier.size(size)) {
        val w = this.size.width
        val h = this.size.height
        val cx = w / 2f
        val cy = h / 2f
        val r = minOf(w, h) * 0.46f

        // Radial Copper-Obsidian orb
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(
                    Color(0xFF3A2012),
                    Color(0xFF1A100A),
                    CosmicColors.Background
                ),
                center = Offset(cx, cy * 0.9f),
                radius = r * 1.15f
            ),
            radius = r,
            center = Offset(cx, cy)
        )

        if (showDashedRing) {
            drawCircle(
                color = CosmicColors.Gold.copy(alpha = 0.55f),
                radius = r,
                center = Offset(cx, cy),
                style = Stroke(width = w * 0.025f)
            )
        }

        // Tiny cosmic star at top
        val starY = cy - r * 0.58f
        drawCircle(
            color = CosmicColors.GoldBright,
            radius = w * 0.026f,
            center = Offset(cx, starY)
        )

        val scale = w / 108f

        // Golden Serif "A"
        val pathA = Path().apply {
            moveTo(39.6f * scale, 31.5f * scale)
            lineTo(42.8f * scale, 31.5f * scale)
            lineTo(50.6f * scale, 54.5f * scale)
            lineTo(47.2f * scale, 54.5f * scale)
            lineTo(44.9f * scale, 47.8f * scale)
            lineTo(35.2f * scale, 47.8f * scale)
            lineTo(33.1f * scale, 54.5f * scale)
            lineTo(30.8f * scale, 54.5f * scale)
            close()
        }
        drawPath(
            path = pathA,
            brush = Brush.linearGradient(
                colors = listOf(CosmicColors.GoldBright, CosmicColors.Gold, CosmicColors.Copper)
            )
        )
        // Cutout triangle inside A
        val cutA = Path().apply {
            moveTo(40.9f * scale, 36.2f * scale)
            lineTo(36.3f * scale, 45.6f * scale)
            lineTo(44.0f * scale, 45.6f * scale)
            close()
        }
        drawPath(cutA, color = Color(0xFF20130B))

        // Golden Serif "K"
        val pathK = Path().apply {
            moveTo(57.2f * scale, 31.5f * scale)
            lineTo(60.6f * scale, 31.5f * scale)
            lineTo(60.6f * scale, 42.3f * scale)
            lineTo(72.4f * scale, 31.5f * scale)
            lineTo(75.6f * scale, 31.5f * scale)
            lineTo(64.5f * scale, 41.6f * scale)
            lineTo(76.8f * scale, 54.5f * scale)
            lineTo(73.1f * scale, 54.5f * scale)
            lineTo(62.3f * scale, 43.5f * scale)
            lineTo(60.6f * scale, 45.1f * scale)
            lineTo(60.6f * scale, 54.5f * scale)
            lineTo(57.2f * scale, 54.5f * scale)
            close()
        }
        drawPath(
            path = pathK,
            brush = Brush.linearGradient(
                colors = listOf(CosmicColors.GoldBright, CosmicColors.Gold, CosmicColors.Copper)
            )
        )

        // Open Book Base underneath AK
        val bookBase = Path().apply {
            moveTo(26.5f * scale, 64.2f * scale)
            lineTo(29.0f * scale, 63.5f * scale)
            lineTo(29.0f * scale, 75.4f * scale)
            cubicTo(36.5f * scale, 73.0f * scale, 46.5f * scale, 74.2f * scale, 54.0f * scale, 78.4f * scale)
            cubicTo(61.5f * scale, 74.2f * scale, 71.5f * scale, 73.0f * scale, 79.0f * scale, 75.4f * scale)
            lineTo(79.0f * scale, 63.5f * scale)
            lineTo(81.5f * scale, 64.2f * scale)
            lineTo(81.5f * scale, 77.6f * scale)
            cubicTo(72.5f * scale, 74.6f * scale, 62.0f * scale, 75.8f * scale, 54.0f * scale, 80.4f * scale)
            cubicTo(46.0f * scale, 75.8f * scale, 35.5f * scale, 74.6f * scale, 26.5f * scale, 77.6f * scale)
            close()
        }
        drawPath(bookBase, color = CosmicColors.Copper)

        val leftPage = Path().apply {
            moveTo(29.2f * scale, 62.2f * scale)
            cubicTo(36.2f * scale, 59.4f * scale, 46.2f * scale, 60.4f * scale, 53.3f * scale, 64.8f * scale)
            lineTo(53.3f * scale, 76.8f * scale)
            cubicTo(46.2f * scale, 72.9f * scale, 36.2f * scale, 71.9f * scale, 29.2f * scale, 74.5f * scale)
            close()
        }
        drawPath(leftPage, color = CosmicColors.GoldBright)

        val rightPage = Path().apply {
            moveTo(78.8f * scale, 62.2f * scale)
            cubicTo(71.8f * scale, 59.4f * scale, 61.8f * scale, 60.4f * scale, 54.7f * scale, 64.8f * scale)
            lineTo(54.7f * scale, 76.8f * scale)
            cubicTo(61.8f * scale, 72.9f * scale, 71.8f * scale, 71.9f * scale, 78.8f * scale, 74.5f * scale)
            close()
        }
        drawPath(rightPage, color = CosmicColors.Gold)
    }
}

@Composable
fun CosmicSplashScreen(onFinished: () -> Unit) {
    val infiniteTransition = rememberInfiniteTransition(label = "splashPulse")
    val pulseScale by infiniteTransition.animateFloat(
        initialValue = 0.94f,
        targetValue = 1.07f,
        animationSpec = infiniteRepeatable(
            animation = tween(1100, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "pulseScale"
    )
    val ringAlpha by infiniteTransition.animateFloat(
        initialValue = 0.25f,
        targetValue = 0.85f,
        animationSpec = infiniteRepeatable(
            animation = tween(1200, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "ringAlpha"
    )

    var progress by remember { mutableFloatStateOf(0f) }

    LaunchedEffect(Unit) {
        val durationMs = 2600L
        val start = System.currentTimeMillis()
        while (true) {
            val elapsed = System.currentTimeMillis() - start
            progress = (elapsed.toFloat() / durationMs).coerceIn(0f, 1f)
            if (elapsed >= durationMs) break
            delay(16L)
        }
        onFinished()
    }

    val splashParticles = remember {
        val rng = Random(4207)
        List(140) {
            Triple(
                rng.nextFloat() * 2f * PI.toFloat(),
                0.2f + rng.nextFloat().pow(1.4f) * 1.1f,
                if (rng.nextFloat() > 0.6f) CosmicColors.GoldBright else CosmicColors.CosmicBlue
            )
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(CosmicColors.Background)
    ) {
        // Expanding starfield + singularity shockwave Canvas
        Canvas(modifier = Modifier.fillMaxSize()) {
            val cx = size.width / 2f
            val cy = size.height / 2f
            val maxR = minOf(size.width, size.height) * 0.72f

            // Ambient radial core glow
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(
                        CosmicColors.Gold.copy(alpha = 0.24f * ringAlpha),
                        CosmicColors.Copper.copy(alpha = 0.08f),
                        Color.Transparent
                    ),
                    center = Offset(cx, cy * 0.88f),
                    radius = maxR
                ),
                radius = maxR,
                center = Offset(cx, cy * 0.88f)
            )

            // Expanding singularity ripple
            val rippleR = progress * maxR * 1.1f
            if (rippleR > 4f) {
                drawCircle(
                    color = CosmicColors.Gold.copy(alpha = (1f - progress) * 0.55f),
                    radius = rippleR,
                    center = Offset(cx, cy * 0.88f),
                    style = Stroke(width = 2.dp.toPx())
                )
            }

            // Radiating starfield
            for ((angle, speed, color) in splashParticles) {
                val dist = (0.12f + progress * 0.95f) * speed * maxR
                val px = cx + cos(angle) * dist
                val py = cy * 0.88f + sin(angle) * dist
                drawCircle(
                    color = color.copy(alpha = (0.35f + 0.5f * (1f - progress * 0.4f))),
                    radius = (1.1f + speed) * density * 0.7f,
                    center = Offset(px, py)
                )
            }
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 28.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier.scale(pulseScale),
                contentAlignment = Alignment.Center
            ) {
                AkBookEmblem(size = 132.dp, showDashedRing = true)
            }

            Spacer(modifier = Modifier.height(28.dp))

            Text(
                text = "FROM SINGULARITY TO CONSCIOUSNESS",
                style = MaterialTheme.typography.labelMedium,
                color = CosmicColors.Gold.copy(alpha = 0.85f),
                letterSpacing = 2.sp,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "THE AFTAB ARCHIVE",
                fontFamily = FontFamily.Serif,
                fontWeight = FontWeight.Bold,
                fontSize = 26.sp,
                letterSpacing = 2.4.sp,
                color = CosmicColors.Ink,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "A Mind · A Universe · An Everlasting Archive",
                style = MaterialTheme.typography.bodyMedium,
                color = CosmicColors.Muted,
                textAlign = TextAlign.Center
            )
        }

        Surface(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 44.dp)
                .alpha(0.85f)
                .clickable { onFinished() },
            shape = RoundedCornerShape(50),
            color = CosmicColors.Surface,
            border = androidx.compose.foundation.BorderStroke(1.dp, CosmicColors.BorderSubtle)
        ) {
            Text(
                text = "Enter Archive ↗",
                style = MaterialTheme.typography.labelMedium,
                color = CosmicColors.Gold,
                modifier = Modifier.padding(horizontal = 18.dp, vertical = 9.dp)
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
                // Accretion disk glow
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
                // Event horizon black sphere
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
                        colors = listOf(
                            CosmicColors.CosmicBlue.copy(alpha = 0.45f),
                            Color.Transparent
                        ),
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
                // Subtle golden sunbeam streak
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
