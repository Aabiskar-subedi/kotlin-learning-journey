// this descrive we also can  assign a variable to none || just none


     fun main() {
         var favoriteActor: String? = "Sandra Oh"
         println(favoriteActor)

         favoriteActor = null
         println(favoriteActor)

             var number: Int? = 10
             println(number)

             var favoriteActo: String = "Sandra Oh"
             println(favoriteActo.length)
         var favoriteAct: String? = "Sandra Oh"

         if (favoriteAct != null) {
             println("The number of characters in your favorite actor's name is ${favoriteAct.length}.")
         }

             var favoriteA: String? = null

             if(favoriteA != null) {
                 println("The number of characters in your favorite actor's name is ${favoriteA.length}.")
             } else {
                 println("You didn't input a name.")
             }
         var favriteActor: String? = "Sandra Oh"

         val lengthOfName = if (favriteActor != null) {
             favriteActor.length
         } else {
             0
         }
         println("The number of characters in your favorite actor's name is $lengthOfName.")
         //If the variable isn't null, the expression before the ?: Elvis operator executes. If the variable is null, the expression after the ?: Elvis operator executes.

             var faoriteActor: String? = "Sandra Oh"

             val lenghOfName = faoriteActor?.length ?: 0

             println("The number of characters in your favorite actor's name is $lenghOfName.")
         
     }
