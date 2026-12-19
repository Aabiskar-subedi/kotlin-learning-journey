package com.example.todoapp.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.viewModelScope
import com.example.todoapp.data.Task
import com.example.todoapp.data.TaskDatabase
import com.example.todoapp.data.Priority
import com.example.todoapp.repository.TaskRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import java.util.Date

/**
 * ViewModel for managing task data and UI state
 */
class TaskViewModel(application: Application) : AndroidViewModel(application) {
    
    private val repository: TaskRepository
    val allTasks: LiveData<List<Task>>
    val pendingTasks: LiveData<List<Task>>
    val completedTasks: LiveData<List<Task>>
    val pendingTaskCount: LiveData<Int>
    val completedTaskCount: LiveData<Int>
    val overdueTaskCount: LiveData<Int>
    
    init {
        val taskDao = TaskDatabase.getDatabase(application).taskDao()
        repository = TaskRepository(taskDao)
        allTasks = repository.allTasks
        pendingTasks = repository.pendingTasks
        completedTasks = repository.completedTasks
        pendingTaskCount = repository.pendingTaskCount
        completedTaskCount = repository.completedTaskCount
        overdueTaskCount = repository.getOverdueTaskCount()
    }
    
    /**
     * Add a new task
     */
    fun addTask(
        title: String,
        category: String = "General",
        dueDate: Date? = null,
        priority: Priority = Priority.MEDIUM,
        description: String = ""
    ) {
        if (title.isNotBlank()) {
            val task = Task(
                title = title.trim(),
                category = category.trim(),
                dueDate = dueDate,
                priority = priority,
                description = description.trim()
            )
            viewModelScope.launch(Dispatchers.IO) {
                repository.insertTask(task)
            }
        }
    }
    
    /**
     * Update an existing task
     */
    fun updateTask(task: Task) {
        val updatedTask = task.copy(updatedAt = Date())
        viewModelScope.launch(Dispatchers.IO) {
            repository.updateTask(updatedTask)
        }
    }
    
    /**
     * Delete a task
     */
    fun deleteTask(task: Task) {
        viewModelScope.launch(Dispatchers.IO) {
            repository.deleteTask(task)
        }
    }
    
    /**
     * Toggle task completion status
     */
    fun toggleTaskStatus(task: Task) {
        viewModelScope.launch(Dispatchers.IO) {
            repository.toggleTaskStatus(task)
        }
    }
    
    /**
     * Mark task as done
     */
    fun markTaskAsDone(task: Task) {
        viewModelScope.launch(Dispatchers.IO) {
            repository.markTaskAsDone(task)
        }
    }
    
    /**
     * Mark task as pending
     */
    fun markTaskAsPending(task: Task) {
        viewModelScope.launch(Dispatchers.IO) {
            repository.markTaskAsPending(task)
        }
    }
    
    /**
     * Delete all completed tasks
     */
    fun deleteCompletedTasks() {
        viewModelScope.launch(Dispatchers.IO) {
            repository.deleteCompletedTasks()
        }
    }
    
    /**
     * Delete all tasks
     */
    fun deleteAllTasks() {
        viewModelScope.launch(Dispatchers.IO) {
            repository.deleteAllTasks()
        }
    }
    
    /**
     * Get tasks by category
     */
    fun getTasksByCategory(category: String): LiveData<List<Task>> {
        return repository.getTasksByCategory(category)
    }
    
    /**
     * Get tasks by priority
     */
    fun getTasksByPriority(priority: Priority): LiveData<List<Task>> {
        return repository.getTasksByPriority(priority)
    }
    
    /**
     * Search tasks
     */
    fun searchTasks(query: String): LiveData<List<Task>> {
        return repository.searchTasks(query)
    }
    
    /**
     * Get task statistics
     */
    fun getTaskStatistics(): TaskStatistics {
        val total = allTasks.value?.size ?: 0
        val completed = completedTasks.value?.size ?: 0
        val pending = pendingTasks.value?.size ?: 0
        val overdue = overdueTaskCount.value ?: 0
        
        val completionRate = if (total > 0) (completed * 100.0 / total).toInt() else 0
        
        return TaskStatistics(
            total = total,
            completed = completed,
            pending = pending,
            overdue = overdue,
            completionRate = completionRate
        )
    }
}

/**
 * Data class for task statistics
 */
data class TaskStatistics(
    val total: Int,
    val completed: Int,
    val pending: Int,
    val overdue: Int,
    val completionRate: Int
) 