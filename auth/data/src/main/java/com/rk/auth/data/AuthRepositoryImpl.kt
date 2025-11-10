package com.rk.auth.data

import com.rk.auth.data.di.RegisterRequest
import com.rk.auth.domain.AuthRepository
import com.rk.core.data.networking.post
import com.rk.core.domain.util.DataError
import com.rk.core.domain.util.EmptyResult
import io.ktor.client.HttpClient

class AuthRepositoryImpl(
    private val httpClient: HttpClient,
) : AuthRepository {
    override suspend fun register(
        email: String,
        password: String,
    ): EmptyResult<DataError.Network> {
        return httpClient.post<RegisterRequest, Unit>(
            route = "/register",
            body = RegisterRequest(email, password)
        )
    }

}