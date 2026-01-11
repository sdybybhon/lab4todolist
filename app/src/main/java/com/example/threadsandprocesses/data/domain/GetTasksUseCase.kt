package com.example.threadsandprocesses.data.domain

import com.example.threadsandprocesses.data.TasksRepository
import com.example.threadsandprocesses.data.model.TaskEntity
import com.example.threadsandprocesses.data.model.TaskState
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

interface GetTasksUseCase {
    operator fun invoke():
            Flow<List<TaskEntity>>
}

class GetTasksUseCaseImpl @Inject constructor(
    private val repository: TasksRepository,
): GetTasksUseCase{
    override fun invoke(): Flow<List<TaskEntity>> =
        repository.getTasks()
}