//Reverse a given string using a function.
fun reverseString(str: String): String {
    return str.reversed()
}

fun main() {
    print("Enter a string: ")
    val str = readln()

    val result = reverseString(str)

    println("Reversed string: $result")
}