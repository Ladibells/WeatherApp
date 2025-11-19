package dev.ladibells.weatherapp.domain.models

import dev.ladibells.weatherapp.utils.WeatherInfoItem

data class CurrentWeather(
    val temperature: Double,
    val time: String,
    val weatherStatus: WeatherInfoItem,
    val windSpeed: Double,
    val windDirection: String,
    val isDay: Boolean
)
