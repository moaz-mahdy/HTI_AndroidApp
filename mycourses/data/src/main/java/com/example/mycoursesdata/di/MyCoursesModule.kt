package com.example.mycoursesdata.di

import com.example.data.remote.HtiApi
import com.example.mycoursesdata.repoimpl.CoursesInTermRepoImpl
import com.example.mycoursesdomain.repo.CoursesInTermRepo
import com.example.mycoursesdomain.usecase.CoursesInTermUseCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
class MyCoursesModule {

    @Provides
    fun provideGetCoursesInTermRepo(api: HtiApi): CoursesInTermRepo {
        return CoursesInTermRepoImpl(api = api)
    }

    @Provides
    fun provideGetAllCoursesUseCase(repo: CoursesInTermRepo): CoursesInTermUseCase {
        return CoursesInTermUseCase(repo = repo)
    }
}