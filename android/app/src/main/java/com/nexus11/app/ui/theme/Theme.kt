package com.nexus11.app.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

val Purple = Color(0xFFA855F7)
val Blue = Color(0xFF3B82F6)
val NexusBackground = Color(0xFF06091A)
val NexusSurface = Color(0xFF0F1636)
val PrimaryText = Color(0xFFF1F5F9)
val SecondaryText = Color(0xFF94A3B8)

private val DarkColors = darkColorScheme(
    primary = Purple,
    secondary = Blue,
    background = NexusBackground,
    surface = NexusSurface,
    onPrimary = Color.White,
    onBackground = PrimaryText,
    onSurface = PrimaryText,
)

private val LightColors = lightColorScheme(
    primary = Purple,
    secondary = Blue,
    background = Color(0xFFF7F8FC),
    surface = Color.White,
    onPrimary = Color.White,
    onBackground = Color(0xFF111827),
    onSurface = Color(0xFF111827),
)

@Composable
fun NexusTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit,
) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColors else LightColors,
        content = content,
    )
}
