//Count frequency of each element in a list.
fun main() {
    val list = listOf(10, 20, 10, 30, 20, 10, 40)

    val frequency = list.groupingBy { it }.eachCount()

    println("Original List: $list")
    println("Frequency of each element:")

    for ((element, count) in frequency) {
        println("$element occurs $count times")
    }
}
