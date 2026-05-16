package com.grama.sanjeevini

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

val Emerald500 = Color(0xFF10B981)
val Emerald600 = Color(0xFF059669)
val Emerald700 = Color(0xFF047857)

val Slate50 = Color(0xFFF8FAFC)
val Slate100 = Color(0xFFF1F5F9)
val Slate600 = Color(0xFF475569)
val Slate800 = Color(0xFF1E293B)
val Slate900 = Color(0xFF0F172A)

val Red500 = Color(0xFFEF4444)
val Red600 = Color(0xFFDC2626)
val Amber500 = Color(0xFFF59E0B)

private val LightColorScheme = lightColorScheme(
    primary = Emerald600,
    secondary = Emerald500,
    tertiary = Slate600,
    background = Slate50,
    surface = Color.White,
    onPrimary = Color.White,
    onSecondary = Color.White,
    onTertiary = Color.White,
    onBackground = Slate900,
    onSurface = Slate800,
)

@Composable
fun GramaSanjeeviniTheme(
    darkTheme: Boolean = isSystemInDarkTheme(), // Forcing light theme for this demo per design request
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = LightColorScheme,
        content = content
    )
}
