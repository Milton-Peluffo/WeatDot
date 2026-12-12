package com.tomillabs.weatdot.features.mainview.preferences.app_preferences

import android.content.Intent
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.BottomSheetDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SheetState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.res.stringResource
import com.tomillabs.weatdot.BuildConfig
import com.tomillabs.weatdot.R
import com.tomillabs.weatdot.core.presentation.components.bottomsheets.BottomSheetContainers
import com.tomillabs.weatdot.core.presentation.components.containers.AppItemGroups
import com.tomillabs.weatdot.core.presentation.components.listitems.AppListItem
import com.tomillabs.weatdot.core.presentation.components.spacers.VerticalSpacer
import com.tomillabs.weatdot.ui.theme.AppDrawables
import com.tomillabs.weatdot.ui.theme.Dimens
import androidx.core.net.toUri

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppPreferencesBottomSheet(
    modifier: Modifier = Modifier,
    onDismissRequest: () -> Unit,
    sheetState: SheetState,
) {
    val context = LocalContext.current
    val uriHandler = LocalUriHandler.current

    fun openUrlSafely(url: String) {
        if (url.isBlank()) return
        onDismissRequest()
        runCatching {
            uriHandler.openUri(url)
        }.onFailure {
            runCatching {
                val intent = Intent(Intent.ACTION_VIEW, url.toUri()).apply {
                    addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                }
                context.startActivity(intent)
            }
        }
    }

    BottomSheetContainers.Close(
        modifier = modifier
            .statusBarsPadding(),
        onDismissRequest = onDismissRequest,
        sheetState = sheetState,
        scrollState = rememberScrollState(),
        dragHandle = {
            BottomSheetDefaults.DragHandle(
                color = MaterialTheme.colorScheme.secondary
            )
        },
    ) {
        AppItemGroups.ItemGroup(
            hasBorder = false,
            items = listOf(
                {
                    AppListItem.Navigation(
                        title = stringResource(id = R.string.preferences_rate),
                        icon = AppDrawables.Icons.GooglePlay,
                        onClick = {
                            openUrlSafely("https://play.google.com/store/apps/details?id=com.tomillabs.weatdot")
                        }
                    )
                },
                {
                    AppListItem.Navigation(
                        title = stringResource(id = R.string.preferences_terms),
                        icon = AppDrawables.Icons.SheetShield,
                        onClick = {
                            openUrlSafely("https://milton-peluffo.github.io/tomil-labs-legal/apps/weatdot/privacy-policy/")
                        }
                    )
                },
            )
        )
        VerticalSpacer(Dimens.SpacingSmall)
        AppListItem.Static(
            title = stringResource(id = R.string.preferences_version, BuildConfig.VERSION_NAME),
            icon = AppDrawables.Icons.CloudSpark,
        )
    }
}
