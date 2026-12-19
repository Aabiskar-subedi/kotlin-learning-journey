// Define a data class representing a contact
data class Contact(val name: String, val email: String?, val number: String?)

fun main() {
    // Initialize a list of contacts with some missing information
    val contact = listOf(
        Contact("rana", "rananaidu@gmail.com", "98745664"),
        Contact("chofung", null, "98755664"),
        Contact("rana", "rananaidu@gmail.com", null)
    )

    // Iterate through each contact
    for (i in contact) {
        // Elvis operator ?: provides default values if null
        val email = i.email ?: "0"
        val number = i.number ?: "anonymous"

        // Print formatted contact information
        println("${i.name}, || email: $email, number: $number")
    }
}
