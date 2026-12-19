/**
 * This program demonstrates how to reverse an integer array in Kotlin
 * without using built-in reverse functions, indices, or array size.
 * The elements are manually added to the front of a new list to reverse the order.
 */

fun main() {
    // Original array of integers
    val arr = intArrayOf(1, 2, 3, 4, 5)

    // List to store elements in reverse order
    val reverse = mutableListOf<Int>()

    // Loop through each element in the original array
    // Add each element to the front of the 'reverse' list
    for (element in arr) {
        reverse.add(0, element)
    }

    // Output the reversed list
    println("Reversed array: ${reverse.joinToString()}")
}
