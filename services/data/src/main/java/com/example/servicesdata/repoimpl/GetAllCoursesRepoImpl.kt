package com.example.servicesdata.repoimpl

import android.util.Log
import com.example.data.remote.HtiApi
import com.example.domain.utils.ResponseState
import com.example.servicesdomain.model.CoursesResponse
import com.example.servicesdomain.model.CoursesResponseItem
import com.example.servicesdomain.repo.GetAllCoursesRepo
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class GetAllCoursesRepoImpl(
    private val api: HtiApi
) : GetAllCoursesRepo {
    override suspend fun getAllCourses(): Flow<ResponseState<List<CoursesResponseItem>>> {
        return flow {
            emit(ResponseState.Loading)
            try {
                val response = api.getAllCourses()
                if (response.isSuccessful) {
                    response.body()?.let {
                        val coursesResponse = response.body()
                        val result = coursesResponse.orEmpty().filterNotNull()
                        emit(ResponseState.Success(result))
                        Log.e("A7A3", it.toString())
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