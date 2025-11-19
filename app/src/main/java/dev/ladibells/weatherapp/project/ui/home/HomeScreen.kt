package dev.ladibells.weatherapp.ui.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import dev.ladibells.weatherapp.domain.models.CurrentWeather
import dev.ladibells.weatherapp.domain.models.Daily
import dev.ladibells.weatherapp.domain.models.Hourly
import dev.ladibells.weatherapp.utils.Util
import java.util.Date

const val degreeTxt = "\u0000"

@Composable
fun HomeScreen(
    modifier: Modifier = Modifier,
    homeViewModel: HomeViewModel = hiltViewModel()
) {
    val homeState = homeViewModel.homeState

    Box(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        contentAlignment = Alignment.Center
    ) {
        when (homeState.isLoading) {
            true -> {
                CircularProgressIndicator()
            }
            else -> {
                // Error state
                if (!homeState.error.isNullOrBlank()) {
                    Text(text = homeState.error ?: "Unknown error")
                } else {
                    // Success or empty state
                    val weather = homeState.weather
                    if (weather != null) {
                        homeState.weather.let {
                            CurrentWeatherItem(
                                currentWeather = weather.currentWeather,
                                modifier = Modifier.align(Alignment.TopCenter)
                            )

                            HourlyWeatherItem(
                                hourly = weather.hourly,
                                modifier = Modifier.align(Alignment.BottomCenter)
                            )
                        }

                        homeState.dailyWeatherInfo?.let {
                            Row(
                                modifier = Modifier
                                    .align(Alignment.Center)
                                    .fillMaxWidth()
                                    .padding(top = 16.dp),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                // Give each card equal space so both are visible side-by-side
                                SunsetWeatherItem(
                                    modifier = Modifier.weight(1f),
                                    weatherInfo = it
                                )
                                UvIndexWeatherItem(
                                    modifier = Modifier.weight(1f),
                                    weatherInfo = it
                                )
                            }
                        }
                    } else {
                        // Explicit empty state message so the screen never appears blank
                        Text(text = "No weather data yet. Pull to refresh or try again.")
                    }
                } // 1:19
            }
        }
    }
}

@Composable
fun CurrentWeatherItem(
    modifier: Modifier = Modifier,
    currentWeather: CurrentWeather
) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Icon(
            painter = painterResource(id = currentWeather.weatherStatus.icon),
            contentDescription = null,
            modifier = Modifier.size(120.dp)
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = "${currentWeather.temperature}$degreeTxt", // currentWeather.tempeature.toString() + degreeTxt
            style = MaterialTheme.typography.displayMedium
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = "Weather Status: ${currentWeather.weatherStatus.info}",
            style = MaterialTheme.typography.bodyLarge
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = "Wind speed: ${currentWeather.windDirection} ${currentWeather.windSpeed} km/h",
            style = MaterialTheme.typography.bodyMedium
        )
        Spacer(modifier = Modifier.height(4.dp))

    }
}

@Composable
fun HourlyWeatherItem(
    modifier: Modifier = Modifier,
    hourly: Hourly
) {
    Card(modifier = modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = "Today",
                style = MaterialTheme.typography.bodyMedium
            )
            Text(
                text = Util.formatUnixDate("MMMM,dd", Date().time),
                style = MaterialTheme.typography.bodyMedium
            )
        }
        HorizontalDivider(
            thickness = 2.dp,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        LazyRow(
            modifier = Modifier
                .padding(16.dp)
        ) {
            items(hourly.hourlyInfo) { infoItem ->
                HourlyWeatherInfoItem(
                    hourlyInfo = infoItem
                )
            }
        }
    }
}

@Composable
fun HourlyWeatherInfoItem(
    modifier: Modifier = Modifier,
    hourlyInfo: Hourly.HourlyInfoItem
) {
    Column(
        modifier = modifier
            .padding(8.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "${hourlyInfo.temperature} $degreeTxt",
            style = MaterialTheme.typography.bodySmall
        )
        Spacer(modifier = Modifier.height(8.dp))
        Icon(
            painter = painterResource(id = hourlyInfo.weatherStatus.icon),
            contentDescription = null,
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = "${hourlyInfo.time}",
            style = MaterialTheme.typography.bodySmall
        )
        Spacer(modifier = Modifier.height(8.dp))
    }
}

@Composable
fun SunsetWeatherItem(
    modifier: Modifier = Modifier,
    weatherInfo: Daily.WeatherInfo
) {
    Card(modifier = modifier.padding(horizontal = 8.dp)) {
        Column(
            Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = "Sunrise",
                style = MaterialTheme.typography.headlineSmall
            )
            Text(
                text = weatherInfo.sunrise,
                style = MaterialTheme.typography.displayMedium
            )
            Text(
                text = "Sunset ${weatherInfo.sunset}",
                style = MaterialTheme.typography.bodyMedium
            )
        }
    }
}

@Composable
fun UvIndexWeatherItem(
    modifier: Modifier = Modifier,
    weatherInfo: Daily.WeatherInfo
) {
    Card(modifier = modifier.padding(horizontal = 8.dp)) {
        Column(
            Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = "UV INDEX",
                style = MaterialTheme.typography.headlineSmall
            )
            Text(
                text = weatherInfo.uvIndex.toString(),
                style = MaterialTheme.typography.displayMedium
            )
            Text(
                text = "Status ${weatherInfo.weatherStatus.info}",
                style = MaterialTheme.typography.bodyMedium
            )
        }
    }
}
























