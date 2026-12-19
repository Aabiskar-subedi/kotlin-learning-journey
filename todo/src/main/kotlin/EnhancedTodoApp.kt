import java.io.File
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.time.format.DateTimeParseException

/**
 * Enhanced Task data class with additional properties
 */
data class EnhancedTask(
    val title: String,
    var isDone: Boolean = false,
    val category: String = "General",
    val dueDate: LocalDate? = null,
    val priority: Priority = Priority.MEDIUM,
    val description: String = ""
)

/**
 * Priority enum for task prioritization
 */
enum class Priority {
    LOW, MEDIUM, HIGH, URGENT
}

/**
 * Task Manager class to handle all task operations
 */
class TaskManager {
    private val tasks = mutableListOf<EnhancedTask>()
    private val dataFile = File("tasks.json")

    /**
     * Add a new task with enhanced properties
     */
    fun addTask(
        title: String,
        category: String = "General",
        dueDate: String? = null,
        priority: Priority = Priority.MEDIUM,
        description: String = ""
    ): Boolean {
        if (title.isBlank()) return false

        val parsedDueDate = dueDate?.let { parseDate(it) }
        val task = EnhancedTask(
            title = title.trim(),
            category = category.trim(),
            dueDate = parsedDueDate,
            priority = priority,
            description = description.trim()
        )

        tasks.add(task)
        saveTasks()
        return true
    }

    /**
     * List all tasks with enhanced formatting
     */
    fun listTasks(filter: String? = null): String {
        if (tasks.isEmpty()) return "🗒️ No tasks found."

        val filteredTasks = when (filter?.lowercase()) {
            "done" -> tasks.filter { it.isDone }
            "pending" -> tasks.filter { !it.isDone }
            "urgent" -> tasks.filter { it.priority == Priority.URGENT }
            "high" -> tasks.filter { it.priority == Priority.HIGH }
            else -> tasks
        }

        if (filteredTasks.isEmpty()) return "🗒️ No tasks match the filter '$filter'."

        return buildString {
            appendLine("📋 TASK LIST:")
            appendLine("="50)

            filteredTasks.forEachIndexed { index, task ->
                val status = if (task.isDone) "✅" else "❌"
                val priorityIcon = when (task.priority) {
                    Priority.URGENT -> "🚨"
                    Priority.HIGH -> "🔴"
                    Priority.MEDIUM -> "🟡"
                    Priority.LOW -> "🟢"
                }

                append("${index + 1}. [$status] $priorityIcon ${task.title}")

                if (task.category != "General") {
                    append(" (#${task.category})")
                }

                if (task.dueDate != null) {
                    val daysLeft = task.dueDate.toEpochDay() - LocalDate.now().toEpochDay()
                    when {
                        daysLeft < 0 -> append(" [OVERDUE]")
                        daysLeft == 0L -> append(" [DUE TODAY]")
                        daysLeft <= 3 -> append(" [DUE SOON]")
                    }
                }

                appendLine()

                if (task.description.isNotBlank()) {
                    appendLine("   📝 ${task.description}")
                }
            }
        }
    }

    /**
     * Mark a task as done
     */
    fun markTaskAsDone(index: Int): Boolean {
        val actualIndex = index - 1
        if (actualIndex !in tasks.indices) return false

        if (!tasks[actualIndex].isDone) {
            tasks[actualIndex].isDone = true
            saveTasks()
            return true
        }
        return false
    }

    /**
     * Remove a task
     */
    fun removeTask(index: Int): EnhancedTask? {
        val actualIndex = index - 1
        if (actualIndex !in tasks.indices) return null

        val removed = tasks.removeAt(actualIndex)
        saveTasks()
        return removed
    }

    /**
     * Get task statistics
     */
    fun getStatistics(): String {
        val total = tasks.size
        val completed = tasks.count { it.isDone }
        val pending = total - completed
        val overdue = tasks.count {
            it.dueDate != null && !it.isDone && it.dueDate < LocalDate.now()
        }

        return buildString {
            appendLine("📊 TASK STATISTICS")
            appendLine("="  30)
            appendLine("Total Tasks: $total")
            appendLine("Completed: $completed")
            appendLine("Pending: $pending")
            appendLine("Overdue: $overdue")
            if (total > 0) {
                val completionRate = (completed 100.0 / total).toInt()
                appendLine("Completion Rate: $completionRate%")
            }
        }
    }

    /**
     * Search tasks by title or description
     */
    fun searchTasks(query: String): String {
        if (query.isBlank()) return "Please provide a search query."

        val results = tasks.filter { task ->
            task.title.contains(query, ignoreCase = true) ||
            task.description.contains(query, ignoreCase = true) ||
            task.category.contains(query, ignoreCase = true)
        }

        if (results.isEmpty()) return "🔍 No tasks found matching '$query'."

        return buildString {
            appendLine("🔍 SEARCH RESULTS for '$query':")
            appendLine("="  40)
            results.forEachIndexed { index, task ->
                val status = if (task.isDone) "✅" else "❌"
                appendLine("${index + 1}. [$status] ${task.title}")
            }
        }
    }

    /**
     * Parse date string to LocalDate
     */
    private fun parseDate(dateStr: String): LocalDate? {
        return try {
            LocalDate.parse(dateStr, DateTimeFormatter.ofPattern("yyyy-MM-dd"))
        } catch (e: DateTimeParseException) {
            null
        }
    }

    /**
     * Save tasks to file (simplified version)
     */
    private fun saveTasks() {
        // In a real implementation, you would serialize to JSON
        // For now, we'll just create a simple text representation
        val content = tasks.joinToString("\n") { task ->
            "${task.title}|${task.isDone}|${task.category}|${task.dueDate}|${task.priority}|${task.description}"
        }
        dataFile.writeText(content)
    }

    /**
     * Load tasks from file
     */
    fun loadTasks() {
        if (!dataFile.exists()) return

        try {
            val lines = dataFile.readLines()
            tasks.clear()

            lines.forEach { line ->
                val parts = line.split("|")
                if (parts.size >= 2) {
                    val task = EnhancedTask(
                        title = parts[0],
                        isDone = parts[1].toBoolean(),
                        category = parts.getOrNull(2) ?: "General",
                        dueDate = parts.getOrNull(3)?.let { parseDate(it) },
                        priority = parts.getOrNull(4)?.let { Priority.valueOf(it) } ?: Priority.MEDIUM,
                        description = parts.getOrNull(5) ?: ""
                    )
                    tasks.add(task)
                }
            }
        } catch (e: Exception) {
            println("⚠️ Error loading tasks: ${e.message}")
        }
    }
}

/**
 * Enhanced main function with more features
 */
fun main() {
    val taskManager = TaskManager()
    taskManager.loadTasks()

    println("🎯 Welcome to Enhanced To-Do List!")
    println("Type 'help' for available commands.")

    while (true) {
        print("\n> ")
        val input = readLine()?.trim() ?: continue

        when {
            input == "exit" || input == "quit" -> {
                println("👋 Goodbye!")
                break
            }
            input == "help" -> showHelp()
            input == "list" -> println(taskManager.listTasks())
            input == "stats" -> println(taskManager.getStatistics())
            input.startsWith("add ") -> handleAddTask(taskManager, input.substring(4))
            input.startsWith("done ") -> handleMarkDone(taskManager, input.substring(5))
            input.startsWith("remove ") -> handleRemoveTask(taskManager, input.substring(7))
            input.startsWith("search ") -> println(taskManager.searchTasks(input.substring(7)))
            input.startsWith("list ") -> println(taskManager.listTasks(input.substring(5)))
            else -> println("❓ Unknown command. Type 'help' for available commands.")
        }
    }
}

/**
 * Show help information
 */
fun showHelp() {
    println("""
        📖 AVAILABLE COMMANDS:
        ======================
        add <title> [category] [due_date] [priority] [description] - Add a new task
        list [filter] - List all tasks (filters: done, pending, urgent, high)
        done <number> - Mark task as done
        remove <number> - Remove a task
        search <query> - Search tasks
        stats - Show task statistics
        help - Show this help
        exit/quit - Exit the application
        
        📝 EXAMPLES:
        add "Buy groceries" Shopping 2024-01-15 HIGH "Milk, bread, eggs"
        add "Read book" Personal 2024-01-20 MEDIUM
        list pending
        done 1
        search groceries
    """.trimIndent())
}

/**
 * Handle add task command
 */
fun handleAddTask(taskManager: TaskManager, input: String) {
    val parts = input.split(" ", limit = 5)
    val title = parts[0]
    val category = parts.getOrNull(1) ?: "General"
    val dueDate = parts.getOrNull(2)
    val priority = parts.getOrNull(3)?.let {
        try { Priority.valueOf(it.uppercase()) } catch (e: IllegalArgumentException) { Priority.MEDIUM }
    } ?: Priority.MEDIUM
    val description = parts.getOrNull(4) ?: ""

    if (taskManager.addTask(title, category, dueDate, priority, description)) {
        println("✅ Task added successfully!")
    } else {
        println("❌ Failed to add task. Title cannot be empty.")
    }
}

/**
 * Handle mark done command
 */
fun handleMarkDone(taskManager: TaskManager, input: String) {
    val index = input.toIntOrNull()
    if (index == null) {
        println("❌ Please provide a valid task number.")
        return
    }

    if (taskManager.markTaskAsDone(index)) {
        println("✅ Task marked as done!")
    } else {
        println("❌ Invalid task number or task already completed.")
    }
}

/**
 * Handle remove task command
 */
fun handleRemoveTask(taskManager: TaskManager, input: String) {
    val index = input.toIntOrNull()
    if (index == null) {
        println("❌ Please provide a valid task number.")
        return
    }

    val removed = taskManager.removeTask(index)
    if (removed != null) {
        println("🗑️ Removed task: ${removed.title}")
    } else {
        println("❌ Invalid task number.")
    }
}