package com.example.servicesdomain.usecase

import com.example.servicesdomain.repo.GetAllCoursesRepo

class GetAllCoursesUseCase(
    private val repo: GetAllCoursesRepo
) {

    suspend operator fun invoke() = repo.getAllCourses()
}