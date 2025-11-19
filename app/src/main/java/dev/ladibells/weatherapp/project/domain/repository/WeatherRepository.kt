package dev.ladibells.weatherapp.domain.repository

import dev.ladibells.weatherapp.domain.models.Weather
import dev.ladibells.weatherapp.utils.Response
import kotlinx.coroutines.flow.Flow

interface WeatherRepository {
    fun getWeatherdata(): Flow<Response<Weather>>
}