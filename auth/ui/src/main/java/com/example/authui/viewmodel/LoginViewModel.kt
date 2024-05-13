package com.example.authui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.authdomail.model.LoginResponse
import com.example.authdomail.usecase.LoginUseCase
import com.example.domain.utils.ResponseState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LoginViewModel @Inject constructor(
    private val useCase: LoginUseCase
): ViewModel() {

    private val loginFlow = MutableStateFlow<ResponseState<LoginResponse>?>(ResponseState.Loading)

    val login: StateFlow<ResponseState<LoginResponse>?> =
        loginFlow.asStateFlow()

    fun login(email: String, password: String) {
        viewModelScope.launch {
            try {
                // Collect the Flow<ResponseState<LoginResponse>>
                useCase.invoke(email, password).collect { responseState ->
                    // Update the loginFlow based on the response state
                    when (responseState) {
                        is ResponseState.Success -> loginFlow.value =
                            ResponseState.Success(responseState.data)

                        is ResponseState.Failed -> {
                            loginFlow.value = ResponseState.Failed(responseState.e)
                        }
                        // Handle loading state if needed
                        is ResponseState.Loading -> {
                            loginFlow.value = ResponseState.Loading
                        }
                    }
                }
            } catch (e: Exception) {
                loginFlow.value = ResponseState.Failed(e)
            }
        }
    }
}