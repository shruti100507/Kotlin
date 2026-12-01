//Write a function to find the largest of three numbers.
fun largest(a: Int, b: Int, c: Int): Int {
    if (a >= b && a >= c) {
        return a
    } else if (b >= a && b >= c) {
        return b
    } else {
        return c
    }
}

fun main() {
    print("Enter three numbers: ")

    val a = readln().toInt()
    val b = readln().toInt()
    val c = readln().toInt()

    val result = largest(a, b, c)

    println("The largest number is: $result")
}