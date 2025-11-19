package dev.ladibells.weatherapp.domain.models

import dev.ladibells.weatherapp.utils.WeatherInfoItem

data class Hourly(
    val time: List<String>,
    val temperature: List<Double>,
    private val weatherStatus: List<WeatherInfoItem>
) {
    val hourlyInfo: List<HourlyInfoItem>
        get() {
            return time.mapIndexed { index, time ->
                HourlyInfoItem(
                    time = time,
                    temperature = temperature[index],
                    weatherStatus = weatherStatus[index]
                )
            }
        }
    data class HourlyInfoItem(
        val time: String,
        val temperature: Double,
        val weatherStatus: WeatherInfoItem
    )
}
