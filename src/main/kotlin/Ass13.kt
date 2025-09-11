// Assignment 8
data class Students(val name: String, val age: Int, val company: String)

fun main() {
    // Immutable list
    val studentsList = listOf(
        Students("Amit", 21, "Infosys"),
        Students("Priya", 22, "TCS"),
        Students("Rohit", 23, "Wipro"),
        Students("Sneha", 24, "Capgemini"),
        Students("Vikas", 25, "TechM")
    )
    println("Immutable list: $studentsList")

    // studentList.add(...) ❌ Not possible (Immutable)

    // Mutable list
    val mutableNames = mutableListOf("Amit", "Priya", "Rohit", "Sneha", "Vikas")
    println("\nOriginal mutable list: $mutableNames")

    // Add 2 new names
    mutableNames.add("Karan")
    mutableNames.add("Meena")

    // Update at index 1
    mutableNames[1] = "Pooja"

    // Remove by value
    mutableNames.remove("Rohit")

    // Retrieve name at index 2
    println("Name at index 2: ${mutableNames[2]}")

    // Print using for loop
    println("\nUsing for loop:")
    for (name in mutableNames) println(name)

    // Print using iterator
    println("\nUsing iterator:")
    val itr = mutableNames.iterator()
    while (itr.hasNext()) println(itr.next())
}