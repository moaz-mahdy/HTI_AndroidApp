package com.example.servicesdata.di

import com.example.data.remote.HtiApi
import com.example.servicesdata.repoimpl.GetAllCoursesRepoImpl
import com.example.servicesdomain.repo.GetAllCoursesRepo
import com.example.servicesdomain.usecase.GetAllCoursesUseCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
object ServicesModule {

    @Provides
    fun provideGetAllCoursesRepo(api: HtiApi): GetAllCoursesRepo {
        return GetAllCoursesRepoImpl(api = api)
    }

    @Provides
    fun provideGetAllCoursesUseCase(repo: GetAllCoursesRepo): GetAllCoursesUseCase {
        return GetAllCoursesUseCase(repo = repo)
    }
}