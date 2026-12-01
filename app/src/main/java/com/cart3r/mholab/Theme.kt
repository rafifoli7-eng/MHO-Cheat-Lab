package com.cart3r.mholab

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val Crimson = Color(0xFFE53945)
private val Background = Color(0xFF101014)
private val SurfaceDark = Color(0xFF1B1B22)
private val TextPrimary = Color(0xFFF5F5F7)
private val TextSecondary = Color(0xFFAAAAB5)

private val AppColorScheme = darkColorScheme(
    primary = Crimson,
    onPrimary = Color.White,
    background = Background,
    onBackground = TextPrimary,
    surface = SurfaceDark,
    onSurface = TextPrimary,
    secondary = TextSecondary
)

@Composable
fun MhoLabTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = AppColorScheme,
        content = content
    )
}
