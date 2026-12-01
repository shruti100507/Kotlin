//Create a simple calculator using functions: add, subtract, multiply, divide.
fun add(a: Double, b: Double): Double {
    return a + b
}
fun subtract(a: Double, b: Double): Double {
    return a - b
}
fun multiply(a: Double, b: Double): Double {
    return a * b
}
fun divide(a: Double, b: Double): Double {
    return a / b
}
fun main() {
    print("Enter first number: ")
    val num1 = readln().toInt()
    print("Enter second number: ")
    val num2 = readln().toInt()
    println("Choose an operation:")
    println("1. Addition")
    println("2. Subtraction")
    println("3. Multiplication")
    println("4. Division")
    print("Enter your choice: ")
    val choice = readln().toInt()
    when (choice) {
        1 -> println("Result: ${add(num1, num2)}")
        2 -> println("Result: ${subtract(num1, num2)}")
        3 -> println("Result: ${multiply(num1, num2)}")
        4 -> {
            if (num2 != 0.0) {
                println("Result: ${divide(num1, num2)}")
            } else {
                println("Error: Division by zero is not allowed.")
            }
        }
        else -> println("Invalid choice!")
    }
}