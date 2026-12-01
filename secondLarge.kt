// Find the second largest element in a list.
fun main() {
    val list = listOf(10, 25, 30, 45, 20, 40)

    val secondLargest = list.distinct().sortedDescending().getOrNull(1)

    println("Original List: $list")
    println("Second largest element = $secondLargest")
}