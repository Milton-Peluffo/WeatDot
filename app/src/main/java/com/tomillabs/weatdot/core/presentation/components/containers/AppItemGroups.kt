package com.tomillabs.weatdot.core.presentation.components.containers

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.ui.Modifier
import com.tomillabs.weatdot.core.presentation.components.fields.LabeledField
import com.tomillabs.weatdot.core.presentation.dividers.Dividers

private val LocalIsGrouped = compositionLocalOf { false }

/**
 * Object that provides container components for grouping multiple user interface elements.
 * Useful for creating sections in settings, forms, or detail screens with a consistent style.
 */
object AppItemGroups {

    /**
     * A container that groups a list of elements within a styled box.
     *
     * @param modifier The modifier to apply to the outer container.
     * @param label Optional text displayed above the group.
     * @param labelExtension Optional text or component displayed alongside the label.
     * @param hasDivider Indicates whether horizontal dividers should be shown between elements.
     * @param hasBorder Indicates whether the group container should have a visible border.
     * @param items A list of composable elements to render inside the group.
     */
    @Composable
    fun ItemGroup(
        modifier: Modifier = Modifier,
        label: String? = null,
        labelExtension: String? = null,
        hasDivider: Boolean = true,
        hasBorder: Boolean = true,
        items: List<@Composable () -> Unit>
    ) {
        Column(modifier = modifier.fillMaxWidth()) {
            LabeledField(
                label = label,
                labelExtension = labelExtension
            ) {
                AppBox(
                    modifier = Modifier.fillMaxWidth(),
                    colors = AppBoxDefaults.boxColors(
                        containerColor = MaterialTheme.colorScheme.surfaceContainerHighest
                    ),
                    hasBorder = hasBorder,
                    shape = MaterialTheme.shapes.large
                ) {
                    Column(modifier = Modifier.fillMaxWidth()) {
                        CompositionLocalProvider(LocalIsGrouped provides true) {
                            items.forEachIndexed { index, item ->
                                item()
                                if (hasDivider) {
                                    if (index < items.size - 1) {
                                        Dividers.HorizontalDivider(isSecondary = true)
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}