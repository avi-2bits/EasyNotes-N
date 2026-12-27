package com.kin.easynotes.presentation.components

import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.graphics.Color

val noteColors = listOf(0L, 0xFFFAAFA8, 0xFFF39F76, 0xFFFFF8B8, 0xFFE2F6D3, 0xFFB4DDD3, 0xFFAECCDC, 0xFFD3BFDB, 0xFFF6E2DD).map { it.toInt() }

@Composable
fun NoteTheme(color: Int, content: @Composable () -> Unit) {
    val base = MaterialTheme.colorScheme
    val ink = Color(0xFF1F1F1F)
    val scheme = if (color == 0) base else Color(color).let {
        base.copy(background = it, surface = it, surfaceContainer = it, onBackground = ink,
            onSurface = ink, onSurfaceVariant = ink, primary = ink, onPrimary = it)
    }
    val contentColor = if (color == 0) LocalContentColor.current else ink
    MaterialTheme(colorScheme = scheme, typography = MaterialTheme.typography) {
        CompositionLocalProvider(LocalContentColor provides contentColor, content = content)
    }
}
