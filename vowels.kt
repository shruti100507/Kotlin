//Write a program to count the number of vowels in a string.
fun main() {
    print("Enter a string: ")
    val str = readln()

    var count = 0

    for (ch in str) {
        if (ch.lowercaseChar() in "aeiou") {
            count++
        }
    }

    println("Number of vowels: $count")
}