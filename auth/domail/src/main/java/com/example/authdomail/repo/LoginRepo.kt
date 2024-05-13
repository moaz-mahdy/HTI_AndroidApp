package com.example.authdomail.repo

import com.example.authdomail.model.LoginResponse
import com.example.domain.utils.ResponseState
import kotlinx.coroutines.flow.Flow

interface LoginRepo {

    suspend fun login(email: String, password: String): Flow<ResponseState<LoginResponse>>
}