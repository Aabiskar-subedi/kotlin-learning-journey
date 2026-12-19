// program to double || tripple values with the help of lamdas

fun main() {
    val numbers = listOf(1, -3, -5, 7, 8)// use of filter

    val double = numbers.map { x: Int -> x * 2 }// error throw due to missing of curley braces
    val triple = numbers.map { x: Int -> x * 3 }


    val positives = numbers.filter { x -> x > 0 }
    val Negative = numbers.filter { x: Int -> x < 0 }
    if (positives.isNotEmpty()) {
        println(double)

    }
    if (Negative.isNotEmpty()) {
        println(triple)


    }
}

