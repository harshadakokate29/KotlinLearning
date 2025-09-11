
class Person(val name: String, val age: Int) {

    // Secondary constructor: only name, default age = 18
    constructor(name: String) : this(name, 18)

    init {
        println("Person created: Name = $name, Age = $age")
    }
}

fun main() {
    val p1 = Person("Akshada", 22)
    val p2 = Person("Harshada")  // default age 18

    println("p1 -> ${p1.name}, ${p1.age}")
    println("p2 -> ${p2.name}, ${p2.age}")
}