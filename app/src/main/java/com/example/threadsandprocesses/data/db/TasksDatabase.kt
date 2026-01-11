package com.example.threadsandprocesses.data.db

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.threadsandprocesses.data.model.TaskEntity

@Database(
    entities = [
        TaskEntity::class,
    ],
    version = 1
)
abstract class TasksDatabase: RoomDatabase() {
    abstract val tasksDAO: TasksDAO
}