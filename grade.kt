//Create a grade calculator using 'when'. Input marks and output grade.
fun main() {
    print("Enter your marks: ")
    val marks = readln().toInt()

    val grade = when {
        marks >= 90 && marks <= 100 -> "A+"
        marks >= 80 -> "A"
        marks >= 70 -> "B"
        marks >= 60 -> "C"
        marks >= 50 -> "D"
        marks >= 40 -> "E"
        marks in 0..39 -> "F (Fail)"
        else -> "Invalid Marks"
    }

    println("Your Grade is: $grade")
}