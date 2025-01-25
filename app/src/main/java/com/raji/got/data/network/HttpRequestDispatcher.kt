package com.raji.got.data.network

import io.ktor.client.statement.HttpResponse
import io.ktor.util.network.UnresolvedAddressException
import java.net.SocketTimeoutException

suspend inline fun <reified D> safeCall(action: () -> HttpResponse): Result<D, DataError.Remote> {

    try {
        val response = action()
        return response.toResult<D>()
    } catch (e: Exception) {
        return when (e) {
            is SocketTimeoutException -> Result.NetworkError(DataError.Remote.TIME_OUT)
            is UnresolvedAddressException -> Result.NetworkError(DataError.Remote.NO_INTERNET)
            else -> Result.NetworkError(DataError.Remote.UNKNOWN)
        }
    }


}