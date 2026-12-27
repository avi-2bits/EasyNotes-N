package com.kin.easynotes.presentation.screens.home.widgets

import android.text.format.DateUtils
import androidx.compose.material3.Text
import androidx.compose.ui.unit.sp
import com.kin.easynotes.presentation.components.NoteTheme
import androidx.compose.foundation.layout.aspectRatio
import coil.compose.AsyncImage
import androidx.compose.ui.layout.ContentScale
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.kin.easynotes.R
import com.kin.easynotes.domain.model.Note
import com.kin.easynotes.presentation.components.markdown.MarkdownText
import com.kin.easynotes.presentation.screens.settings.model.SettingsViewModel
import com.kin.easynotes.presentation.theme.FontUtils

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun NoteCard(
    settingsViewModel: SettingsViewModel,
    containerColor: Color,
    note: Note,
    isBorderEnabled: Boolean,
    shape: RoundedCornerShape,
    onShortClick: () -> Unit,
    onLongClick: () -> Unit,
    onNoteUpdate: (Note) -> Unit
) {
    val borderModifier = if (isBorderEnabled) {
        Modifier.border(
            width = 1.5.dp,
            color = MaterialTheme.colorScheme.primary,
            shape = shape
        )
    } else {
        if (containerColor != Color.Black) Modifier else
            Modifier.border(
                width = 1.5.dp,
                color = MaterialTheme.colorScheme.surfaceContainerHighest,
                shape = shape
            )
    }

    NoteTheme(note.color) {
    Box(
        modifier = Modifier
            .padding(bottom = 8.dp)
            .clip(shape)
            .background(if (note.color == 0) containerColor else Color(note.color))
            .combinedClickable(
                onClick = { onShortClick() },
                onLongClick = { onLongClick() }
            )
            .then(borderModifier)
    ) {
        Column {
          if (note.cover.isNotBlank()) {
              AsyncImage(note.cover, null, Modifier.fillMaxWidth().aspectRatio(1.4f), contentScale = ContentScale.Crop)
          }
          Column(
            modifier = Modifier.padding(16.dp, 12.dp, 16.dp, 12.dp)
          ) {
            if (note.name.isNotBlank()) {
                MarkdownText(
                    isPreview = true,
                    isEnabled = settingsViewModel.settings.value.isMarkdownEnabled,
                    markdown = note.name.replaceFirstChar { it.uppercase() },
                    modifier = Modifier
                        .heightIn(max = dimensionResource(R.dimen.max_name_height))
                        .then(
                            if (note.description.isNotBlank() && !settingsViewModel.settings.value.showOnlyTitle) {
                                Modifier.padding(bottom = 9.dp)
                            } else {
                                Modifier
                            }
                        ),
                    weight = FontWeight.Bold,
                    spacing = 0.dp,
                    onContentChange = { onNoteUpdate(note.copy(name = it)) },
                    fontSize = FontUtils.getTitleFontSize(settingsViewModel),
                    radius = settingsViewModel.settings.value.cornerRadius,
                    settingsViewModel = settingsViewModel
                )
            }
            Text(
                DateUtils.getRelativeTimeSpanString(note.modifiedAt.takeIf { it > 0 } ?: note.createdAt).toString(),
                fontSize = 12.sp, modifier = Modifier.padding(bottom = 8.dp)
            )
            if (note.description.isNotBlank() && !settingsViewModel.settings.value.showOnlyTitle) {
                MarkdownText(
                    isPreview = true,
                    markdown = note.description,
                    isEnabled = settingsViewModel.settings.value.isMarkdownEnabled,
                    spacing = 0.dp,
                    modifier = Modifier
                        .heightIn(max = dimensionResource(R.dimen.max_description_height)),
                    onContentChange = { onNoteUpdate(note.copy(description = it)) },
                    fontSize = FontUtils.getBodyFontSize(settingsViewModel),
                    radius = settingsViewModel.settings.value.cornerRadius,
                    settingsViewModel = settingsViewModel
                )
            }
        }
        }
    }
    }
}
