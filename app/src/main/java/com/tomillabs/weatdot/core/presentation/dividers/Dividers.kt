package com.tomillabs.weatdot.core.presentation.dividers

import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.Dp
import com.tomillabs.weatdot.ui.theme.Alpha
import com.tomillabs.weatdot.ui.theme.Dimens

object Dividers {

    @Composable
    fun VerticalDivider(
        modifier: Modifier = Modifier,
        thickness: Dp = Dimens.BorderTiny,
        isSecondary: Boolean = true
    ) {
        VerticalDivider(
            modifier = modifier
                .fillMaxHeight(),
            thickness = thickness,
            color = if (isSecondary)
                MaterialTheme.colorScheme.outline.copy(alpha = Alpha.AlphaLow)
            else
                MaterialTheme.colorScheme.outline
        )
    }

    @Composable
    fun HorizontalDivider(
        modifier: Modifier = Modifier,
        thickness: Dp = Dimens.BorderTiny,
        isSecondary: Boolean = true
    ) {
        HorizontalDivider(
            modifier = modifier
                .fillMaxWidth(),
            thickness = thickness,
            color = if (isSecondary)
                MaterialTheme.colorScheme.outline.copy(alpha = Alpha.AlphaLow)
            else
                MaterialTheme.colorScheme.outline
        )
    }
}