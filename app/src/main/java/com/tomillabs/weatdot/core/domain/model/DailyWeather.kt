package com.tomillabs.weatdot.core.domain.model

data class DailyWeather(
    val date: String,
    val dayName: String,
    val isToday: Boolean = false,
    val minTemperature: Double,
    val maxTemperature: Double,
    val weatherType: WeatherType
)