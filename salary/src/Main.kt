//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
print(" enter the salary ")
    var salary = readLine()!!.toDouble()

    if( salary <= 10000)
    {
        salary *= 0.4
    }
    else if( salary <= 20000)
    {
        salary *= 0.6
    }
    else{
        salary *= 0.8
    }
    print("your salary is $salary")
}