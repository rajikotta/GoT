package com.raji.got.data

import com.raji.got.data.network.DataError
import com.raji.got.data.network.Result
import com.raji.got.data.network.safeCall
import io.ktor.client.HttpClient
import io.ktor.client.request.get

const val BASE_URL = "https://thronesapi.com/"

class GotRemoteDataSource(private val httpClient: HttpClient) {

    suspend fun getCharacterList(): Result<List<GotCharacter>, DataError> {
        return safeCall<List<GotCharacter>> {
            httpClient.get("${BASE_URL}api/v2/Characters")
        }
    }
}

