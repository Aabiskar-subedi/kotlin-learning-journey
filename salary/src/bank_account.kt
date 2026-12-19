

class bankaccount {                                                      //class name
     var name: String = ""

    var balance: Double = 0.0                                       // initialize name and balance privately

    fun ownername(): String{ return name }                          // function to show oner name

     fun currentbalance(): Double{ return balance }                  // to display balance

    fun deposite(amount: Double)                                    // get the amount credited
    {
        if( amount > 0){
            balance+=amount
            println("\"A/C 0#15 deposited NPR  $amount  on 07/03  for support: 01-5970150 and  your net balance is $balance \n")
        }
        else
        {
            println("invalid deposite ")

        }
    }
    fun withdraw(amount: Double)                                            // debit amount
    {
        if(amount > 0 )
        balance-=amount
        println("A/C 0#15 withdraw NPR  $amount  on 07/03 (geams ATM) for support: 01-5970150 and  your net balance is $balance \n")
    }


}
fun main()
{
    var paisa = bankaccount() // make an object of class bankaccount
    paisa.name="rana"           // input name
    paisa.balance=3000.0        // input balance
    println("name is ${paisa.ownername()}") // call ownername function
    println("balance is ${paisa.currentbalance()}") // call current balance function
    paisa.deposite(300.0)                   // deposite 300
    paisa.withdraw(200.0)                   // withdraw 200

}