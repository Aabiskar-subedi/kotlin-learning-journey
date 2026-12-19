package com.example.todoapp.data.converters

import androidx.room.TypeConverter
import com.example.todoapp.data.Priority

/**
 * Type converter for Room database to handle Priority enum values
 */
class PriorityConverter {
    
    @TypeConverter
    fun fromPriority(priority: Priority): String {
        return priority.name
    }
    
    @TypeConverter
    fun toPriority(priority: String): Priority {
        return try {
            Priority.valueOf(priority)
        } catch (e: IllegalArgumentException) {
            Priority.MEDIUM
        }
    }
} 