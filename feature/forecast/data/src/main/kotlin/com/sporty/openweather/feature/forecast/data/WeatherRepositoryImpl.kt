package com.sporty.openweather.feature.forecast.data

import com.slack.eithernet.ApiResult
import com.slack.eithernet.ApiResult.Failure
import com.sporty.openweather.core.common.dispatchers.IoDispatcher
import com.sporty.openweather.core.network.describe
import com.sporty.openweather.feature.forecast.data.api.WeatherApi
import com.sporty.openweather.feature.forecast.data.mapper.toDomain
import com.sporty.openweather.feature.forecast.domain.model.Coordinates
import com.sporty.openweather.feature.forecast.domain.model.Weather
import com.sporty.openweather.feature.forecast.domain.repository.WeatherRepository
import javax.inject.Inject
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn

class WeatherRepositoryImpl @Inject constructor(
    private val api: WeatherApi,
    @IoDispatcher private val ioDispatcher: CoroutineDispatcher,
) : WeatherRepository {

    override fun forecastCurrentDay(coordinates: Coordinates): Flow<Weather> = flow {
        when (val result = api.getWeather(coordinates.latitude, coordinates.longitude)) {
            is ApiResult.Success -> emit(result.value.toDomain())
            is Failure -> throw Exception(result.describe())
        }
    }.flowOn(ioDispatcher)

    override fun forecastNextDays(coordinates: Coordinates): Flow<List<Weather>> = flow {
        when (val result = api.getDailyForecast(coordinates.latitude, coordinates.longitude)) {
            is ApiResult.Success -> emit(result.value.toDomain())
            is Failure -> throw Exception(result.describe())
        }
    }.flowOn(ioDispatcher)
}
