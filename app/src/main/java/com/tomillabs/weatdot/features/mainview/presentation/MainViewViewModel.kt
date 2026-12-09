package com.tomillabs.weatdot.features.mainview.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.tomillabs.weatdot.R
import com.tomillabs.weatdot.core.domain.model.NetWorkException
import com.tomillabs.weatdot.core.domain.use_case.AppUseCases
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.util.Locale
import javax.inject.Inject
import kotlin.time.Duration.Companion.milliseconds

/**
 * ViewModel managing UI state and user interactions for the main weather screen.
 *
 * Connects domain use cases ([AppUseCases]) with [MainViewUiState] via [StateFlow],
 * handling pull-to-refresh gestures, GPS location updates, and reactive offline-first weather data.
 *
 * @property appUseCases Container for all domain business logic use cases.
 */
@HiltViewModel
class MainViewViewModel @Inject constructor(
    private val appUseCases: AppUseCases,
) : ViewModel() {

    private val _uiState = MutableStateFlow(MainViewUiState())
    val uiState = _uiState.asStateFlow()

    init {
        fetchCurrentGpsLocation()
        observeSavedLocationAndRoomCache()
    }


    fun onPullToRefresh() {
        viewModelScope.launch {
            fetchCurrentGpsLocation()
            appUseCases.getSavedLocationUseCase().collect { savedLocation ->
                refreshWeatherData(
                    lat = savedLocation.latitude,
                    long = savedLocation.longitude,
                    cityName = savedLocation.cityName,
                    countryName = savedLocation.countryName
                )
                return@collect
            }
        }
    }

    fun observeSavedLocationAndRoomCache() {
        viewModelScope.launch {
            appUseCases.getSavedLocationUseCase().collect { savedLocation ->
                _uiState.update {
                    it.copy(
                        cityName = savedLocation.cityName,
                        countryName = savedLocation.countryName,
                    )
                }
                refreshWeatherData(
                    lat = savedLocation.latitude,
                    long = savedLocation.longitude,
                    cityName = savedLocation.cityName,
                    countryName = savedLocation.countryName
                )
            }
        }

        viewModelScope.launch {
            appUseCases.getWeatherFlowUseCase().collect { weatherInfo ->
                _uiState.update {
                    it.copy(
                        weatherInfo = weatherInfo,
                        lastWeatherUpdate = weatherInfo?.updatedAtTimestamp,
                    )
                }
            }
        }
    }

    fun fetchCurrentGpsLocation() {
        viewModelScope.launch {
            val coordinates = appUseCases.getLocationUseCase()
            if (coordinates != null) {
                try {
                    val userLanguage = Locale.getDefault().language

                    val userLocation = appUseCases.getCityAndCountryUseCase(
                        latitude = coordinates.latitude,
                        longitude = coordinates.longitude,
                        language = userLanguage
                    )
                    appUseCases.saveLocationUseCase(userLocation)
                } catch (e: Exception) {
                    e.printStackTrace()
                }
            }
        }
    }

    fun refreshWeatherData(lat: Double, long: Double, cityName: String, countryName: String) {
        viewModelScope.launch {
            _uiState.update {
                it.copy(
                    isLoading = true,
                    error = null,
                    statusMessageRes = R.string.main_view_message_updating
                )
            }
            val result = appUseCases.fetchWeatherUseCase(lat, long, cityName, countryName)
            delay(1500L.milliseconds)
            result.onSuccess {
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        error = null,
                        statusMessageRes = R.string.main_view_message_updated
                    )
                }
            }
            delay(1500L.milliseconds)
            result.onFailure { exception ->

                val errorRes = when (exception) {
                    is NetWorkException.NoInternetConnection -> R.string.main_view_error_no_internet
                    is NetWorkException.ServerError -> R.string.main_view_error_server
                    is NetWorkException.Timeout -> R.string.main_view_error_time_out
                    else -> null
                }

                _uiState.update {
                    it.copy(
                        isLoading = false,
                        statusMessageRes = errorRes
                    )
                }
            }
            delay(3000L.milliseconds)
            _uiState.update { it.copy(statusMessageRes = null) }
        }
    }
}