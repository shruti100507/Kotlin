//Write a kotlin program to check whether the number is even or odd 
fun main() {
    print("Enter a number: ")
    val num = readln().toInt()

    if (num % 2 == 0) {
        println("$num is an Even number")
    } else {
        println("$num is an Odd number")
    }
}