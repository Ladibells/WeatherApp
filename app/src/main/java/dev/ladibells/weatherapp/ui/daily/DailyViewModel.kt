package dev.ladibells.weatherapp.ui.daily

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import dev.ladibells.weatherapp.domain.repository.WeatherRepository
import dev.ladibells.weatherapp.utils.Response
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class DailyViewModel @Inject constructor(
    private val repository: WeatherRepository
) : ViewModel() {

    var dailyState by mutableStateOf(DailyState())
        private set


    init {
        viewModelScope.launch {
            repository.getWeatherdata().collect { response ->
                when(response) {
                    is Response.Loading -> {
                        dailyState = dailyState.copy(
                            isLoading = true,
                            error = null
                        )
                    }
                    is Response.Success -> {
                        dailyState = dailyState.copy(
                            isLoading = false,
                            error = null,
                            daily = response.data?.daily
                        )
                    }
                    is Response.Error -> {
                        dailyState = dailyState.copy(
                            isLoading = false,
                            error = response.message,
                            daily = null
                        )
                    }
                }
            }
        }
    }
}