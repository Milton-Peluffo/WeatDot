package com.tomillabs.weatdot.features.mainview.preferences.app_preferences

import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.BottomSheetDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SheetState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.res.stringResource
import com.tomillabs.weatdot.R
import com.tomillabs.weatdot.core.presentation.components.bottomsheets.BottomSheetContainers
import com.tomillabs.weatdot.core.presentation.components.containers.AppItemGroups
import com.tomillabs.weatdot.core.presentation.components.listitems.AppListItem
import com.tomillabs.weatdot.core.presentation.components.spacers.VerticalSpacer
import com.tomillabs.weatdot.features.mainview.presentation.rememberMainViewScreenState
import com.tomillabs.weatdot.ui.theme.AppDrawables
import com.tomillabs.weatdot.ui.theme.Dimens

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppPreferencesBottomSheet(
    modifier: Modifier = Modifier,
    onDismissRequest: () -> Unit,
    sheetState: SheetState,
) {

    val uriHandler = LocalUriHandler.current
    val screenState = rememberMainViewScreenState(
        sheetState = sheetState
    )
    BottomSheetContainers.Close(
        modifier = modifier
            .statusBarsPadding(),
        onDismissRequest = onDismissRequest,
        sheetState = screenState.sheetState,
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
                            uriHandler.openUri("")
                        }
                    )
                },
                {
                    AppListItem.Navigation(
                        title = stringResource(id = R.string.preferences_terms),
                        icon = AppDrawables.Icons.SheetShield,
                        onClick = {
                            uriHandler.openUri("https://milton-peluffo.github.io/tomil-labs-legal/apps/weatdot/privacy-policy/")
                        }
                    )
                },
            )
        )
        VerticalSpacer(Dimens.SpacingSmall)
        AppListItem.Static(
            title = stringResource(id = R.string.preferences_version),
            icon = AppDrawables.Icons.CloudSpark,
        )
    }
}
