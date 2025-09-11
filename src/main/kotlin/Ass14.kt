// Assignment 9
fun main() {
    // Mutable set
    val numSet = mutableSetOf(1, 2, 3, 4, 2, 3)
    println("Original Set: $numSet") // duplicate removed

    // Add elements
    numSet.add(5)
    numSet.add(6)

    // Update an element (remove old, add new)
    numSet.remove(1)
    numSet.add(10)

    // Remove element
    numSet.remove(3)

    // Print using for loop
    println("\nUsing for loop:")
    for (n in numSet) println(n)

    // Print using iterator
    println("\nUsing iterator:")
    val itr = numSet.iterator()
    while (itr.hasNext()) println(itr.next())
}