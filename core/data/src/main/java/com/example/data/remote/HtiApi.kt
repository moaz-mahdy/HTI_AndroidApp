package com.example.data.remote

import com.example.authdomail.model.LoginRequest
import com.example.authdomail.model.LoginResponse
import com.example.domain.models.StudentResponse
import com.example.mycoursesdomain.model.CoursesInTermResponseItem
import com.example.servicesdomain.model.CoursesResponseItem
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path

interface HtiApi {

    @GET("Student/{studentId}")
    suspend fun getStudent(
        @Path("studentId") studentId: Int
    ): Response<StudentResponse>


    @GET("Courses")
    suspend fun getAllCourses(): Response<List<CoursesResponseItem>>

    @GET("StudentCourses/MyCoursesinThisTerm/{studentId}")
    suspend fun getCoursesInTerm(
        @Path("studentId") studentId: Int
    ): Response<List<CoursesInTermResponseItem>>

    @POST("Account/Login")
    suspend fun login(
        @Body request: LoginRequest
    ): Response<LoginResponse>
}