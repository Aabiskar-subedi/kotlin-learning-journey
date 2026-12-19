fun main()
{
    val a=4
    val b=5
    println(if(a<b) a else b )   //  if returns boolean value true or false
    val d: Int    // need to write uppercase letter while declaring data type  eg:ASDF
    // not allowed to write lowercase eg :asdf
    val result =false// assign  boolen value
    if(result)// conditional loop
    {
        d=9// assigning value
    }
    else
    {
        d=5
    }
    println(d) // print the value of d based on conditional statement

//sampleStart
        val obj = "Hello"
        when (obj) {                    //when  same as switch statement in c ++ or c programming language
// Checks whether obj equals to "1"
            "1" -> println("One")       // one is like case 1 case 2
// Checks whether obj equals to "Hello"
            "Hello" -> println("Greeting")
// Default statement
            else -> println("Unknown")    // else is like default case in c/c++
        }
// Greeting


}
