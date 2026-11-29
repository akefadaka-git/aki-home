package com.aki.home.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val AkiHomeColorScheme = darkColorScheme(
    primary = Color(0xFF5B8CFF),
    secondary = Color(0xFF9B7CFF),
    tertiary = Color(0xFF39DCC8),
    background = Color(0xFF090B12),
    surface = Color(0xFF111522),
    onPrimary = Color(0xFF071126),
    onBackground = Color(0xFFE8ECF7),
    onSurface = Color(0xFFE8ECF7),
    onSurfaceVariant = Color(0xFFADB7CC)
)

@Composable
fun AkiHomeTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = AkiHomeColorScheme,
        content = content
    )
}
