package com.sporty.openweather.feature.search.domain.model

sealed interface SearchError {
    data object Network : SearchError
    data object Server : SearchError
    data class Unknown(val message: String) : SearchError
}


class SearchException(val error: SearchError) : Exception()