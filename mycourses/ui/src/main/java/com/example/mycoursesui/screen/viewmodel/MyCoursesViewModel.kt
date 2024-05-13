package com.example.mycoursesui.screen.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.domain.utils.Constants
import com.example.domain.utils.ResponseState
import com.example.mycoursesdomain.model.CoursesInTermResponseItem
import com.example.mycoursesdomain.usecase.CoursesInTermUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MyCoursesViewModel @Inject constructor(
    private val useCase: CoursesInTermUseCase
) : ViewModel() {
    private val _state = MutableStateFlow<CoursesState>(CoursesState())
    val courses: StateFlow<CoursesState>
        get() = _state

    init {
        getAllCourses(Constants.userId!!)
    }

//    private val coursesListFlow = MutableStateFlow<ResponseState<List<CoursesResponse>>?>(ResponseState.Loading)
//
//    val coursesList: StateFlow<ResponseState<List<CoursesResponse>>?> =
//        coursesListFlow.asStateFlow()

    fun getAllCourses(studentId: Int) {
        viewModelScope.launch {
            useCase.invoke(studentId).onEach { result ->
                when (result) {
                    is ResponseState.Success -> {
                        _state.value = CoursesState(courses = result.data)
                    }

                    is ResponseState.Failed -> {
                        _state.value =
                            CoursesState(error = result.e.message ?: "An unexpected error occurred")
                    }

                    ResponseState.Loading -> {
                        _state.value = CoursesState(isLoading = true)
                    }
                }
            }.launchIn(viewModelScope)
        }
    }
}

data class CoursesState(
    val isLoading: Boolean = false,
    val courses: List<CoursesInTermResponseItem>? = null,
    val error: String = ""
)