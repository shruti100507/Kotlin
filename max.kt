//Find the maximum element in a list.
fun main() {
    print("Enter the number of elements: ")
    val n = readln().toInt()

    val list = mutableListOf<Int>()

    println("Enter $n elements:")

    for (i in 0 until n) {
        list.add(readln().toInt())
    }

    val max = list.maxOrNull()

    println("Maximum element = $max")
}