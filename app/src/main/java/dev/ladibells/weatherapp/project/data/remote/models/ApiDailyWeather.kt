package dev.ladibells.weatherapp.data.remote.models


import kotlinx.serialization.InternalSerializationApi
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@OptIn(InternalSerializationApi::class)
@Serializable
data class ApiDailyWeather(
    @SerialName("sunrise")
    // With timeformat=unixtime, Open‑Meteo returns sunrise as UNIX seconds (numbers),
    // so this must be a numeric list, not strings.
    val sunrise: List<Long>,
    @SerialName("sunset")
    // Same as sunrise: numeric UNIX timestamps.
    val sunset: List<Long>,
    @SerialName("temperature_2m_max")
    val temperature2mMax: List<Double>,
    @SerialName("temperature_2m_min")
    val temperature2mMin: List<Double>,
    @SerialName("time")
    val time: List<Long>,
    @SerialName("uv_index_max")
    val uvIndexMax: List<Double>,
    @SerialName("weather_code")
    val weatherCode: List<Int>,
    @SerialName("wind_direction_10m_dominant")
    val windDirection10mDominant: List<Double>,
    @SerialName("wind_speed_10m_max")
    val windSpeed10mMax: List<Double>
)