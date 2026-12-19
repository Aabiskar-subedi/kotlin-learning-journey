/**
 * Data class representing a single task in the to-do list.
 *
 * @property title The task's title or description.
 * @property isDone Boolean flag to indicate whether the task is completed.
 *                  Default value is false, meaning incomplete.
 */
data class Task(val title: String, var isDone: Boolean = false)

/**
 * Main function: Entry point of the CLI-based to-do list application.
 *
 * - Initializes an empty list of Task objects.
 * - Continuously shows a user menu using a loop.
 * - Handles each user action using a `when` expression.
 */
fun main() {
    val tasks = mutableListOf<Task>()  // Mutable list to store tasks

    while (true) {
        // Display menu
        println("\n===== TO-DO MENU =====")
        println("1. Add Task")
        println("2. List Tasks")
        println("3. Mark Task as Done")
        println("4. Remove Task")
        println("5. Exit")
        print("Choose an option (1–5): ")

        // Read user input safely
        val choice = readLine()?.toIntOrNull()

        // Handle user's choice
        when (choice) {
            1 -> addTask(tasks)
            2 -> listTasks(tasks)
            3 -> markTaskAsDone(tasks)
            4 -> removeTask(tasks)
            5 -> {
                println("Goodbye! 👋")
                break  // Exit loop
            }
            else -> println("⚠️ Invalid choice. Please enter a number from 1 to 5.")
        }
    }
}

/**
 * Adds a new task to the task list after taking input from the user.
 *
 * @param tasks The mutable list of current tasks.
 *
 * - Rejects null or blank input.
 * - Trims any whitespace from the input before adding.
 */
fun addTask(tasks: MutableList<Task>) {
    print("Enter task title: ")
    val title = readLine()
    if (!title.isNullOrBlank()) {
        tasks.add(Task(title.trim()))
        println("✅ Task added.")
    } else {
        println("⚠️ Task title cannot be empty.")
    }
}

/**
 * Lists all current tasks along with their completion status.
 *
 * @param tasks The read-only list of tasks to be displayed.
 *
 * - If list is empty, notifies the user.
 * - Displays 1-based index, task title, and status (✅ or ❌).
 */
fun listTasks(tasks: List<Task>) {
    if (tasks.isEmpty()) {
        println("🗒️ No tasks found.")
    } else {
        for (i in tasks.indices) {
            val task = tasks[i]
            val status = if (task.isDone) "✅" else "❌"
            println("${i + 1}. [$status] ${task.title}")
        }
    }
}

/**
 * Marks a task as done, based on the user's input (task number).
 *
 * @param tasks The mutable list of tasks.
 *
 * - First shows the task list.
 * - Handles invalid or out-of-range inputs safely.
 */
fun markTaskAsDone(tasks: MutableList<Task>) {
    if (tasks.isEmpty()) {
        println("⚠️ No tasks to mark as done.")
        return
    }

    listTasks(tasks)
    print("Enter task number to mark as done: ")
    val index = readLine()?.toIntOrNull()?.minus(1)  // Convert to 0-based index

    if (index != null && index in tasks.indices) {
        if (!tasks[index].isDone) {
            tasks[index].isDone = true
            println("✅ Task marked as done.")
        } else {
            println("ℹ️ Task is already marked as done.")
        }
    } else {
        println("⚠️ Invalid task number.")
    }
}

/**
 * Removes a task from the list based on the task number entered by the user.
 *
 * @param tasks The mutable list of tasks.
 *
 * - First displays the list.
 * - Validates input and ensures it’s within the list bounds.
 */
fun removeTask(tasks: MutableList<Task>) {
    if (tasks.isEmpty()) {
        println("⚠️ No tasks to remove.")
        return
    }

    listTasks(tasks)
    print("Enter task number to remove: ")
    val index = readLine()?.toIntOrNull()?.minus(1)

    if (index != null && index in tasks.indices) {
        val removed = tasks.removeAt(index)
        println("🗑️ Removed task: ${removed.title}")
    } else {
        println("⚠️ Invalid task number.")
    }
}
