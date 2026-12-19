data class Task(val title: String, var isDoing: Boolean = false)

fun main() {
    val tasks = mutableListOf<Task>()

    while (true) {
        println("\n===== TO-DO MENU =====")
        println("1. Add Task")
        println("2. List Tasks")
        println("3. Mark as Done")
        println("4. Remove Task")
        println("5. Exit")
        print("Choose from 1-5: ")

        val choice = readLine()?.toIntOrNull()

        when (choice) {
            1 -> addTask(tasks)
            2 -> listTasks(tasks)
            3 -> markTaskAsDone(tasks)
            4 -> removeTask(tasks)
            5 -> {
                println("Exiting...")
                break
            }
            else -> println("Invalid choice. Please enter 1-5.")
        }
    }
}

fun addTask(tasks: MutableList<Task>) {
    print("Enter task title: ")
    val title = readLine()
    if (!title.isNullOrBlank()) {
        tasks.add(Task(title))
        println("Task added.")
    } else {
        println("Task can't be empty [kai garna paryo solti 😅]")
    }
}

fun listTasks(tasks: List<Task>) {
    if (tasks.isEmpty()) {
        println("No tasks found.")
    } else {
        println("Your Tasks:")
        tasks.forEachIndexed { index, task ->
            val status = if (task.isDoing) "✓" else "✗"
            println("${index + 1}. [$status] ${task.title}")
        }
    }
}

fun markTaskAsDone(tasks: MutableList<Task>) {
    listTasks(tasks)
    print("Enter the task number to mark as done: ")
    val index = readLine()?.toIntOrNull()?.minus(1)
    if (index != null && index in tasks.indices) {
        tasks[index].isDoing = true
        println("Task marked as done.")
    } else {
        println("Invalid task number.")
    }
}

fun removeTask(tasks: MutableList<Task>) {
    listTasks(tasks)
    print("Enter the task number to remove: ")
    val index = readLine()?.toIntOrNull()?.minus(1)
    if (index != null && index in tasks.indices) {
        val removed = tasks.removeAt(index)
        println("Removed task: ${removed.title}")
    } else {
        println("Invalid task number.")
    }
}
