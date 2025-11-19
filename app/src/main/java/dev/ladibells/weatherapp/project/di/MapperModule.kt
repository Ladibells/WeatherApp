package dev.ladibells.weatherapp.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import dev.ladibells.weatherapp.data.mapper_impl.ApiDailyMapper
import dev.ladibells.weatherapp.data.mapper_impl.ApiHourlyMapper
import dev.ladibells.weatherapp.data.mapper_impl.ApiWeatherMapper
import dev.ladibells.weatherapp.data.mapper_impl.CurrentWeatherMapper
import dev.ladibells.weatherapp.data.mappers.ApiMapper
import dev.ladibells.weatherapp.data.remote.models.ApiCurrentWeather
import dev.ladibells.weatherapp.data.remote.models.ApiDailyWeather
import dev.ladibells.weatherapp.data.remote.models.ApiHourlyWeather
import dev.ladibells.weatherapp.data.remote.models.ApiWeather
import dev.ladibells.weatherapp.domain.models.CurrentWeather
import dev.ladibells.weatherapp.domain.models.Daily
import dev.ladibells.weatherapp.domain.models.Hourly
import dev.ladibells.weatherapp.domain.models.Weather
import javax.inject.Qualifier

@Module
@InstallIn(SingletonComponent::class)
object MapperModule {

    @ApiDailyMapperAnnotation
    @Provides
    fun provideDailyApiMapper(): ApiMapper<Daily, ApiDailyWeather> {
        return ApiDailyMapper()
    }

    @ApiCurrentWeatherMapperAnnotation
    @Provides
    fun provideCurrentWeatherMapper(): ApiMapper<CurrentWeather, ApiCurrentWeather> {
        return CurrentWeatherMapper()
    }

    @ApiHourlyWeatherMapperAnnotation
    @Provides
    fun provideHourlyMapper(): ApiMapper<Hourly, ApiHourlyWeather> {
        return ApiHourlyMapper()
    }

    @ApiWeatherMapperAnnotation
    @Provides
    fun provideApiWeatherMapper(
        @ApiDailyMapperAnnotation apiDailyMapper: ApiMapper<Daily, ApiDailyWeather>,
        @ApiHourlyWeatherMapperAnnotation apiHourlyMapper: ApiMapper<Hourly, ApiHourlyWeather>,
        @ApiCurrentWeatherMapperAnnotation apiCurrentWeatherMapper: ApiMapper<CurrentWeather, ApiCurrentWeather>,
    ): ApiMapper<Weather, ApiWeather> {
        return ApiWeatherMapper(
            apiDailyMapper = apiDailyMapper,
            apiHourlyMapper = apiHourlyMapper,
            apiCurrentWeatherMapper = apiCurrentWeatherMapper
        )
    }
}

@Qualifier
@Retention(AnnotationRetention.BINARY)
annotation class ApiHourlyWeatherMapperAnnotation

@Qualifier
@Retention(AnnotationRetention.BINARY)
annotation class ApiDailyMapperAnnotation

@Qualifier
@Retention(AnnotationRetention.BINARY)
annotation class ApiCurrentWeatherMapperAnnotation

@Qualifier
@Retention(AnnotationRetention.BINARY)
annotation class ApiWeatherMapperAnnotation