fun main(){
    var digit: Int                              // assigning the digit to integer
    var reverse = 0                            // no need to create array


    println("enter the number you  want to check whether it is palindrome or not")
    var number =readLine()!!.toInt()           // taking input of type integer
    var  original =number                       // save origional value
    while(number > 0)
    {
        digit = number % 10                     //find last figit
        reverse = (10 * reverse) + digit        // store in reverse
        number /=10                       // reduce last digit

    }
    if(original == reverse)             // comparing the reverse number with the  program output

    {
        println("the number is palindrome")
    }
    else  {
        println("number is not palindrome")
    }
}