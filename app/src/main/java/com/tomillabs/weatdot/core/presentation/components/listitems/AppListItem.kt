package com.tomillabs.weatdot.core.presentation.components.listitems

import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.tomillabs.weatdot.core.presentation.components.containers.AppBox
import com.tomillabs.weatdot.core.presentation.components.containers.AppBoxDefaults
import com.tomillabs.weatdot.core.presentation.components.spacers.HorizontalSpacer
import com.tomillabs.weatdot.core.presentation.components.texts.Texts
import com.tomillabs.weatdot.ui.theme.Alpha
import com.tomillabs.weatdot.ui.theme.AppDrawables
import com.tomillabs.weatdot.ui.theme.Dimens

private val LocalIsGrouped = compositionLocalOf { false }

object AppListItem {


    /** Navigation component with a chevron icon at the end.
     * It can include an optional component to the left of the icon to display specific information.
     * **/
    @Composable
    fun Navigation(
        onClick: () -> Unit,
        modifier: Modifier = Modifier,
        icon: Int? = null,
        containerColor: Color? = null,
        title: String,
        subtitle: String? = null,
        trailingContent: @Composable (() -> Unit)? = null,
    ) {
        HabitiiListItemContainer(
            modifier = modifier,
            containerColor = containerColor,
            onClick = onClick
        ) {
            ListItem(
                icon = icon,
                title = title,
                subtitle = subtitle,
                trailingContent = {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        trailingContent?.invoke()
                    }
                    HorizontalSpacer(Dimens.SpacingExtraSmall)
                    Icon(
                        painter = painterResource(AppDrawables.Icons.ChevronRight),
                        contentDescription = null,
                        modifier = Modifier.size(Dimens.IconSizeNormal),
                        tint = MaterialTheme.colorScheme.onSurface.copy(alpha = Alpha.AlphaMedium)
                    )
                }
            )
        }
    }

    @Composable
    fun Action(
        modifier: Modifier = Modifier,
        icon: Int? = null,
        containerColor: Color? = null,
        title: String,
        subtitle: String? = null,
        isWarning: Boolean = false,
        trailingContent: @Composable (() -> Unit)? = null,
        isLoading: Boolean = false,
        onClick: () -> Unit,
    ) {
        val contentColor =
            if (isWarning) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.onSurface

        HabitiiListItemContainer(
            modifier = modifier,
            containerColor = containerColor,
            onClick = onClick
        ) {
            ListItem(
                icon = icon,
                title = title,
                subtitle = subtitle,
                contentColor = contentColor,
                trailingContent = {
                    if (isLoading) {
                        CircularProgressIndicator(
                            modifier = Modifier.size(Dimens.IconSizeNormal),
                            color = contentColor,
                            strokeWidth = Dimens.BorderNormal
                        )
                    }
                    trailingContent?.invoke()
                })
        }
    }

    @Composable
    fun Static(
        modifier: Modifier = Modifier,
        icon: Int? = null,
        containerColor: Color? = null,
        title: String,
        subtitle: String? = null,
        isWarning: Boolean = false,
        trailingContent: @Composable (() -> Unit)? = null,
    ) {
        val contentColor =
            if (isWarning) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.onSurface

        HabitiiListItemContainer(
            modifier = modifier,
            containerColor = containerColor
        ) {
            ListItem(
                icon = icon,
                title = title,
                subtitle = subtitle,
                contentColor = contentColor,
                trailingContent = {
                    trailingContent?.invoke()
                })
        }
    }

    @Composable
    private fun HabitiiListItemContainer(
        modifier: Modifier = Modifier,
        containerColor: Color? = null,
        onClick: (() -> Unit)? = null,
        content: @Composable BoxScope.() -> Unit
    ) {
        val isGrouped = LocalIsGrouped.current
        val defaultColor = MaterialTheme.colorScheme.surfaceContainerHighest
        val resolvedColor = containerColor ?: defaultColor

        AppBox(
            modifier = modifier.fillMaxWidth(),
            onClick = onClick ?: {},
            isClickable = onClick != null,
            colors = AppBoxDefaults.boxColors(
                containerColor = if (isGrouped) Color.Transparent else resolvedColor
            ),
            shape = if (isGrouped) RectangleShape else MaterialTheme.shapes.large,
            hasBorder = false,
            elevation = 0.dp,
            content = content
        )
    }

    @Composable
    private fun ListItem(
        icon: Int? = null,
        title: String,
        subtitle: String? = null,
        modifier: Modifier = Modifier,
        trailingContent: @Composable (() -> Unit)? = null,
        padding: Dp = Dimens.SpacingMedium,
        contentColor: Color = MaterialTheme.colorScheme.onSurface
    ) {

        Row(
            modifier = modifier
                .fillMaxWidth()
                .padding(padding),
            verticalAlignment = Alignment.CenterVertically
        ) {
            if (icon != null) {
                Icon(
                    painter = painterResource(icon),
                    contentDescription = null,
                    modifier = Modifier.size(Dimens.IconSizeNormal),
                    tint = contentColor
                )

                HorizontalSpacer(Dimens.SpacingMedium)
            }

            Column(modifier = Modifier.weight(1f)) {
                Texts.Body(text = title, color = contentColor)

                if (!subtitle.isNullOrBlank()) {
                    Texts.LabelMedium(
                        text = subtitle,
                        isSecondary = true,
                        color = contentColor.copy(alpha = Alpha.AlphaHigh)
                    )
                }
            }
            HorizontalSpacer(Dimens.SpacingSmall)
            trailingContent?.invoke()
        }
    }
}
