package com.kin.easynotes.presentation.screens.settings.settings

import android.content.Context
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ContactSupport
import androidx.compose.material.icons.rounded.BugReport
import androidx.compose.material.icons.rounded.Build
import androidx.compose.material.icons.rounded.Coffee
import androidx.compose.material.icons.rounded.Download
import androidx.compose.material.icons.rounded.Email
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material.icons.rounded.Verified
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.kin.easynotes.R
import com.kin.easynotes.core.constant.ConnectionConst
import com.kin.easynotes.core.constant.SupportConst
import com.kin.easynotes.core.constant.SupportConst.getSupportersMap
import com.kin.easynotes.presentation.screens.settings.SettingsScaffold
import com.kin.easynotes.presentation.screens.settings.model.SettingsViewModel
import com.kin.easynotes.presentation.screens.settings.widgets.ActionType
import com.kin.easynotes.presentation.screens.settings.widgets.ListDialog
import com.kin.easynotes.presentation.screens.settings.widgets.SettingsBox


@Composable
fun AboutScreen(navController: NavController, settingsViewModel: SettingsViewModel) {
    val uriHandler = LocalUriHandler.current
    val context = LocalContext.current
    SettingsScaffold(
        settingsViewModel = settingsViewModel,
        title = stringResource(id = R.string.about),
        onBackNavClicked = { navController.navigateUp() }
    ) {
        LazyColumn {
            item {
                SettingsBox(
                    settingsViewModel = settingsViewModel,
                    title = "EasyNotes-N",
                    description = "by avi-2bits",
                    actionType = ActionType.TEXT,
                    radius = shapeManager(radius = settingsViewModel.settings.value.cornerRadius)
                )
            }
            item {
                SettingsBox(
                    settingsViewModel = settingsViewModel,
                    title = stringResource(R.string.version),
                    description = settingsViewModel.version,
                    actionType = ActionType.TEXT,
                    radius = shapeManager(radius = settingsViewModel.settings.value.cornerRadius)
                )
            }
            item {
                SettingsBox(
                    settingsViewModel = settingsViewModel,
                    title = stringResource(R.string.source_code),
                    actionType = ActionType.LINK,
                    radius = shapeManager(radius = settingsViewModel.settings.value.cornerRadius),
                    linkClicked = { uriHandler.openUri("https://github.com/avi-2bits/EasyNotes-N") }
                )
            }
            item {
                SettingsBox(
                    settingsViewModel = settingsViewModel,
                    title = "License: GPL-3.0",
                    actionType = ActionType.LINK,
                    radius = shapeManager(radius = settingsViewModel.settings.value.cornerRadius),
                    linkClicked = { uriHandler.openUri("https://github.com/avi-2bits/EasyNotes-N/blob/master/LICENSE") }
                )
            }
            item { Spacer(Modifier.height(18.dp)) }
            item {
                SettingsBox(
                    settingsViewModel = settingsViewModel,
                    title = "Based on EasyNotes by Kin69 (modified 2026)",
                    actionType = ActionType.LINK,
                    radius = shapeManager(isFirst = true, radius = settingsViewModel.settings.value.cornerRadius),
                    linkClicked = { uriHandler.openUri("https://github.com/Kin69/EasyNotes") }
                )
            }
            item {
                SettingsBox(
                    settingsViewModel = settingsViewModel,
                    title = "Design inspired by Notally by OmGodse",
                    actionType = ActionType.LINK,
                    radius = shapeManager(isLast = true, radius = settingsViewModel.settings.value.cornerRadius),
                    linkClicked = { uriHandler.openUri("https://github.com/OmGodse/Notally") }
                )
            }
        }
    }
}

@Composable
fun ContributorsClicked(
    context: Context,
    settingsViewModel: SettingsViewModel,
    onExit: () -> Unit
) {
    fun contributors(context: Context): List<Pair<String, String>> {
        val map = getSupportersMap(context)
        return map.flatMap { (role, supporters) ->
            supporters.map { supporter -> Pair(supporter, role) }
        }
    }

    ListDialog(
        text = stringResource(R.string.support_list),
        list = contributors(context),
        settingsViewModel = settingsViewModel,
        onExit = onExit,
        extractDisplayData = { it }
    ) { isFirstItem, isLastItem, displayData ->
        SettingsBox(
            settingsViewModel = settingsViewModel,
            title = displayData.first,
            description = displayData.second,
            radius = shapeManager(isFirst = isFirstItem, isLast = isLastItem, radius = settingsViewModel.settings.value.cornerRadius),
            actionType = ActionType.TEXT,
            customText = "❤"
        )
    }
}


