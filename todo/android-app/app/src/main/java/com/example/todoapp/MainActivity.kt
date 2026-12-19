package com.example.todoapp

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.todoapp.adapter.TaskAdapter
import com.example.todoapp.data.Task
import com.example.todoapp.databinding.ActivityMainBinding
import com.example.todoapp.viewmodel.TaskViewModel
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.google.android.material.snackbar.Snackbar

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var taskViewModel: TaskViewModel
    private lateinit var taskAdapter: TaskAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupRecyclerView()
        setupViewModel()
        setupClickListeners()
        observeData()
    }

    private fun setupRecyclerView() {
        taskAdapter = TaskAdapter(
            onTaskClick = { task -> showTaskDetails(task) },
            onTaskLongClick = { task -> showDeleteDialog(task) },
            onCheckboxClick = { task -> toggleTaskStatus(task) }
        )

        binding.recyclerViewTasks.apply {
            adapter = taskAdapter
            layoutManager = LinearLayoutManager(this@MainActivity)
            setHasFixedSize(true)
        }
    }

    private fun setupViewModel() {
        taskViewModel = ViewModelProvider(this)[TaskViewModel::class.java]
    }

    private fun setupClickListeners() {
        binding.fabAddTask.setOnClickListener {
            showAddTaskDialog()
        }

        binding.toolbar.setOnMenuItemClickListener { menuItem ->
            when (menuItem.itemId) {
                R.id.action_search -> {
                    showSearchDialog()
                    true
                }
                R.id.action_filter -> {
                    showFilterDialog()
                    true
                }
                R.id.action_statistics -> {
                    showStatisticsDialog()
                    true
                }
                R.id.action_clear_completed -> {
                    showClearCompletedDialog()
                    true
                }
                else -> false
            }
        }
    }

    private fun observeData() {
        taskViewModel.allTasks.observe(this) { tasks ->
            taskAdapter.submitList(tasks)
            updateEmptyState(tasks.isEmpty())
        }

        taskViewModel.pendingTaskCount.observe(this) { count ->
            updateTaskCount(count)
        }
    }

    private fun updateEmptyState(isEmpty: Boolean) {
        binding.emptyStateGroup.visibility = if (isEmpty) {
            android.view.View.VISIBLE
        } else {
            android.view.View.GONE
        }
    }

    private fun updateTaskCount(count: Int) {
        binding.toolbar.title = "Tasks ($count pending)"
    }

    private fun showAddTaskDialog() {
        val dialog = AddTaskDialogFragment()
        dialog.show(supportFragmentManager, "AddTaskDialog")
    }

    private fun showTaskDetails(task: Task) {
        val dialog = TaskDetailsDialogFragment.newInstance(task)
        dialog.show(supportFragmentManager, "TaskDetailsDialog")
    }

    private fun showDeleteDialog(task: Task) {
        MaterialAlertDialogBuilder(this)
            .setTitle("Delete Task")
            .setMessage("Are you sure you want to delete '${task.title}'?")
            .setPositiveButton("Delete") { _, _ ->
                taskViewModel.deleteTask(task)
                showSnackbar("Task deleted")
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    private fun toggleTaskStatus(task: Task) {
        taskViewModel.toggleTaskStatus(task)
        val message = if (task.isDone) "Task marked as pending" else "Task marked as completed"
        showSnackbar(message)
    }

    private fun showSearchDialog() {
        val searchQuery = android.widget.EditText(this).apply {
            hint = "Search tasks..."
        }

        MaterialAlertDialogBuilder(this)
            .setTitle("Search Tasks")
            .setView(searchQuery)
            .setPositiveButton("Search") { _, _ ->
                val query = searchQuery.text.toString()
                if (query.isNotBlank()) {
                    // Implement search functionality
                    showSnackbar("Search: $query")
                }
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    private fun showFilterDialog() {
        val options = arrayOf("All Tasks", "Pending", "Completed", "High Priority", "Overdue")
        
        MaterialAlertDialogBuilder(this)
            .setTitle("Filter Tasks")
            .setItems(options) { _, which ->
                when (which) {
                    0 -> taskViewModel.allTasks.observe(this) { taskAdapter.submitList(it) }
                    1 -> taskViewModel.pendingTasks.observe(this) { taskAdapter.submitList(it) }
                    2 -> taskViewModel.completedTasks.observe(this) { taskAdapter.submitList(it) }
                    3 -> taskViewModel.getTasksByPriority(com.example.todoapp.data.Priority.HIGH).observe(this) { taskAdapter.submitList(it) }
                    4 -> showSnackbar("Overdue filter not implemented yet")
                }
            }
            .show()
    }

    private fun showStatisticsDialog() {
        val stats = taskViewModel.getTaskStatistics()
        val message = """
            📊 Task Statistics
            
            Total Tasks: ${stats.total}
            Completed: ${stats.completed}
            Pending: ${stats.pending}
            Overdue: ${stats.overdue}
            Completion Rate: ${stats.completionRate}%
        """.trimIndent()

        MaterialAlertDialogBuilder(this)
            .setTitle("Statistics")
            .setMessage(message)
            .setPositiveButton("OK", null)
            .show()
    }

    private fun showClearCompletedDialog() {
        MaterialAlertDialogBuilder(this)
            .setTitle("Clear Completed Tasks")
            .setMessage("Are you sure you want to delete all completed tasks?")
            .setPositiveButton("Clear") { _, _ ->
                taskViewModel.deleteCompletedTasks()
                showSnackbar("Completed tasks cleared")
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    private fun showSnackbar(message: String) {
        Snackbar.make(binding.root, message, Snackbar.LENGTH_SHORT).show()
    }
} 