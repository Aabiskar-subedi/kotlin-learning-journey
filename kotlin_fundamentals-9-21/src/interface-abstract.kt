// Define an interface
interface Drivable {
    fun drive()           // abstract method (no body)
    fun stop() {          // default method (with body)
        println("Vehicle stopped.")
    }
}

// Define an abstract class
abstract class Vehicle(val name: String) {
    abstract fun fuelType()   // abstract method
    fun displayInfo() {       // concrete method
        println("This is a vehicle named $name")
    }
}

// A concrete class that extends abstract class and implements interface
class Car(name: String) : Vehicle(name), Drivable {
    override fun fuelType() {
        println("Uses Petrol/Diesel")
    }

    override fun drive() {
        println("$name is driving...")
    }
}

// Another concrete class
class ElectricScooter(name: String) : Vehicle(name), Drivable {
    override fun fuelType() {
        println("Uses Electricity")
    }

    override fun drive() {
        println("$name is driving silently...")
    }
}

// Main function
fun main() {
    val car = Car("Honda Civic")
    car.displayInfo()
    car.fuelType()
    car.drive()
    car.stop()

    println("-----")

    val scooter = ElectricScooter("Ola S1")
    scooter.displayInfo()
    scooter.fuelType()
    scooter.drive()
    scooter.stop()
}
