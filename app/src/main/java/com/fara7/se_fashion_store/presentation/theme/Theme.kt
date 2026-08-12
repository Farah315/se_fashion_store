package com.fara7.se_fashion_store.presentation.theme

import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

// ─── Brand Colors ──────────────────────────────────────────────
val Primary        = Color(0xFF4DD9AC)
val PrimaryDark    = Color(0xFF38C49A)
val Secondary      = Color(0xFF2C3E50)
val Background     = Color(0xFFFFFFFF)
val SurfaceColor   = Color(0xFFF0FAFA)
val TextPrimary    = Color(0xFF1A1A2E)
val TextSecondary  = Color(0xFF8A8A8A)
val ErrorColor     = Color(0xFFE53935)
val DiscountColor  = Color(0xFFE53935)
val HeartRed       = Color(0xFFE53935)
val StarYellow     = Color(0xFFFFC107)
val DividerColor   = Color(0xFFEEEEEE)

private val LightColorScheme = lightColorScheme(
    primary          = Primary,
    onPrimary        = Color.White,
    primaryContainer = SurfaceColor,
    secondary        = Secondary,
    background       = Background,
    surface          = SurfaceColor,
    onBackground     = TextPrimary,
    onSurface        = TextPrimary,
    error            = ErrorColor
)

val AppTypography = Typography(
    headlineLarge  = TextStyle(fontWeight = FontWeight.Bold,     fontSize = 24.sp, color = TextPrimary),
    headlineMedium = TextStyle(fontWeight = FontWeight.Bold,     fontSize = 20.sp, color = TextPrimary),
    headlineSmall  = TextStyle(fontWeight = FontWeight.SemiBold, fontSize = 18.sp, color = TextPrimary),
    titleLarge     = TextStyle(fontWeight = FontWeight.SemiBold, fontSize = 16.sp, color = TextPrimary),
    titleMedium    = TextStyle(fontWeight = FontWeight.Medium,   fontSize = 14.sp, color = TextPrimary),
    bodyLarge      = TextStyle(fontSize = 14.sp, color = TextPrimary),
    bodyMedium     = TextStyle(fontSize = 13.sp, color = TextSecondary),
    bodySmall      = TextStyle(fontSize = 12.sp, color = TextSecondary),
    labelLarge     = TextStyle(fontWeight = FontWeight.SemiBold, fontSize = 14.sp, color = Primary)
)

@Composable
fun FashionStoreTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = LightColorScheme,
        typography  = AppTypography,
        content     = content
    )
}
