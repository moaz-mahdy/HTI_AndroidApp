package com.example.authdata.repoimpl

import com.example.authdomail.model.LoginRequest
import com.example.authdomail.model.LoginResponse
import com.example.authdomail.repo.LoginRepo
import com.example.data.remote.HtiApi
import com.example.domain.utils.ResponseState
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class LoginRepoImpl(
    private val api: HtiApi
) : LoginRepo {
    override suspend fun login(
        email: String,
        password: String
    ): Flow<ResponseState<LoginResponse>> {
        return flow {
            emit(ResponseState.Loading)
            try {
                val response = api.login(LoginRequest(
                    email = email,
                    password = password
                ))
                if (response.isSuccessful) {
                    response.body()?.let {
                        emit(ResponseState.Success(it))
                    }
                } else {
                    emit(ResponseState.Failed(Exception(response.message())))
                }
            } catch (e: Exception) {
                emit(ResponseState.Failed(e))
            }
        }
    }
}
