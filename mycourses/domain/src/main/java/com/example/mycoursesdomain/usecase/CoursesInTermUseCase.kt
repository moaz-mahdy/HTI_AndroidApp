package com.example.mycoursesdomain.usecase

import com.example.mycoursesdomain.repo.CoursesInTermRepo

class CoursesInTermUseCase(
    private val repo: CoursesInTermRepo
) {

    suspend operator fun invoke(studentId: Int) = repo.getCoursesInTerm(studentId = studentId)
}