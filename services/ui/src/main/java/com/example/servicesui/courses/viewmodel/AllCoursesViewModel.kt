package com.example.servicesui.courses.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.domain.utils.ResponseState
import com.example.servicesdomain.model.CoursesResponse
import com.example.servicesdomain.model.CoursesResponseItem
import com.example.servicesdomain.usecase.GetAllCoursesUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.launch
import retrofit2.Response
import javax.inject.Inject

@HiltViewModel
class AllCoursesViewModel @Inject constructor(
    private val useCase: GetAllCoursesUseCase
) : ViewModel() {


    private val _state = MutableStateFlow<CoursesState>(CoursesState())
    val courses: StateFlow<CoursesState>
        get() = _state

    init {
        getAllCourses()
    }

//    private val coursesListFlow = MutableStateFlow<ResponseState<List<CoursesResponse>>?>(ResponseState.Loading)
//
//    val coursesList: StateFlow<ResponseState<List<CoursesResponse>>?> =
//        coursesListFlow.asStateFlow()

    fun getAllCourses() {
        viewModelScope.launch {
            useCase.invoke().onEach { result ->
                when (result) {
                    is ResponseState.Success -> {
                        _state.value = CoursesState(courses = result.data)
                        Log.e("A7A", result.data.toString())
                    }

                    is ResponseState.Failed -> {
                        _state.value =
                            CoursesState(error = result.e.message ?: "An unexpected error occurred")
                        Log.e("A7A1", result.e.message.toString())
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
    val courses: List<CoursesResponseItem>? = null,
    val error: String = ""
)