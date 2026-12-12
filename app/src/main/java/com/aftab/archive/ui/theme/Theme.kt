package com.aftab.archive.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

object CosmicColors {
    val DeepObsidian = Color(0xFF070504)
    val Background = Color(0xFF0B0806)
    val Surface = Color(0xC8140E0A) // Translucent glass obsidian so live cosmos breathes behind cards
    val SurfaceSolid = Color(0xFF16100C)
    val SurfaceElevated = Color(0xD61F150E)
    val Ink = Color(0xFFF1E9DC)
    val Muted = Color(0xFFA89F90)
    val Gold = Color(0xFFE3AC72)
    val GoldBright = Color(0xFFF3C78E)
    val IvoryGold = Color(0xFFFFF6DF)
    val AntiqueBronze = Color(0xFFB8692E)
    val Copper = Color(0xFFC8743A)
    val DeepCopper = Color(0xFF4A2410)
    val BorderSubtle = Color(0x3BF3C78E)
    val BorderMuted = Color(0x28A89F90)
    val ParchmentBg = Color(0xFFF3E7CE)
    val ParchmentInk = Color(0xFF281B10)
    val ParchmentMuted = Color(0xFF6B5540)
    val DarkInkBg = Color(0xFF120D09)
    val DarkInkText = Color(0xFFEFE4D2)
    val CosmicBlue = Color(0xFF9EC5FF)
    val ErrorRed = Color(0xFFE57373)
    val SuccessGreen = Color(0xFF81C784)
}

private val DarkCosmicColorScheme = darkColorScheme(
    primary = CosmicColors.Gold,
    onPrimary = CosmicColors.Background,
    primaryContainer = CosmicColors.DeepCopper,
    onPrimaryContainer = CosmicColors.GoldBright,
    secondary = CosmicColors.Copper,
    onSecondary = CosmicColors.Ink,
    secondaryContainer = CosmicColors.SurfaceElevated,
    onSecondaryContainer = CosmicColors.Ink,
    tertiary = CosmicColors.CosmicBlue,
    background = CosmicColors.Background,
    onBackground = CosmicColors.Ink,
    surface = CosmicColors.Surface,
    onSurface = CosmicColors.Ink,
    surfaceVariant = CosmicColors.SurfaceElevated,
    onSurfaceVariant = CosmicColors.Muted,
    outline = CosmicColors.BorderSubtle,
    error = CosmicColors.ErrorRed
)

val ArchiveTypography = Typography(
    displaySmall = TextStyle(
        fontFamily = FontFamily.Serif,
        fontWeight = FontWeight.Bold,
        fontSize = 28.sp,
        lineHeight = 36.sp,
        letterSpacing = (-0.3).sp
    ),
    headlineMedium = TextStyle(
        fontFamily = FontFamily.Serif,
        fontWeight = FontWeight.SemiBold,
        fontSize = 22.sp,
        lineHeight = 28.sp
    ),
    titleLarge = TextStyle(
        fontFamily = FontFamily.Serif,
        fontWeight = FontWeight.SemiBold,
        fontSize = 18.sp,
        lineHeight = 24.sp
    ),
    titleMedium = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.SemiBold,
        fontSize = 15.sp,
        lineHeight = 20.sp
    ),
    bodyLarge = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.Normal,
        fontSize = 15.sp,
        lineHeight = 22.sp
    ),
    bodyMedium = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.Normal,
        fontSize = 13.5.sp,
        lineHeight = 20.sp
    ),
    labelMedium = TextStyle(
        fontFamily = FontFamily.Monospace,
        fontWeight = FontWeight.Medium,
        fontSize = 11.sp,
        letterSpacing = 0.8.sp
    ),
    labelSmall = TextStyle(
        fontFamily = FontFamily.Monospace,
        fontWeight = FontWeight.Normal,
        fontSize = 10.sp,
        letterSpacing = 0.6.sp
    )
)

@Composable
fun AftabArchiveTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = DarkCosmicColorScheme,
        typography = ArchiveTypography,
        content = content
    )
}
