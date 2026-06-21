package com.sporty.openweather.feature.search.data

import com.slack.eithernet.ApiResult
import com.slack.eithernet.ApiResult.Failure
import com.sporty.openweather.core.common.dispatchers.IoDispatcher
import com.sporty.openweather.core.network.ApiErrorBody
import com.sporty.openweather.feature.search.data.api.GeocodingApi
import com.sporty.openweather.feature.search.data.mapper.toDomain
import com.sporty.openweather.feature.search.domain.model.Place
import com.sporty.openweather.feature.search.domain.model.SearchError
import com.sporty.openweather.feature.search.domain.model.SearchException
import com.sporty.openweather.feature.search.domain.repository.LocationSearchRepository
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.withContext
import javax.inject.Inject

class LocationSearchRepositoryImpl @Inject constructor(
    private val api: GeocodingApi,
    @IoDispatcher private val ioDispatcher: CoroutineDispatcher,
) : LocationSearchRepository {

    override suspend fun search(query: String): List<Place> = withContext(ioDispatcher) {
        when (val result = api.searchPlaces(query)) {
            is ApiResult.Success -> result.value.map { it.toDomain() }
            is Failure -> throw SearchException(result.toSearchError())
        }
    }

    private fun Failure<ApiErrorBody>.toSearchError(): SearchError = when (this) {
        is Failure.NetworkFailure -> SearchError.Network
        is Failure.HttpFailure -> if (code in 500..599) SearchError.Server
        else SearchError.Unknown(error?.message ?: "")
        is Failure.ApiFailure -> SearchError.Unknown(error?.message ?: "")
        is Failure.UnknownFailure -> SearchError.Unknown(error.message ?: "")
    }
}
