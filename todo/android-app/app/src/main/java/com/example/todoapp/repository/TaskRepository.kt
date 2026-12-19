package com.example.todoapp.repository

import androidx.lifecycle.LiveData
import com.example.todoapp.data.Task
import com.example.todoapp.data.TaskDao
import com.example.todoapp.data.Priority
import java.util.Date

/**
 * Repository class that abstracts access to task data sources
 */
class TaskRepository(private val taskDao: TaskDao) {
    
    // LiveData queries
    val allTasks: LiveData<List<Task>> = taskDao.getAllTasks()
    val pendingTasks: LiveData<List<Task>> = taskDao.getPendingTasks()
    val completedTasks: LiveData<List<Task>> = taskDao.getCompletedTasks()
    val pendingTaskCount: LiveData<Int> = taskDao.getPendingTaskCount()
    val completedTaskCount: LiveData<Int> = taskDao.getCompletedTaskCount()
    
    // Suspend functions for database operations
    suspend fun insertTask(task: Task): Long {
        return taskDao.insertTask(task)
    }
    
    suspend fun updateTask(task: Task) {
        taskDao.updateTask(task)
    }
    
    suspend fun deleteTask(task: Task) {
        taskDao.deleteTask(task)
    }
    
    suspend fun deleteCompletedTasks() {
        taskDao.deleteCompletedTasks()
    }
    
    suspend fun deleteAllTasks() {
        taskDao.deleteAllTasks()
    }
    
    // Query functions
    fun getTasksByCategory(category: String): LiveData<List<Task>> {
        return taskDao.getTasksByCategory(category)
    }
    
    fun getTasksByPriority(priority: Priority): LiveData<List<Task>> {
        return taskDao.getTasksByPriority(priority)
    }
    
    fun searchTasks(query: String): LiveData<List<Task>> {
        return taskDao.searchTasks(query)
    }
    
    fun getOverdueTaskCount(): LiveData<Int> {
        return taskDao.getOverdueTaskCount(Date())
    }
    
    // Helper functions
    suspend fun markTaskAsDone(task: Task) {
        val updatedTask = task.copy(
            isDone = true,
            updatedAt = Date()
        )
        updateTask(updatedTask)
    }
    
    suspend fun markTaskAsPending(task: Task) {
        val updatedTask = task.copy(
            isDone = false,
            updatedAt = Date()
        )
        updateTask(updatedTask)
    }
    
    suspend fun toggleTaskStatus(task: Task) {
        val updatedTask = task.copy(
            isDone = !task.isDone,
            updatedAt = Date()
        )
        updateTask(updatedTask)
    }
} 