//Write a function to check if a number is a palindrome.
fun isPalindrome(num: Int): Boolean {
    var original = num
    var reversed = 0

    while (original > 0) {
        val digit = original % 10
        reversed = reversed * 10 + digit
        original /= 10
    }

    return num == reversed
}

fun main() {
    print("Enter a number: ")
    val num = readln().toInt()

    if (isPalindrome(num)) {
        println("$num is a Palindrome number")
    } else {
        println("$num is not a Palindrome number")
    }
}