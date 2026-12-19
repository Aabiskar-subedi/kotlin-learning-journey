class smartdevice{
    val name ="redemi 9 prime"
    val categary ="gaming"
    val model = "2018"

    fun turnof()
    {
        println("the device  $name is turn off")
    }
    fun turnon(){
        println("the device $name is turn on fluently")

    }
}
fun main(){
    val mobile=smartdevice()
    println("device name is ${mobile.name}")
    println("device model  name is ${mobile.categary}")
    println("device category  is ${mobile.model}")
    mobile.turnon()
    mobile.turnof()

}