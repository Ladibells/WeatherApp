package dev.ladibells.weatherapp.data.mapper_impl

import dev.ladibells.weatherapp.data.mappers.ApiMapper
import dev.ladibells.weatherapp.data.remote.models.ApiCurrentWeather
import dev.ladibells.weatherapp.domain.models.CurrentWeather
import dev.ladibells.weatherapp.utils.Util
import dev.ladibells.weatherapp.utils.WeatherInfoItem

class CurrentWeatherMapper: ApiMapper<CurrentWeather, ApiCurrentWeather> {
    override fun mapToDomain(apiEntity: ApiCurrentWeather): CurrentWeather {
        return CurrentWeather(
            temperature = apiEntity.temperature2m,
            time = parseTime(apiEntity.time),
            weatherStatus = parseWeatherStatus(apiEntity.weatherCode),
            windSpeed = apiEntity.windSpeed10m,
            windDirection = parseWindDirection(apiEntity.windDirection10m),
            isDay = apiEntity.isDay == 1
        )
    }

    private fun parseTime(time: Long): String {
        return Util.formatUnixDate("MMM,d", time)
    }

    private fun parseWeatherStatus(code: Int): WeatherInfoItem {
        return Util.getWeatherInfo(code)
    }
    private fun parseWindDirection(windDirection: Double): String {
        return Util.getWindDirection(windDirection)
    }

}