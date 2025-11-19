package dev.ladibells.weatherapp.ui.home

import dev.ladibells.weatherapp.domain.models.Daily
import dev.ladibells.weatherapp.domain.models.Weather

data class HomeState(
    val weather: Weather? = null,
    val isLoading: Boolean = false,
    val error: String? = null,
    val dailyWeatherInfo: Daily.WeatherInfo? = null
)
