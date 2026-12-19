package com.example.todoapp.data

import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.TypeConverters
import com.example.todoapp.data.converters.DateConverter
import com.example.todoapp.data.converters.PriorityConverter
import java.util.Date

/**
 * Data class representing a task in the to-do list application.
 * This class is used with Room database for persistence.
 */
@Entity(tableName = "tasks")
@TypeConverters(DateConverter::class, PriorityConverter::class)
data class Task(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val title: String,
    var isDone: Boolean = false,
    val category: String = "General",
    val dueDate: Date? = null,
    val priority: Priority = Priority.MEDIUM,
    val description: String = "",
    val createdAt: Date = Date(),
    val updatedAt: Date = Date()
)

/**
 * Enum representing task priority levels
 */
enum class Priority {
    LOW, MEDIUM, HIGH, URGENT
} 