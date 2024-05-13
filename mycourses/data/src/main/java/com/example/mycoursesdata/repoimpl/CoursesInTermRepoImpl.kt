package com.example.mycoursesdata.repoimpl

import android.util.Log
import com.example.data.remote.HtiApi
import com.example.domain.utils.ResponseState
import com.example.mycoursesdomain.model.CoursesInTermResponseItem
import com.example.mycoursesdomain.repo.CoursesInTermRepo
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class CoursesInTermRepoImpl(
    private val api: HtiApi
) : CoursesInTermRepo {
    override suspend fun getCoursesInTerm(studentId: Int): Flow<ResponseState<List<CoursesInTermResponseItem>>> {
        return flow {
            emit(ResponseState.Loading)
            try {
                val response = api.getCoursesInTerm(studentId)
                if (response.isSuccessful) {
                    response.body()?.let {
                        val coursesResponse = response.body()
                        val result = coursesResponse.orEmpty()
                        emit(ResponseState.Success(result))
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