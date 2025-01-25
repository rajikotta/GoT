package com.raji.got.data.network

import com.raji.got.R
import com.raji.got.presentation.UiText
import io.ktor.client.call.body
import io.ktor.client.statement.HttpResponse


sealed interface Result<out D, out E : Error> {

    data class Success<out D>(val data: D) : Result<D, Nothing>
    data class NetworkError<out E : Error>(val error: E) :
        Result<Nothing, E>
}

inline fun <T, E : Error, R> Result<T, E>.map(map: (T) -> R): Result<R, E> {
    return when (this) {
        is Result.NetworkError -> Result.NetworkError(error)
        is Result.Success -> Result.Success(map(data))
    }
}


inline fun <T, E : Error> Result<T, E>.onSuccess(action: (T) -> Unit): Result<T, E> {
    return when (this) {
        is Result.NetworkError -> this
        is Result.Success -> {
            action(data)
            this
        }
    }
}

inline fun <T, E : Error> Result<T, E>.onError(action: (E) -> Unit): Result<T, E> {
    return when (this) {
        is Result.NetworkError -> {
            action(error)
            this
        }

        is Result.Success -> this
    }
}

suspend inline fun <reified D> HttpResponse.toResult(): Result<D, DataError.Remote> {
    return when (this.status.value) {
        in 200..299 -> Result.Success(this.body<D>())

        else -> Result.NetworkError(DataError.Remote.TOO_MANY_REQUEST)
    }

}

interface Error

sealed interface DataError : Error {

    enum class Remote : DataError {
        TIME_OUT, SERVER, TOO_MANY_REQUEST, SERIALIZATION_ERROR, NO_INTERNET, UNKNOWN
    }

    enum class Local : DataError {
        DISK_FULL, UNKNOWN
    }
}


fun DataError.toUIText(): UiText {

    val stringRes = when (this) {
        DataError.Local.DISK_FULL -> R.string.error_disk_full
        DataError.Local.UNKNOWN -> R.string.error_unknown
        DataError.Remote.TIME_OUT -> R.string.error_request_timeout
        DataError.Remote.TOO_MANY_REQUEST -> R.string.error_too_many_requests
        DataError.Remote.NO_INTERNET -> R.string.error_no_internet
        DataError.Remote.SERVER -> R.string.error_unknown
        DataError.Remote.SERIALIZATION_ERROR -> R.string.error_serialization
        DataError.Remote.UNKNOWN -> R.string.error_unknown
    }
    return UiText.StringResourceId(stringRes)
}
