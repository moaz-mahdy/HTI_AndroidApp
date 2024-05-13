package com.example.servicesdomain.repo

import com.example.domain.utils.ResponseState
import com.example.servicesdomain.model.CoursesResponse
import com.example.servicesdomain.model.CoursesResponseItem
import kotlinx.coroutines.flow.Flow

interface GetAllCoursesRepo {

    suspend fun getAllCourses(): Flow<ResponseState<List<CoursesResponseItem>>>
}