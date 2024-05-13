package com.example.authdata.di

import com.example.authdata.repoimpl.LoginRepoImpl
import com.example.authdomail.repo.LoginRepo
import com.example.authdomail.usecase.LoginUseCase
import com.example.data.remote.HtiApi
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
object LoginModule {

    @Provides
    fun provideLoginRepo(api: HtiApi): LoginRepo {
        return LoginRepoImpl(api = api)
    }

    @Provides
    fun provideGetAllCoursesUseCase(repo: LoginRepo): LoginUseCase {
        return LoginUseCase(repo = repo)
    }
}