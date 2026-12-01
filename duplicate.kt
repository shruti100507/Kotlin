//Remove duplicates from a list.
fun main() {
    val list = mutableListOf(10, 20, 30, 20, 40, 10, 50)

    println("Original List: $list")

    val uniqueList = list.distinct()

    println("List after removing duplicates: $uniqueList")
}