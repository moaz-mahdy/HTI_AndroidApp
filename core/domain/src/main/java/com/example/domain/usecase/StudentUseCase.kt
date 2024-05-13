package com.example.domain.usecase

import com.example.domain.repo.StudentRepo

class StudentUseCase(
    private val repo: StudentRepo
) {

    suspend operator fun invoke(studentId: Int) = repo.getStudent(studentId = studentId)
}