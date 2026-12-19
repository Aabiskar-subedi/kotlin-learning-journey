fun main() {
    println("ENTER A NUMBER TO CHECK IF IT IS PRIME OR NOT ")
    val prime = readLine()!!.toInt()

    if (prime < 2) {

            println("$prime is not prime")

    }

    var isPrime = true
    for (i in 2 until prime / 2) {
        if (prime % i == 0) {
            println("The number is NOT prime")
            isPrime = false
            break
        }
    }

    if (isPrime) {
        println("The number is PRIME")
    }
}
