package dev.ladibells.weatherapp.ui.daily

import android.annotation.SuppressLint
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import dev.ladibells.weatherapp.R
import dev.ladibells.weatherapp.domain.models.Daily
import dev.ladibells.weatherapp.ui.home.SunsetWeatherItem
import dev.ladibells.weatherapp.ui.home.UvIndexWeatherItem
import dev.ladibells.weatherapp.ui.home.degreeTxt


@Composable
fun DailyScreen(
    modifier: Modifier = Modifier,
    dailyViewModel: DailyViewModel = hiltViewModel()
) {
    val dailyState = dailyViewModel.dailyState
    var selectedWeatherIndex by remember { mutableIntStateOf(0) }
    val currentDailyWeatherItem = remember ( key1 = selectedWeatherIndex, key2 = dailyState ) {
        dailyState.daily?.weatherInfo?.get(selectedWeatherIndex)
    }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Top
    ) {
        when (dailyState.isLoading) {
            true -> {
                item {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.Center
                    ) {
                        CircularProgressIndicator()
                    }
                }
            }
            false -> {
                item {
//                    Spacer(modifier = Modifier.height(70.dp))
                    currentDailyWeatherItem?.let {
                        Text(
                            text = "Max ${it.temperatureMax} Min ${it.temperatureMin}",
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }
                }
                item {
                    Spacer(modifier = Modifier.height(24.dp))
                    Text(
                        text = "7 Days Forecast",
                        style = MaterialTheme.typography.headlineSmall
                    )
                    Spacer(modifier = Modifier.height(24.dp))
                }
                item {
                    LazyRow() {
                        dailyState.daily?.let { daily ->
                            itemsIndexed(items = daily.weatherInfo) { index, weatherInfo ->
                                val selectedColor = if (selectedWeatherIndex == index) MaterialTheme.colorScheme.inverseSurface else CardDefaults.cardColors().containerColor
                                DailyWeatherInfoItem(
                                    weatherInfo = weatherInfo,
                                    backgroundColor = selectedColor,
                                    onClick = { selectedWeatherIndex = index }
                                )
                            }
                        }
                    }
                }

                // Weekly summary section to make the screen feel richer
                dailyState.daily?.let { daily ->
                    item {
                        Spacer(modifier = Modifier.height(24.dp))
                        Text(
                            text = "This Week at a Glance",
                            style = MaterialTheme.typography.headlineSmall
                        )
                        Spacer(modifier = Modifier.height(12.dp))

                        val infos = daily.weatherInfo
                        if (infos.isNotEmpty()) {
                            val avgMax = infos.map { it.temperatureMax }.average()
                            val avgMin = infos.map { it.temperatureMin }.average()
                            val maxUvIndex = infos.maxByOrNull { it.uvIndex }
                            val maxWind = infos.maxByOrNull { it.windSpeed }

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(16.dp)
                            ) {
                                MetricCard(
                                    modifier = Modifier.weight(1f),
                                    label = "Avg Max",
                                    value = String.format("%.1f$degreeTxt", avgMax)
                                )
                                MetricCard(
                                    modifier = Modifier.weight(1f),
                                    label = "Avg Min",
                                    value = String.format("%.1f$degreeTxt", avgMin)
                                )
                            }
                            Spacer(modifier = Modifier.height(12.dp))
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(16.dp)
                            ) {
                                MetricCard(
                                    modifier = Modifier.weight(1f),
                                    label = "Highest UV",
                                    value = maxUvIndex?.let { "${String.format("%.0f", it.uvIndex)} • ${it.time}" } ?: "-"
                                )
                                MetricCard(
                                    modifier = Modifier.weight(1f),
                                    label = "Windiest",
                                    value = maxWind?.let { "${String.format("%.0f", it.windSpeed)} km/h • ${it.time}" } ?: "-"
                                )
                            }
                        }
                    }
                }
                item { Spacer(modifier = Modifier.height(32.dp)) }
                item {
                    currentDailyWeatherItem?.let {
                        Card(modifier = Modifier.fillMaxWidth()) {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(16.dp),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Row(
                                    horizontalArrangement = Arrangement.Center,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Icon(
                                        painter = painterResource(id = R.drawable.wind_ic),
                                        contentDescription = null
                                    )
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text(
                                        text = "WIND",
                                        style = MaterialTheme.typography.bodyMedium
                                    )
                                }
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = it.windSpeed.toString() + " km/h, " + it.windDirection,
                                    style = MaterialTheme.typography.bodyMedium,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                        }
                    }
                }
                item { Spacer(modifier = Modifier.height(32.dp)) }
                item {
                    currentDailyWeatherItem?.let {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(16.dp)
                        ) {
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
                }
            }
        }
    }
}

@Composable
fun DailyWeatherInfoItem(
    modifier: Modifier = Modifier,
    weatherInfo: Daily.WeatherInfo,
    backgroundColor: Color,
    onClick: () -> Unit
) {
    Card(
        onClick = onClick,
        modifier = modifier.padding(8.dp),
        colors = CardDefaults.cardColors(
            containerColor = backgroundColor
        ),
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = "${weatherInfo.temperatureMax} $degreeTxt",
                style = MaterialTheme.typography.bodySmall
            )
            Spacer(modifier = Modifier.height(8.dp))
            Icon(
                painter = painterResource(id = weatherInfo.weatherStatus.icon),
                contentDescription = null
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = weatherInfo.time,
                style = MaterialTheme.typography.bodySmall
            )
        }
    }
}

@Composable
private fun MetricCard(
    modifier: Modifier = Modifier,
    label: String,
    value: String
) {
    Card(modifier = modifier) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(text = label, style = MaterialTheme.typography.bodyMedium)
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = value, style = MaterialTheme.typography.headlineSmall)
        }
    }
}





























