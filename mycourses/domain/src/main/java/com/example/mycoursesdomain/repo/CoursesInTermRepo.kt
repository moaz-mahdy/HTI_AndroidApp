package com.example.mycoursesdomain.repo

import com.example.domain.utils.ResponseState
import com.example.mycoursesdomain.model.CoursesInTermResponseItem
import kotlinx.coroutines.flow.Flow

interface CoursesInTermRepo {

    suspend fun getCoursesInTerm(studentId: Int): Flow<ResponseState<List<CoursesInTermResponseItem>>>
}