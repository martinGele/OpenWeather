package com.sporty.openweather.core.network

import com.google.gson.annotations.SerializedName
import com.slack.eithernet.ApiResult
import com.slack.eithernet.ApiResult.Failure

/**
 * OpenWeather's error payload, e.g. `{ "cod": 401, "message": "Invalid API key" }`.
 * Only [message] is modelled — `cod` is inconsistently typed (number vs string) and the
 * HTTP status is already available via [Failure.HttpFailure.code].
 */
data class ApiErrorBody(
    @SerializedName("message") val message: String? = null,
)

/** A non-localized, log-friendly description of a failure. Never show this to users directly. */
fun Failure<ApiErrorBody>.describe(): String = when (this) {
    is Failure.NetworkFailure -> "Network error. Please check your connection."
    is Failure.HttpFailure -> error?.message ?: "HTTP $code"
    is Failure.ApiFailure -> error?.message ?: "API error"
    is Failure.UnknownFailure -> error.message ?: "Unexpected error"
}
