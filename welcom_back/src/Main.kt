fun main() {
    val x = 3

    when (x) {
        2, 3, 5, 7 -> println("x is a prime number between 1 and 10.") // useing comma for multiple condition
        3 -> println("x is a prime number between 1 and 10.")
        5 -> println("x is a prime number between 1 and 10.")
        7 -> println("x is a prime number between 1 and 10.")
        else -> println("x isn't a prime number between 1 and 10.")
    }
    val trafficLightColor = "Yellow"

    when (trafficLightColor) {
        "Red" -> println("Stop")
        "Yellow" -> println("Slow")
        "Green" -> println("Go")
        else -> println("Invalid traffic-light color")
    }
    val trafficLightColo = "Black"

    val message =
        if (trafficLightColo == "Red") "Stop"
        else if (trafficLightColo == "Yellow") "Slow"
        else if (trafficLightColo == "Green") "Go"
        else "Invalid traffic-light color"
    println(message)
}