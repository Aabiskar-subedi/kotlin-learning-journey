// Define a data class representing a to-do task
data class Todo(val title: String, val isDone: Boolean)

fun main() {
    // Initialize a list of tasks
    val works = listOf(
        Todo("buy milk", false),
        Todo("buy shirt", false),
        Todo("buy car", true),
        Todo("buy gf", false),
        Todo("buy api", true)
    )

    // Filter and print tasks that are not done
    works.filter { !it.isDone } // higher order function
        .forEach { println(it.title)


    // Convert all task titles to uppercase and print
    val upperTitles = works.map { it.title.uppercase() } // higher order function
    println(upperTitles)
}}
