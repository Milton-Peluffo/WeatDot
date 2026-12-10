package com.tomillabs.weatdot.features.mainview.presentation.components.cards

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.tomillabs.weatdot.core.presentation.components.spacers.VerticalSpacer
import com.tomillabs.weatdot.core.presentation.components.texts.Texts
import com.tomillabs.weatdot.ui.theme.Dimens
import com.tomillabs.weatdot.ui.theme.NDotFontFamily
import com.tomillabs.weatdot.ui.theme.TechMonoFontFamily

@Composable
fun HourlyWeatherCard(
    modifier: Modifier = Modifier,
    hour: String,
    period: String? = null,
    temperature: String,
    icon: Int,
) {
    Card(
        modifier = modifier,
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceContainer
        ),
        shape = MaterialTheme.shapes.extraLarge,
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier
                .padding(horizontal = 25.dp, vertical = 13.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Texts.BodySmall(text = hour, isSecondary = true, fontFamily = TechMonoFontFamily)
            if (period != null) {
                VerticalSpacer(Dimens.SpacingTiny)
                Texts.BodySmall(text = period, isSecondary = true, fontFamily = TechMonoFontFamily)
            }
            VerticalSpacer(Dimens.SpacingExtraSmall)
            Icon(
                painter = painterResource(icon),
                contentDescription = "",
                tint = MaterialTheme.colorScheme.onSurface
            )
            VerticalSpacer(Dimens.SpacingExtraSmall)
            Texts.TitleSmall(
                text = temperature,
                fontWeight = FontWeight.Normal,
                fontFamily = NDotFontFamily
            )
            VerticalSpacer(Dimens.SpacingExtraSmall)
            Box(
                modifier = Modifier
                    .size(6.dp)
                    .clip(shape = CircleShape)
                    .background(color = MaterialTheme.colorScheme.secondary)
            )
        }
    }
}