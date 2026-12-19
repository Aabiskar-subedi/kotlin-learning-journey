package com.example.todoapp.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.todoapp.data.Task
import com.example.todoapp.data.Priority
import com.example.todoapp.databinding.ItemTaskBinding
import java.text.SimpleDateFormat
import java.util.Locale

/**
 * RecyclerView adapter for displaying tasks
 */
class TaskAdapter(
    private val onTaskClick: (Task) -> Unit,
    private val onTaskLongClick: (Task) -> Boolean,
    private val onCheckboxClick: (Task) -> Unit
) : ListAdapter<Task, TaskAdapter.TaskViewHolder>(TaskDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TaskViewHolder {
        val binding = ItemTaskBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return TaskViewHolder(binding)
    }

    override fun onBindViewHolder(holder: TaskViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class TaskViewHolder(
        private val binding: ItemTaskBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        private val dateFormat = SimpleDateFormat("MMM dd, yyyy", Locale.getDefault())

        fun bind(task: Task) {
            binding.apply {
                // Set task title and description
                taskTitle.text = task.title
                taskDescription.text = task.description
                
                // Show/hide description based on whether it's empty
                taskDescription.visibility = if (task.description.isBlank()) {
                    android.view.View.GONE
                } else {
                    android.view.View.VISIBLE
                }

                // Set checkbox state
                taskCheckbox.isChecked = task.isDone

                // Set priority indicator
                val priorityColor = when (task.priority) {
                    Priority.URGENT -> android.graphics.Color.RED
                    Priority.HIGH -> android.graphics.Color.parseColor("#FF6B35")
                    Priority.MEDIUM -> android.graphics.Color.parseColor("#FFA500")
                    Priority.LOW -> android.graphics.Color.GREEN
                }
                priorityIndicator.setBackgroundColor(priorityColor)

                // Set category
                categoryChip.text = task.category
                categoryChip.visibility = if (task.category == "General") {
                    android.view.View.GONE
                } else {
                    android.view.View.VISIBLE
                }

                // Set due date
                if (task.dueDate != null) {
                    dueDateText.text = "Due: ${dateFormat.format(task.dueDate)}"
                    dueDateText.visibility = android.view.View.VISIBLE
                    
                    // Check if overdue
                    val isOverdue = task.dueDate.before(java.util.Date()) && !task.isDone
                    if (isOverdue) {
                        dueDateText.setTextColor(android.graphics.Color.RED)
                    } else {
                        dueDateText.setTextColor(android.graphics.Color.GRAY)
                    }
                } else {
                    dueDateText.visibility = android.view.View.GONE
                }

                // Set click listeners
                root.setOnClickListener {
                    onTaskClick(task)
                }

                root.setOnLongClickListener {
                    onTaskLongClick(task)
                }

                taskCheckbox.setOnClickListener {
                    onCheckboxClick(task)
                }

                // Apply strike-through effect for completed tasks
                if (task.isDone) {
                    taskTitle.paintFlags = taskTitle.paintFlags or android.graphics.Paint.STRIKE_THRU_TEXT_FLAG
                    taskDescription.paintFlags = taskDescription.paintFlags or android.graphics.Paint.STRIKE_THRU_TEXT_FLAG
                    root.alpha = 0.6f
                } else {
                    taskTitle.paintFlags = taskTitle.paintFlags and android.graphics.Paint.STRIKE_THRU_TEXT_FLAG.inv()
                    taskDescription.paintFlags = taskDescription.paintFlags and android.graphics.Paint.STRIKE_THRU_TEXT_FLAG.inv()
                    root.alpha = 1.0f
                }
            }
        }
    }

    private class TaskDiffCallback : DiffUtil.ItemCallback<Task>() {
        override fun areItemsTheSame(oldItem: Task, newItem: Task): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: Task, newItem: Task): Boolean {
            return oldItem == newItem
        }
    }
} 