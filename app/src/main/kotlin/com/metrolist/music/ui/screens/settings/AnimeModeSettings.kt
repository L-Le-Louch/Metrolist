/**
 * Metrolist Project (C) 2026
 * Licensed under GPL-3.0 | See git history for contributors
 */

package com.metrolist.music.ui.screens.settings

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import coil3.compose.AsyncImage
import com.metrolist.music.LocalPlayerAwareWindowInsets
import com.metrolist.music.R
import com.metrolist.music.constants.AnimeModeEnabledKey
import com.metrolist.music.constants.AnimeModeSelectedThemeKey
import com.metrolist.music.ui.component.IconButton
import com.metrolist.music.ui.component.Material3SettingsGroup
import com.metrolist.music.ui.component.Material3SettingsItem
import com.metrolist.music.ui.theme.AnimeThemes
import com.metrolist.music.ui.utils.backToMain
import com.metrolist.music.utils.AnimeBackgroundStorage
import com.metrolist.music.utils.rememberPreference

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AnimeModeSettings(navController: NavController) {
    val context = LocalContext.current

    val (animeModeEnabled, onAnimeModeEnabledChange) =
        rememberPreference(AnimeModeEnabledKey, defaultValue = false)
    val (selectedThemeId, onSelectedThemeIdChange) =
        rememberPreference(AnimeModeSelectedThemeKey, defaultValue = "")

    // Bumped after saving/removing a background image so the file lookup below re-reads.
    var backgroundRefreshTick by remember { mutableIntStateOf(0) }

    val backgroundFile = remember(selectedThemeId, backgroundRefreshTick) {
        if (selectedThemeId.isNotEmpty()) {
            AnimeBackgroundStorage.getBackground(context, selectedThemeId)
        } else {
            null
        }
    }

    val pickImageLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.PickVisualMedia(),
    ) { uri: Uri? ->
        if (uri != null && selectedThemeId.isNotEmpty()) {
            AnimeBackgroundStorage.saveBackground(context, selectedThemeId, uri)
            backgroundRefreshTick++
        }
    }

    Column(
        modifier = Modifier
            .windowInsetsPadding(LocalPlayerAwareWindowInsets.current)
            .verticalScroll(rememberScrollState()),
    ) {
        Material3SettingsGroup(
            items = listOf(
                Material3SettingsItem(
                    title = { Text(stringResource(R.string.anime_mode)) },
                    description = { Text(stringResource(R.string.anime_mode_description)) },
                    trailingContent = {
                        Switch(
                            checked = animeModeEnabled,
                            onCheckedChange = onAnimeModeEnabledChange,
                        )
                    },
                    onClick = { onAnimeModeEnabledChange(!animeModeEnabled) },
                ),
            ),
        )

        if (animeModeEnabled) {
            Text(
                text = stringResource(R.string.anime_mode_choose_anime),
                style = MaterialTheme.typography.titleMedium,
                modifier = Modifier.padding(start = 16.dp, top = 16.dp, bottom = 8.dp),
            )

            FlowRow(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                AnimeThemes.forEach { theme ->
                    val selected = theme.id == selectedThemeId
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier
                            .clip(RoundedCornerShape(20.dp))
                            .border(
                                width = if (selected) 2.dp else 1.dp,
                                color = if (selected) theme.seedColor else MaterialTheme.colorScheme.outlineVariant,
                                shape = RoundedCornerShape(20.dp),
                            )
                            .clickable { onSelectedThemeIdChange(theme.id) }
                            .padding(horizontal = 12.dp, vertical = 10.dp),
                    ) {
                        Box(
                            modifier = Modifier
                                .size(16.dp)
                                .clip(CircleShape)
                                .background(theme.seedColor),
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = theme.displayName,
                            style = MaterialTheme.typography.bodyMedium,
                        )
                    }
                }
            }

            if (selectedThemeId.isNotEmpty()) {
                Text(
                    text = stringResource(R.string.anime_mode_background_image),
                    style = MaterialTheme.typography.titleMedium,
                    modifier = Modifier.padding(start = 16.dp, top = 24.dp, bottom = 8.dp),
                )

                Material3SettingsGroup(
                    items = buildList {
                        add(
                            Material3SettingsItem(
                                title = { Text(stringResource(R.string.anime_mode_choose_background_image)) },
                                description = {
                                    Text(
                                        if (backgroundFile != null) {
                                            stringResource(R.string.anime_mode_background_image_set)
                                        } else {
                                            stringResource(R.string.anime_mode_background_image_none)
                                        },
                                    )
                                },
                                trailingContent = if (backgroundFile != null) {
                                    {
                                        AsyncImage(
                                            model = backgroundFile,
                                            contentDescription = null,
                                            contentScale = ContentScale.Crop,
                                            modifier = Modifier
                                                .size(48.dp)
                                                .clip(RoundedCornerShape(8.dp)),
                                        )
                                    }
                                } else {
                                    null
                                },
                                onClick = {
                                    pickImageLauncher.launch(
                                        PickVisualMediaRequest(
                                            mediaType = ActivityResultContracts.PickVisualMedia.ImageOnly,
                                        ),
                                    )
                                },
                            ),
                        )
                        if (backgroundFile != null) {
                            add(
                                Material3SettingsItem(
                                    title = { Text(stringResource(R.string.anime_mode_remove_background_image)) },
                                    onClick = {
                                        AnimeBackgroundStorage.removeBackground(context, selectedThemeId)
                                        backgroundRefreshTick++
                                    },
                                ),
                            )
                        }
                    },
                )
            }
        }
    }

    TopAppBar(
        title = { Text(stringResource(R.string.anime_mode)) },
        navigationIcon = {
            IconButton(
                onClick = navController::navigateUp,
                onLongClick = navController::backToMain,
            ) {
                Icon(
                    painterResource(R.drawable.arrow_back),
                    contentDescription = null,
                )
            }
        },
    )
}
