package com.example.coreui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.domain.models.StudentResponse
import com.example.domain.usecase.StudentUseCase
import com.example.domain.utils.ResponseState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class StudentViewModel @Inject constructor(
    private val useCase: StudentUseCase
) : ViewModel() {

    private val studentFlow = MutableStateFlow<ResponseState<StudentResponse>?>(ResponseState.Loading)

    val student: StateFlow<ResponseState<StudentResponse>?> =
        studentFlow.asStateFlow()

    fun getStudent(studentId: Int) {
        viewModelScope.launch {
            try {
                // Collect the Flow<ResponseState<StudentResponse>>
                useCase.invoke(studentId).collect { responseState ->
                    // Update the studentFlow based on the response state
                    when (responseState) {
                        is ResponseState.Success -> studentFlow.value =
                            ResponseState.Success(responseState.data)

                        is ResponseState.Failed -> {
                            ResponseState.Failed(responseState.e)
                        }
                        // Handle loading state if needed
                        is ResponseState.Loading -> {
                            ResponseState.Loading
                        }
                    }
                }
            } catch (e: Exception) {
                ResponseState.Failed(e)
            }
        }
    }
}