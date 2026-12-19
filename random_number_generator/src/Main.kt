/* the following code demonstrate the basic  use of kotlin syntax (val,if,else,when,readline(input from user)
break,continue ,while most importantly import a file and use to generate a random number in compiler time
with the help of compiler */
import com.sun.source.tree.BreakTree
import kotlin.random.Random
import kotlin.uuid.Uuid.Companion.random


fun main()
{
    val secretno = Random.nextInt(1 ,100) // choosing random number with the help of random function with the help of compiler

    while(true)                                      // loop will continue until user find correct number
    {
        print("enter the guess number from 1 to 100 : ")
        var userguess = readLine()?.toInt()         // take input from user

                if(userguess==null){
                    println("invalid input");
                    continue                        // skip the null part

                }

            when{
            userguess < secretno -> {                           // comparision block
                println("number is smaller than secret number! try higher number")
            }
            userguess > secretno -> {
                println("number is bigger than secret number! try small number")
            }
                else->{
                print("you got one")
                break                                    // program control flow will go outside when looop
                println("game over")}
            }
        }

    }



