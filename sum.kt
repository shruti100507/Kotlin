//Find the sum of elements in an array.
fun main() {
    print("Enter the number of elements: ")
    val n = readln().toInt()

    val arr = IntArray(n)
    var sum = 0

    println("Enter $n elements:")

    for (i in 0 until n) {
        arr[i] = readln().toInt()
        sum += arr[i]
    }

    println("Sum of array elements = $sum")
}