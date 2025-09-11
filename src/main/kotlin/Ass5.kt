class Car(
    var make: String,
    var model: String,
    var year: Int,
    var mileage: Double
) {
    fun details() {
        println("Car Details:")
        println("Make: $make")
        println("Model: $model")
        println("Year: $year")
        println("Mileage: $mileage km")
    }

    fun drive(miles: Double) {
        mileage += miles
        println("Driven for $miles km.")
    }
}

fun main() {
    val myCar = Car("Toyota", "Corolla", 2021, 12000.0)
    myCar.details()
    myCar.drive(150.0)
    myCar.details()
}

