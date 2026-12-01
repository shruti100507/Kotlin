//Write a function that returns the factorial of a number.
fun factorial(num: Int): Long {
    var fact = 1L

    for (i in 1..num) {
        fact *= i
    }

    return fact
}

fun main() {
    print("Enter a number: ")
    val num = readln().toInt()

    if (num < 0) {
        println("Factorial is not defined for negative numbers.")
    } else {
        println("Factorial of $num is: ${factorial(num)}")
    }
}