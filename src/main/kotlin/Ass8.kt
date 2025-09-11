
fun runCountdown(start: Int = 10) {
    var n = start
    while (n >= 1) {
        println(n)
        n--
    }
    println("Blast off!\n")
}

fun main() {
    var again: String
    do {
        runCountdown(10)
        print("Restart countdown? (yes/no): ")
        again = readln().trim().lowercase()
    } while (again == "yes" || again == "y")
    println("Done.")
}