package com.example.data.di

import com.example.data.remote.HtiApi
import com.example.data.repoimpl.StudentRepoImpl
import com.example.domain.repo.StudentRepo
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object RepoModule {

    @Provides
    @Singleton
    fun provideStudentRepo(api: HtiApi): StudentRepo {
        return StudentRepoImpl(api = api)
    }
}