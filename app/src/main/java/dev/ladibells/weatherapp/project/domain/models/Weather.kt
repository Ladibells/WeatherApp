package dev.ladibells.weatherapp.domain.models

data class Weather(
    val daily: Daily,
    val hourly: Hourly,
    val currentWeather: CurrentWeather
)