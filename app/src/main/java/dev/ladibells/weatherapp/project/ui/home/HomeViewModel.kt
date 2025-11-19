package dev.ladibells.weatherapp.ui.home

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import dev.ladibells.weatherapp.domain.repository.WeatherRepository
import dev.ladibells.weatherapp.utils.Response
import dev.ladibells.weatherapp.utils.Util
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val repository: WeatherRepository
) : ViewModel() {
    var homeState by mutableStateOf(HomeState())
        private set

    init {
        viewModelScope.launch {
            repository.getWeatherdata().collect { response ->
                when (response) {
                    is Response.Loading -> {
                        homeState = homeState.copy(isLoading = true)
                    }
                    is Response.Success -> {
                        homeState = homeState.copy(
                            isLoading = false,
                            error = null,
                            weather = response.data
                        )
                        val todayDailyWeatherInfo = response.data?.daily?.weatherInfo?.find {
                            Util.isTodayDate(it.time)
                        }
                        homeState = homeState.copy(dailyWeatherInfo = todayDailyWeatherInfo)
                    }
                    is Response.Error -> {
                        homeState = homeState.copy(
                            isLoading = false,
                            error = response.message,
                        )
                    }
                }
            }
        }
    }


}