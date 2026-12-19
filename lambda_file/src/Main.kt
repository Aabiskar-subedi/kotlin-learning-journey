/*
   Daily Kotlin Practice Project
   ------------------------------
   This project demonstrates:
   - Lambda expressions
   - String operations
   - Filtering lists
   - Palindrome checking
   - Recursive functions
   - Calculating averages with lambdas
   - General Kotlin syntax and functional programming style
*/

fun main() {

    // 1. Sum of two numbers using lambda
    val sum: (Int, Int) -> Int = { a, b -> a + b }
    println("Sum of 5 and 6 is: ${sum(5, 6)}")

    // 2. Convert string to uppercase using lambda
    val uppercase: (String) -> String = { t -> t.uppercase() }
    println(uppercase("learning is cool"))

    // 3. Filter even numbers from a list
    val numbers = listOf(1, -2, 3, -4, 5, -6)
    val evenNumbers = numbers.filter { it % 2 == 0 }
    println("Even numbers: $evenNumbers")

    // 4. Filter words starting with 'a'
    val words = listOf("aabiskar", "apple", "rana", "chofung", "aashu", "anything")
    val starterWithA = words.filter { it.startsWith("a") }
    println("Words starting with 'a': $starterWithA")

    // 5. Palindrome checker using lambda
    val isPalindrome: (Int) -> Boolean = { num ->
        val str = num.toString()
        str == str.reversed()
    }
    val test = 121
    println("$test is palindrome? ${isPalindrome(test)}")

    // 6. Recursive factorial function
    fun factorial(n: Int): Long =
        if (n <= 1) 1 else n * factorial(n - 1)

    val number = 5
    println("Factorial of $number is ${factorial(number)}")

    // 7. Calculate average of numbers in a list using lambda
    val nums = listOf(10, 20, 30, 40, 50)
    val average: (List<Int>) -> Double = { list ->
        list.sum().toDouble() / list.size
    }
    println("Average is ${average(nums)}")  // Output: Average is 30.0
}
