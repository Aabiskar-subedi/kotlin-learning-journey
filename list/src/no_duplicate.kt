/**
 * Removes duplicate integers from the given array while preserving the original order.
 * @param arr The input integer array which may contain duplicate values.
 * @return A list of integers containing only the unique elements from the input array, in the order they first appeared.
 */
fun removeDuplicates(arr: IntArray): List<Int> {
    val uniqueList = mutableListOf<Int>()

    for (element in arr) {
        if (!uniqueList.contains(element)) {
            uniqueList.add(element)
        }
    }
    return uniqueList
}
/**
 * Demonstrates the usage of `removeDuplicates` function by
 * creating an example array with duplicates,
 * removing duplicates,
 * and printing the results.
 */
fun main() {
    val original = intArrayOf(1, 2, 3, 2, 1, 4, 5, 5)
    val result = removeDuplicates(original)

    println("Original: ${original.joinToString()}")
    println("Without duplicates: ${result.joinToString()}")
}
