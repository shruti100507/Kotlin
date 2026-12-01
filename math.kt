// Create a menu-driven program using 'when' to perform different math operations.
fun main() {
    print("Enter first number: ")
    val num1 = readln().toDouble()
    print("Enter second number: ")
    val num2 = readln().toDouble()
    println("\n----- MENU -----")
    println("1. Addition")
    println("2. Subtraction")
    println("3. Multiplication")
    println("4. Division")
    println("5. Modulus")
    print("Enter your choice: ")
    val choice = readln().toInt()
    when (choice) {
        1 -> println("Addition = ${num1 + num2}")
        2 -> println("Subtraction = ${num1 - num2}")
        3 -> println("Multiplication = ${num1 * num2}")
        4 -> {
            if (num2 != 0.0)
                println("Division = ${num1 / num2}")
            else
                println("Division by zero is not allowed.")
        }
        5 -> {
            if (num2 != 0.0)
                println("Modulus = ${num1 % num2}")
            else
                println("Modulus by zero is not allowed.")
        }
        else -> println("Invalid choice!")
    }
}