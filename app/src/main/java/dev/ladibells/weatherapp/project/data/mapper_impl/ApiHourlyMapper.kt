package dev.ladibells.weatherapp.data.mapper_impl

import dev.ladibells.weatherapp.data.mappers.ApiMapper
import dev.ladibells.weatherapp.data.remote.models.ApiHourlyWeather
import dev.ladibells.weatherapp.domain.models.Hourly
import dev.ladibells.weatherapp.utils.Util
import dev.ladibells.weatherapp.utils.WeatherInfoItem

class ApiHourlyMapper: ApiMapper<Hourly, ApiHourlyWeather> {
    override fun mapToDomain(apiEntity: ApiHourlyWeather): Hourly {
        return Hourly(
            temperature = apiEntity.temperature2m,
            time = parseTime(apiEntity.time),
            weatherStatus = parseWeatherStatus(apiEntity.weatherCode)
        )
    }

    private fun parseTime(time: List<Long>): List<String> {
        return time.map { Util.formatUnixDate("HH:mm", it) }
    }

    private fun parseWeatherStatus(code: List<Int>): List<WeatherInfoItem> {
        return code.map { Util.getWeatherInfo(it) }
    }
}