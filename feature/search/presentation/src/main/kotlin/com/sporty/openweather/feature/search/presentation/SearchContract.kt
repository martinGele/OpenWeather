package com.sporty.openweather.feature.search.presentation

import androidx.annotation.StringRes
import com.sporty.openweather.feature.search.domain.model.Place

data class SearchState(
    val isLoading: Boolean = false,
    val results: List<Place> = emptyList(),
    @StringRes val error: Int? = null,
)

sealed interface SearchIntent {
    data class QueryChanged(val query: String) : SearchIntent
}
