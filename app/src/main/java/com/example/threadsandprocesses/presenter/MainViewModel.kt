package com.example.threadsandprocesses.presenter

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.threadsandprocesses.data.domain.GetTasksUseCase
import com.example.threadsandprocesses.data.domain.UpdateTaskStateUseCase
import com.example.threadsandprocesses.data.model.TaskEntity
import com.example.threadsandprocesses.data.model.TaskState
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Inject

class MainViewModel @Inject constructor(
    private val getTasksUseCase: GetTasksUseCase,
    private val updateTaskStateUseCase: UpdateTaskStateUseCase
) : ViewModel() {

    private val _tasks = MutableLiveData<List<TaskEntity>>()
    val tasks : LiveData<List<TaskEntity>>
        get() = _tasks

    init{
        viewModelScope.launch {
            getTasksUseCase().collect {
                _tasks.postValue(it)
            }
        }

    }
    fun changeTaskState(task: TaskEntity, taskState: TaskState){
        viewModelScope.launch {
            updateTaskStateUseCase(
                task = task,
                taskState = taskState
            )
        }
    }
}
