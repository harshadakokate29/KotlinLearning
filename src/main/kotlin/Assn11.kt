
class Personal(val name: String, val age: Int) {

    init {
        println("Welcome, $name!")
    }

    fun displayInfo() {
        println("Name: $name, Age: $age")
    }
}

fun main() {
    val p = Personal("Harshada", 22)
    p.displayInfo()
}