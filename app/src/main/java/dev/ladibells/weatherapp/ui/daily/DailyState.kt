package dev.ladibells.weatherapp.ui.daily

import dev.ladibells.weatherapp.domain.models.Daily

data class DailyState(
    val daily: Daily? = null,
    val error: String? = null,
    val isLoading: Boolean = false
)
