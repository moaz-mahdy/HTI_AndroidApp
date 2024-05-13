package com.example.data.repoimpl

import com.example.data.remote.HtiApi
import com.example.domain.models.StudentResponse
import com.example.domain.repo.StudentRepo
import com.example.domain.utils.ResponseState
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlin.Exception

class StudentRepoImpl(
    private val api: HtiApi
) : StudentRepo {
    override suspend fun getStudent(studentId: Int): Flow<ResponseState<StudentResponse>> {
        return flow {
            emit(ResponseState.Loading)
            try {
                val response = api.getStudent(studentId)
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