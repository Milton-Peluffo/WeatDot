package com.tomillabs.weatdot.features.mainview.presentation

import android.Manifest
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.zIndex
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.airbnb.lottie.compose.LottieAnimation
import com.airbnb.lottie.compose.LottieCompositionSpec
import com.airbnb.lottie.compose.LottieConstants
import com.airbnb.lottie.compose.rememberLottieComposition
import com.tomillabs.weatdot.R
import com.tomillabs.weatdot.core.presentation.components.scaffolds.AppScaffold
import com.tomillabs.weatdot.core.presentation.components.spacers.HorizontalSpacer
import com.tomillabs.weatdot.core.presentation.components.spacers.VerticalSpacer
import com.tomillabs.weatdot.core.presentation.components.texts.SectionText
import com.tomillabs.weatdot.core.presentation.components.texts.Texts
import com.tomillabs.weatdot.core.presentation.components.topbars.AppTopBars
import com.tomillabs.weatdot.core.util.TimeFormatter
import com.tomillabs.weatdot.features.mainview.preferences.app_preferences.AppPreferencesBottomSheet
import com.tomillabs.weatdot.features.mainview.presentation.components.WeatherDataContainer
import com.tomillabs.weatdot.features.mainview.presentation.components.cards.DailyWeatherItemCard
import com.tomillabs.weatdot.features.mainview.presentation.components.cards.HourlyWeatherCard
import com.tomillabs.weatdot.features.mainview.presentation.components.cards.InformationCard
import com.tomillabs.weatdot.ui.theme.AppDrawables
import com.tomillabs.weatdot.ui.theme.Dimens
import com.tomillabs.weatdot.ui.theme.NDotFontFamily
import com.tomillabs.weatdot.ui.theme.TechMonoFontFamily

/**
 * Stateful composable.
 *
 * Connects to [MainViewViewModel], collects [MainViewUiState], owns the location permission
 * launcher, and triggers location and refresh actions.
 */
@Composable
fun MainViewScreen(
    modifier: Modifier = Modifier,
    viewModel: MainViewViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    val permissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestMultiplePermissions()
    ) { permission ->
        val isGranted = permission.values.all { it }
        if (isGranted) {
            viewModel.fetchCurrentGpsLocation()
        }

    }

    LaunchedEffect(Unit) {
        permissionLauncher.launch(
            arrayOf(
                Manifest.permission.ACCESS_FINE_LOCATION,
                Manifest.permission.ACCESS_COARSE_LOCATION
            )
        )
    }

    MainViewContent(
        modifier = modifier,
        uiState = uiState,
        onRefresh = { viewModel.onPullToRefresh() }
    )
}

/**
 * Stateful composable.
 *
 * Displays the weather UI and owns the scroll state used for the parallax header effect.
 * Application data remains passed in through [uiState], and refresh actions are delegated
 * through [onRefresh].
 */

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainViewContent(
    modifier: Modifier = Modifier,
    uiState: MainViewUiState,
    onRefresh: () -> Unit
) {
    val currentWeather = uiState.weatherInfo?.currentWeather
    val context = LocalContext.current
    val systemFormat = TimeFormatter.getSystemTimeFormat(context)
    val screenState = rememberMainViewScreenState()
    val scrollState = rememberScrollState()

    AppScaffold(
        topBar = {
            AppTopBars.ButtonTopBar(
                icon = AppDrawables.Icons.ClearSky,
                onClick =  { screenState.openMainViewPreferences() },
            )
        },
        modifier = modifier.fillMaxSize(),
    ) { innerPadding ->
        PullToRefreshBox(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            isRefreshing = uiState.isLoading,
            onRefresh = { onRefresh() }
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(scrollState)
            ) {
                if (uiState.statusMessageRes != null) {
                    uiState.statusMessageRes.let { messageRes ->
                        VerticalSpacer(Dimens.SpacingMedium)
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.Center
                        ) {
                            if (uiState.isLoading) {
                                CircularProgressIndicator(
                                    modifier = Modifier.size(Dimens.IconSizeTiny),
                                    color = MaterialTheme.colorScheme.onSurface,
                                    strokeWidth = Dimens.BorderNormal
                                )
                                HorizontalSpacer(Dimens.SpacingTiny)
                            }
                            Texts.BodySmall(
                                text = stringResource(messageRes),
                                isSecondary = true
                            )
                        }
                    }
                } else if (uiState.error != null) {
                    Texts.BodySmall(
                        text = uiState.statusMessageRes ?: "",
                        color = MaterialTheme.colorScheme.error,
                        modifier = Modifier.align(Alignment.CenterHorizontally)
                    )
                }
                VerticalSpacer(Dimens.SpacingExtraLarge)
                MainViewHeader(
                    uiState = uiState,
                    modifier = Modifier
                        .fillMaxWidth()
                        .graphicsLayer {
                            val scroll = scrollState.value
                            translationY = scroll * 0.65f
                            val fadeDistance = size.height * 0.7f
                            alpha = if (fadeDistance > 0f) {
                                (1f - (scroll / fadeDistance)).coerceIn(0f, 1f)
                            } else 1f
                        }
                )

                WeatherDataContainer(
                    modifier = Modifier
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        InformationCard(
                            data = "${currentWeather?.humidity?.toInt() ?: "--"}",
                            dataUnits = "%",
                            dataDescription = stringResource(R.string.main_view_humidity)
                        )
                        InformationCard(
                            data = "${currentWeather?.windSpeed ?: "--"}",
                            dataUnits = "km/h",
                            dataDescription = stringResource(R.string.main_view_wind_speed)
                        )
                        InformationCard(
                            data = "${currentWeather?.pressure?.toInt() ?: "--"}",
                            dataUnits = "hPa",
                            dataDescription = stringResource(R.string.main_view_pressure)
                        )
                    }

                    SectionText(text = stringResource(R.string.main_view_today_forecast))

                    val hourlyForecast = uiState.weatherInfo?.hourlyForecast ?: emptyList()

                    LazyRow(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(Dimens.SpacingTiny),
                    ) {
                        items(
                            items = hourlyForecast,
                            key = { it.time }
                        ) { hourlyItem ->
                            val formattedTime =
                                TimeFormatter.formatHour(hourlyItem.time, systemFormat)
                            HourlyWeatherCard(
                                hour = formattedTime.hour,
                                period = formattedTime.period,
                                temperature = "${hourlyItem.temperature.toInt()}°",
                                icon = hourlyItem.weatherType.iconRes
                            )
                        }
                    }

                    SectionText(text = stringResource(R.string.main_view_seven_days_forecast))

                    val dailyForecast = uiState.weatherInfo?.dailyForecast ?: emptyList()

                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        verticalArrangement = Arrangement.spacedBy(Dimens.SpacingTiny),
                    ) {
                        dailyForecast.forEach { dailyItem ->
                            val dayNameText = if (dailyItem.isToday) {
                                stringResource(R.string.main_view_today_day, dailyItem.dayName)
                            } else {
                                dailyItem.dayName
                            }

                            DailyWeatherItemCard(
                                dayName = dayNameText,
                                icon = dailyItem.weatherType.iconRes,
                                minTemperature = "${dailyItem.minTemperature.toInt()}°",
                                maxTemperature = "${dailyItem.maxTemperature.toInt()}°"
                            )
                        }
                    }
                }
            }
        }

        // ============== DIALOGS & BOTTOMSHEETS ==============
        when (val action = screenState.activeAction) {
            is MainScreenAction.MainViewPreferences -> {
                AppPreferencesBottomSheet(
                    onDismissRequest = { screenState.dismissAction() },
                    sheetState = screenState.sheetState,
                )
            }

            else -> {}
        }
    }

}

/**
 * Stateful composable.
 *
 * Renders the weather header from [uiState] and owns the remembered Lottie composition state.
 * It has no externally writable state.
 */
@Composable
private fun MainViewHeader(
    uiState: MainViewUiState,
    modifier: Modifier = Modifier
) {
    val currentWeather = uiState.weatherInfo?.currentWeather
    val weatherType = currentWeather?.weatherType

    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Texts.TitleLarge(
            text = uiState.cityName, fontFamily = TechMonoFontFamily,
        )
        VerticalSpacer(Dimens.SpacingTiny)
        Texts.TitleSmall(
            text = uiState.countryName,
            isSecondary = true,
            fontFamily = TechMonoFontFamily
        )

        VerticalSpacer(Dimens.SpacingLarge)

        Row(
            modifier = Modifier.padding(horizontal = 15.dp, vertical = 5.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Texts.Headline(
                text = "${currentWeather?.temperature?.toInt() ?: "--"}",
                color = MaterialTheme.colorScheme.onSurface,
                fontWeight = FontWeight.Normal,
                fontFamily = NDotFontFamily
            )
            HorizontalSpacer(Dimens.SpacingSmall)
            Texts.Headline(
                text = "°C",
                color = MaterialTheme.colorScheme.secondary,
                fontWeight = FontWeight.Normal,
                fontFamily = NDotFontFamily
            )
        }

        VerticalSpacer(Dimens.SpacingSmall)

        Box(contentAlignment = Alignment.Center) {
            Column(
                modifier = Modifier.zIndex(1f),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                val backgroundRes =
                    weatherType?.backgroundRes ?: AppDrawables.Backgrounds.Thunderstorm
                val lottieComposition by rememberLottieComposition(
                    LottieCompositionSpec.RawRes(backgroundRes)
                )

                LottieAnimation(
                    composition = lottieComposition,
                    iterations = LottieConstants.IterateForever,
                    modifier = Modifier
                        .fillMaxWidth()
                        .aspectRatio(1.4f)
                )

                VerticalSpacer(Dimens.SpacingTiny)

                Row(
                    modifier = Modifier.padding(horizontal = 15.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        modifier = Modifier
                            .padding(end = Dimens.SpacingTiny)
                            .size(Dimens.IconSizeNormal),
                        painter = painterResource(
                            weatherType?.iconRes ?: AppDrawables.Icons.ClearSky
                        ),
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onSurface
                    )
                    Texts.Body(
                        text = weatherType?.let { stringResource(it.weatherDescRes) }
                            ?: "Empty",
                        fontFamily = TechMonoFontFamily
                    )
                }
            }
        }

        VerticalSpacer(Dimens.SpacingSmall)
    }
}