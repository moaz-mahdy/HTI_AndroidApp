package com.example.domain.repo

import com.example.domain.models.StudentResponse
import com.example.domain.utils.ResponseState
import kotlinx.coroutines.flow.Flow

interface StudentRepo {

    suspend fun getStudent(studentId: Int): Flow<ResponseState<StudentResponse>>
}