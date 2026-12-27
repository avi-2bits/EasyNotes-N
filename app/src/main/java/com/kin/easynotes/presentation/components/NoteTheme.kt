package com.kin.easynotes.presentation.components

import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.luminance

val noteColors = listOf(0L,
    0xFF3A3A3A, 0xFF5C5C5C, 0xFF808080, 0xFFA6A6A6, 0xFFC9C9C9, 0xFFE8E8E8,
    0xFFBC474E, 0xFFC6646A, 0xFFD18085, 0xFFDB9DA1, 0xFFE6BABD, 0xFFF0D7D8,
    0xFFB5527A, 0xFFC76D93, 0xFFD98BAC, 0xFFE8AAC4, 0xFFF2C6D9, 0xFFF9E1EC,
    0xFF3F5F8A, 0xFF5A7BA8, 0xFF7A9AC4, 0xFF9DB8DA, 0xFFC0D4EC, 0xFFE0EBF8,
    0xFF4F5F3D, 0xFF6A7C54, 0xFF98A973, 0xFFBEC69D, 0xFFD7E3C3, 0xFFECF2E0,
    0xFF5A757A, 0xFF78959C, 0xFF96B2B9, 0xFFB7CBD1, 0xFFD8E3E6, 0xFFF3F6F7).map { it.toInt() }

@Composable
fun NoteTheme(color: Int, content: @Composable () -> Unit) {
    val base = MaterialTheme.colorScheme
    val ink = if (color != 0 && Color(color).luminance() < 0.24f) Color(0xFFF5F0E1) else Color(0xFF1F1F1F)
    val scheme = if (color == 0) base else Color(color).let {
        base.copy(background = it, surface = it, surfaceContainer = it, onBackground = ink,
            onSurface = ink, onSurfaceVariant = ink, primary = ink, onPrimary = it,
            inverseSurface = ink, inverseOnSurface = it, secondaryContainer = it, onSecondaryContainer = ink,
            surfaceVariant = it, surfaceContainerLow = it, surfaceContainerHigh = it, surfaceContainerHighest = it, outline = ink)
    }
    val contentColor = if (color == 0) LocalContentColor.current else ink
    MaterialTheme(colorScheme = scheme, typography = MaterialTheme.typography) {
        CompositionLocalProvider(LocalContentColor provides contentColor, content = content)
    }
}
