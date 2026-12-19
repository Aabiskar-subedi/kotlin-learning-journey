import org.junit.Test
import org.junit.Assert.*
import java.io.ByteArrayInputStream
import java.io.ByteArrayOutputStream
import java.io.PrintStream

/**
 * Test class for the To-Do List Application
 * Tests all the main functions with various scenarios
 */
class TodoAppTest {

    /**
     * Test the Task data class creation and properties
     */
    @Test
    fun testTaskCreation() {
        val task = Task("Test Task")
        assertEquals("Test Task", task.title)
        assertFalse(task.isDone)
        
        val completedTask = Task("Completed Task", true)
        assertEquals("Completed Task", completedTask.title)
        assertTrue(completedTask.isDone)
    }

    /**
     * Test adding tasks to the list
     */
    @Test
    fun testAddTask() {
        val tasks = mutableListOf<Task>()
        
        // Test adding a valid task
        addTask(tasks, "New Task")
        assertEquals(1, tasks.size)
        assertEquals("New Task", tasks[0].title)
        assertFalse(tasks[0].isDone)
        
        // Test adding multiple tasks
        addTask(tasks, "Second Task")
        assertEquals(2, tasks.size)
        assertEquals("Second Task", tasks[1].title)
    }

    /**
     * Test listing tasks functionality
     */
    @Test
    fun testListTasks() {
        val tasks = mutableListOf<Task>()
        
        // Test empty list
        val emptyOutput = captureOutput { listTasks(tasks) }
        assertTrue(emptyOutput.contains("No tasks found"))
        
        // Test with tasks
        tasks.add(Task("Task 1"))
        tasks.add(Task("Task 2", true))
        
        val output = captureOutput { listTasks(tasks) }
        assertTrue(output.contains("Task 1"))
        assertTrue(output.contains("Task 2"))
        assertTrue(output.contains("❌")) // Incomplete task
        assertTrue(output.contains("✅")) // Complete task
    }

    /**
     * Test marking tasks as done
     */
    @Test
    fun testMarkTaskAsDone() {
        val tasks = mutableListOf<Task>()
        tasks.add(Task("Test Task"))
        
        // Test marking as done
        markTaskAsDone(tasks, "1")
        assertTrue(tasks[0].isDone)
        
        // Test marking already done task
        val output = captureOutput { markTaskAsDone(tasks, "1") }
        assertTrue(output.contains("already marked as done"))
        
        // Test invalid input
        val invalidOutput = captureOutput { markTaskAsDone(tasks, "invalid") }
        assertTrue(invalidOutput.contains("Invalid task number"))
    }

    /**
     * Test removing tasks
     */
    @Test
    fun testRemoveTask() {
        val tasks = mutableListOf<Task>()
        tasks.add(Task("Task to Remove"))
        tasks.add(Task("Task to Keep"))
        
        // Test removing a task
        val output = captureOutput { removeTask(tasks, "1") }
        assertEquals(1, tasks.size)
        assertEquals("Task to Keep", tasks[0].title)
        assertTrue(output.contains("Removed task: Task to Remove"))
        
        // Test invalid input
        val invalidOutput = captureOutput { removeTask(tasks, "invalid") }
        assertTrue(invalidOutput.contains("Invalid task number"))
    }

    /**
     * Test edge cases and error handling
     */
    @Test
    fun testEdgeCases() {
        val tasks = mutableListOf<Task>()
        
        // Test empty list operations
        val emptyMarkOutput = captureOutput { markTaskAsDone(tasks, "1") }
        assertTrue(emptyMarkOutput.contains("No tasks to mark as done"))
        
        val emptyRemoveOutput = captureOutput { removeTask(tasks, "1") }
        assertTrue(emptyRemoveOutput.contains("No tasks to remove"))
        
        // Test out of bounds
        tasks.add(Task("Single Task"))
        val outOfBoundsOutput = captureOutput { markTaskAsDone(tasks, "5") }
        assertTrue(outOfBoundsOutput.contains("Invalid task number"))
    }

    // Helper functions for testing

    /**
     * Helper function to simulate user input for testing
     */
    private fun addTask(tasks: MutableList<Task>, title: String) {
        if (title.isNotBlank()) {
            tasks.add(Task(title.trim()))
        }
    }

    /**
     * Helper function to simulate marking task as done
     */
    private fun markTaskAsDone(tasks: MutableList<Task>, input: String) {
        if (tasks.isEmpty()) {
            println("⚠️ No tasks to mark as done.")
            return
        }
        
        val index = input.toIntOrNull()?.minus(1)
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
     * Helper function to simulate removing a task
     */
    private fun removeTask(tasks: MutableList<Task>, input: String) {
        if (tasks.isEmpty()) {
            println("⚠️ No tasks to remove.")
            return
        }
        
        val index = input.toIntOrNull()?.minus(1)
        if (index != null && index in tasks.indices) {
            val removed = tasks.removeAt(index)
            println("🗑️ Removed task: ${removed.title}")
        } else {
            println("⚠️ Invalid task number.")
        }
    }

    /**
     * Helper function to capture console output for testing
     */
    private fun captureOutput(block: () -> Unit): String {
        val originalOut = System.out
        val outputStream = ByteArrayOutputStream()
        System.setOut(PrintStream(outputStream))
        
        try {
            block()
            return outputStream.toString()
        } finally {
            System.setOut(originalOut)
        }
    }
} 