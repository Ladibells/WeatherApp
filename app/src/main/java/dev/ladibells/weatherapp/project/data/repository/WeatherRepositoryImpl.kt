package dev.ladibells.weatherapp.data.repository

import dev.ladibells.weatherapp.data.mapper_impl.ApiWeatherMapper
import dev.ladibells.weatherapp.data.remote.WeatherApi
import dev.ladibells.weatherapp.domain.models.Weather
import dev.ladibells.weatherapp.domain.repository.WeatherRepository
import dev.ladibells.weatherapp.utils.Response
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class WeatherRepositoryImpl @Inject constructor(
    private val weatherApi: WeatherApi,
    private val apiWeatherMapper: ApiWeatherMapper
) : WeatherRepository {
    override fun getWeatherdata(): Flow<Response<Weather>> = flow {
        emit(Response.Loading())
        val apiWeather = weatherApi.getWeatherData()
        val weather = apiWeatherMapper.mapToDomain(apiWeather)
        emit(Response.Success(weather))
    }.catch { e ->
        e.printStackTrace()
        emit(Response.Error(e.message.orEmpty()))
     }
}