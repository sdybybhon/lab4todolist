package com.example.threadsandprocesses.di

import android.app.Application
import android.content.Context
import androidx.room.Room
import com.example.threadsandprocesses.data.TasksRepository
import com.example.threadsandprocesses.data.TasksRepositoryImpl
import com.example.threadsandprocesses.data.db.TasksDAO
import com.example.threadsandprocesses.data.db.TasksDatabase
import com.example.threadsandprocesses.data.domain.CreateTaskUseCase
import com.example.threadsandprocesses.data.domain.CreateTaskUseCaseImpl
import com.example.threadsandprocesses.data.domain.GetTasksUseCase
import com.example.threadsandprocesses.data.domain.GetTasksUseCaseImpl
import com.example.threadsandprocesses.data.domain.UpdateTaskStateUseCase
import com.example.threadsandprocesses.data.domain.UpdateTaskStateUseCaseImpl
import dagger.Binds
import dagger.Module
import dagger.Provides
import javax.inject.Singleton

@Module
interface AppBindsModule {
    @Binds
    @Singleton
    fun bindTasksRepository(impl: TasksRepositoryImpl): TasksRepository

    @Binds
    @Singleton
    fun bindGetTasksUseCase(impl: GetTasksUseCaseImpl): GetTasksUseCase

    @Binds
    @Singleton
    fun bindUpdateTasksStateUseCase(impl: UpdateTaskStateUseCaseImpl): UpdateTaskStateUseCase

    @Binds
    @Singleton
    fun bindCreateTaskUseCase(impl: CreateTaskUseCaseImpl): CreateTaskUseCase

    companion object{

        @Provides
        fun provideContext(
            app: Application
        ): Context =
            app.applicationContext

        @Provides
        @Singleton
        fun provideDb(
            context: Context,
            ): TasksDatabase =
            Room.databaseBuilder(
                context,
                TasksDatabase::class.java,
                "tasks.db"
            ).build()

        @Provides
        @Singleton
        fun provideDao(
            db: TasksDatabase
        ): TasksDAO =
            db.tasksDAO
    }

}