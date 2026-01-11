package com.example.threadsandprocesses.data.domain

import com.example.threadsandprocesses.data.TasksRepository
import com.example.threadsandprocesses.data.model.TaskEntity
import javax.inject.Inject

interface CreateTaskUseCase {
    suspend operator fun invoke(task: TaskEntity)


}
class CreateTaskUseCaseImpl @Inject constructor(
    private val repository: TasksRepository,
): CreateTaskUseCase{
    override suspend fun invoke(task: TaskEntity) {
        repository.createTask(task)
    }
}