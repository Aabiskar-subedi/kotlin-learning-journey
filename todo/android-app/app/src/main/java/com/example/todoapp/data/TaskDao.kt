package com.example.todoapp.data

import androidx.lifecycle.LiveData
import androidx.room.*

/**
 * Data Access Object (DAO) for Task entity
 * Defines database operations for tasks
 */
@Dao
interface TaskDao {
    
    @Query("SELECT * FROM tasks ORDER BY createdAt DESC")
    fun getAllTasks(): LiveData<List<Task>>
    
    @Query("SELECT * FROM tasks WHERE isDone = 0 ORDER BY createdAt DESC")
    fun getPendingTasks(): LiveData<List<Task>>
    
    @Query("SELECT * FROM tasks WHERE isDone = 1 ORDER BY updatedAt DESC")
    fun getCompletedTasks(): LiveData<List<Task>>
    
    @Query("SELECT * FROM tasks WHERE category = :category ORDER BY createdAt DESC")
    fun getTasksByCategory(category: String): LiveData<List<Task>>
    
    @Query("SELECT * FROM tasks WHERE priority = :priority ORDER BY createdAt DESC")
    fun getTasksByPriority(priority: Priority): LiveData<List<Task>>
    
    @Query("SELECT * FROM tasks WHERE title LIKE '%' || :query || '%' OR description LIKE '%' || :query || '%' ORDER BY createdAt DESC")
    fun searchTasks(query: String): LiveData<List<Task>>
    
    @Query("SELECT COUNT(*) FROM tasks WHERE isDone = 0")
    fun getPendingTaskCount(): LiveData<Int>
    
    @Query("SELECT COUNT(*) FROM tasks WHERE isDone = 1")
    fun getCompletedTaskCount(): LiveData<Int>
    
    @Query("SELECT COUNT(*) FROM tasks WHERE dueDate < :currentDate AND isDone = 0")
    fun getOverdueTaskCount(currentDate: java.util.Date): LiveData<Int>
    
    @Insert
    suspend fun insertTask(task: Task): Long
    
    @Update
    suspend fun updateTask(task: Task)
    
    @Delete
    suspend fun deleteTask(task: Task)
    
    @Query("DELETE FROM tasks WHERE isDone = 1")
    suspend fun deleteCompletedTasks()
    
    @Query("DELETE FROM tasks")
    suspend fun deleteAllTasks()
} 