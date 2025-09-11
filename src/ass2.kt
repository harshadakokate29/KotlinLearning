fun printLength(str: String?) {
    if (str != null) {
        println("Length: ${str.length}")
    } else {
        println("String is null")
    }
}

fun main() {
    val input1: String? = null
    val input2: String? = "Kotlin"

    printLength(input1)
    printLength(input2)
}