package dev.ladibells.weatherapp.data.mapper_impl

import dev.ladibells.weatherapp.data.mappers.ApiMapper
import dev.ladibells.weatherapp.data.remote.models.ApiCurrentWeather
import dev.ladibells.weatherapp.data.remote.models.ApiDailyWeather
import dev.ladibells.weatherapp.data.remote.models.ApiHourlyWeather
import dev.ladibells.weatherapp.data.remote.models.ApiWeather
import dev.ladibells.weatherapp.domain.models.CurrentWeather
import dev.ladibells.weatherapp.domain.models.Daily
import dev.ladibells.weatherapp.domain.models.Hourly
import dev.ladibells.weatherapp.domain.models.Weather
import dev.ladibells.weatherapp.di.ApiCurrentWeatherMapperAnnotation
import dev.ladibells.weatherapp.di.ApiDailyMapperAnnotation
import dev.ladibells.weatherapp.di.ApiHourlyWeatherMapperAnnotation
import javax.inject.Inject

class ApiWeatherMapper @Inject constructor(
    @ApiDailyMapperAnnotation
    private val apiDailyMapper: ApiMapper<Daily, ApiDailyWeather>,
    @ApiHourlyWeatherMapperAnnotation
    private val apiHourlyMapper: ApiMapper<Hourly, ApiHourlyWeather>,
    @ApiCurrentWeatherMapperAnnotation
    private val apiCurrentWeatherMapper: ApiMapper<CurrentWeather, ApiCurrentWeather>,

    ) : ApiMapper<Weather, ApiWeather> {
    override fun mapToDomain(apiEntity: ApiWeather): Weather {
        return Weather(
            currentWeather = apiCurrentWeatherMapper.mapToDomain(apiEntity.current),
            daily = apiDailyMapper.mapToDomain(apiEntity.daily),
            hourly = apiHourlyMapper.mapToDomain(apiEntity.hourly)
        )
    }
}