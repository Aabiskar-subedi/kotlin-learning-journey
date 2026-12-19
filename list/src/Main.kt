/**
 * Program to find the maximum and minimum values in an integer array
 * without using built-in Kotlin functions like max() or min().
 * use of pair to return two value from function
 */

fun findMinMax(arr: IntArray): Pair<Int, Int> {
    var max = arr[0] // Assume first element is the max
    var min = arr[0] // Assume first element is the min

    for (n in arr) {
        if (n > max) max = n
        if (n < min) min = n
    }
     // return tow value max and min
    return Pair(max, min)
}

fun main() {
    // Sample data; could be replaced with user input
    val numbers = intArrayOf(0, 1, 2, 4, 5, 6, 17, 9, 3)

    val (max, min) = findMinMax(numbers)

    println("Maximum value: $max")
    println("Minimum value: $min")
}
