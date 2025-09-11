class Student(val name: String, val roll: Int, val marks: Int) {
    fun calculateGrade(): String {
        return when {
            marks >= 75 -> "A"
            marks >= 60 -> "B"
            else -> "C"
        }
    }
}


fun main() {
    val s1 = Student("Amit", 101, 80)
    val s2 = Student("Sneha", 102, 67)
    val s3 = Student("Raj", 103, 50)

    val students = listOf(s1, s2, s3)
    for (s in students) {
        println("${s.name} (Roll: ${s.roll}) - Grade: ${s.calculateGrade()}")
    }
}