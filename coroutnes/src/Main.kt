import kotlinx.coroutines.*

fun main() = runBlocking {
    println("App Started ")

    val result = fetchDataFromApi()
    println("API Response: $result")

    println("App Finished ")
}
suspend fun fetchDataFromApi(): String {
    println("Fetching data from server...")
    delay(3000) // Simulates 3-second network delay (non-blocking)
    return "Here is your fake API data! "
}
