package com.example.authdomail.usecase

import com.example.authdomail.repo.LoginRepo

class LoginUseCase(
    private val repo: LoginRepo
) {

    suspend operator fun invoke(
        email: String,
        password: String
    ) = repo.login(
        email = email,
        password = password
    )
}