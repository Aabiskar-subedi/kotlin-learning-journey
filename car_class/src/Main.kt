class car
{
    var name = ""
    var model= ""
    var color= ""
    var doors=0

    fun move(){
        println("the $name car is moving ")
    }
    fun stop() {
        println("the  $name car is stop ")

    }
}

fun main(args:Array<String>)
{
    val car1 = car()
    car1.name = "tesla"
    car1.model = "y"
    car1.color = "blacl&silver"
    car1.doors = 4

    println("name =${car1.name}")
    println("model=${car1.model}")
    println("color=${car1.color}")
    println("doors=${car1.doors}")

    car1.move()
    car1.stop()

    println("\n")

    val car2=car()
    car2.name = "ford"
    car2.model = "mustang"
    car2.color = "pale yellow"
    car2.doors = 2

    println("name =${car2.name}")
    println("model=${car2.model}")
    println("color=${car2.color}")
    println("doors=${car2.doors}")

    car2.move()
    car2.stop()

}