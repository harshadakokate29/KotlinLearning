
fun evaluateScore(score: Int): String =
    if (score > 90) {
        "Excellent"
    } else if (score in 75..90) {
        "Good"
    } else if (score in 50..74) {
        "Pass"
    } else {
        "Fail"
    }

fun main() {
    print("Enter exam score (0–100): ")
    val score = readln().trim().toInt()
    val result = evaluateScore(score)
    println("Result: $result")
}