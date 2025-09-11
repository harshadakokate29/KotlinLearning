// Assignment 10
fun main() {
    // Immutable Map
    val countryMap = mapOf(
        "India" to "Delhi",
        "USA" to "Washington",
        "Japan" to "Tokyo"
    )
    println("Immutable Map: $countryMap")

    // countryMap["Germany"] = "Berlin" ❌ Not possible (Immutable)

    // Mutable Map
    val mutableCountryMap = mutableMapOf(
        "India" to "Delhi",
        "USA" to "Washington",
        "Japan" to "Tokyo"
    )

    // Add 2 entries
    mutableCountryMap["Germany"] = "Berlin"
    mutableCountryMap["France"] = "Paris"

    // Update capital
    mutableCountryMap["India"] = "New Delhi"

    // Remove entry
    mutableCountryMap.remove("Japan")

    // Retrieve & print
    println("Capital of USA: ${mutableCountryMap["USA"]}")

    // Print using for loop
    println("\nUsing for loop:")
    for ((country, capital) in mutableCountryMap) {
        println("$country -> $capital")
    }

    // Print using iterator
    println("\nUsing iterator:")
    val itr = mutableCountryMap.entries.iterator()
    while (itr.hasNext()) {
        val entry = itr.next()
        println("${entry.key} -> ${entry.value}")
    }
}