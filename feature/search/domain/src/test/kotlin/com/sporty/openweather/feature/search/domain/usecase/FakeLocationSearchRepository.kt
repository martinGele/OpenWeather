package com.sporty.openweather.feature.search.domain.usecase

import com.sporty.openweather.feature.search.domain.model.Place
import com.sporty.openweather.feature.search.domain.repository.LocationSearchRepository

class FakeLocationSearchRepository(
    private val result: List<Place> = emptyList()
) : LocationSearchRepository {
    var lastQuery: String? = null
        private set

    override suspend fun search(query: String): List<Place> {
        lastQuery = query
        return result
    }
}