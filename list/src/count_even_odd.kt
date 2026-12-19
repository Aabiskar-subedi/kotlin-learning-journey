/**
 * Program to count the total number of even and odd integers in an array.
 * Uses a simple for loop and if-else condition inside the `count` function.
 */

/**
 * Counts how many even and odd numbers are in the given array.
 *
 * @param arr The input array of integers.
 * @return A Pair where the first value is the count of even numbers,
 *         and the second is the count of odd numbers.
 */
fun count(arr: IntArray): Pair<Int, Int> {
    var even = 0
    var odd = 0

    for (element in arr) {
        if (element % 2 == 0) {
            even++
        } else {
            odd++
        }
    }

    return Pair(even, odd)
}

fun main() {
    // Sample data to test even and odd counting
    val arr = intArrayOf(1, 2, 3, 2, 1, 4, 5, 5, 7, 6, 3, 6, 7)

    val (even, odd) = count(arr)

    println("Total even numbers: $even")
    println("Total odd numbers: $odd")
}
