package com.example.data.di

import com.example.domain.repo.StudentRepo
import com.example.domain.usecase.StudentUseCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object UseCaseModule {

    @Provides
    @Singleton
    fun provideStudentUseCase(repo: StudentRepo): StudentUseCase {
        return StudentUseCase(repo = repo)
    }
}