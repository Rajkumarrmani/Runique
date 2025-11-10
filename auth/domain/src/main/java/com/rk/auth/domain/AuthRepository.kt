package com.rk.auth.domain

import com.rk.core.domain.util.DataError
import com.rk.core.domain.util.EmptyResult

interface AuthRepository {
    suspend fun register(email: String, password: String) : EmptyResult<DataError.Network>
}