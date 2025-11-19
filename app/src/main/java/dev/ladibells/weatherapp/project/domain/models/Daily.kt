package dev.ladibells.weatherapp.domain.models

import dev.ladibells.weatherapp.utils.WeatherInfoItem

data class Daily(
    private val temperatureMax: List<Double>,
    private val temperatureMin: List<Double>,
    private val sunrise: List<String>,
    private val sunset: List<String>,
    private val uvIndex: List<Double>,
    private val windSpeed: List<Double>,
    private val windDirection: List<String>,
    private val weatherStatus: List<WeatherInfoItem>,
    private val time: List<String>
) {
    val weatherInfo: List<WeatherInfo>
        get() {
            val dailyWeatherInfo = mutableListOf<WeatherInfo>()
            for (i in temperatureMin.indices) {
                dailyWeatherInfo.add(
                    WeatherInfo(
                        temperatureMax = temperatureMax[i],
                        temperatureMin = temperatureMin[i],
                        sunrise = sunrise[i],
                        sunset = sunset[i],
                        time = time[i],
                        uvIndex = uvIndex[i],
                        windSpeed = windSpeed[i],
                        windDirection = windDirection[i],
                        weatherStatus = weatherStatus[i]
                    )
                )
            }
            return dailyWeatherInfo
        }
    data class WeatherInfo(
        val temperatureMax: Double,
        val temperatureMin: Double,
        val sunrise: String,
        val sunset: String,
        val uvIndex: Double,
        val windSpeed: Double,
        val windDirection: String,
        val weatherStatus: WeatherInfoItem,
        val time: String
    )
}
