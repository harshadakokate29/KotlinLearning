// Assignment 7
class Persons(val name: String, val age: Int) {
    init {
        println("Welcome $name!")
    }

    fun displayInfo() {
        println("Person -> Name: $name, Age: $age")
    }
}

class Employee(val name: String, val employeeId: Int) {
    constructor(name: String) : this(name, 0)

    fun showDetails() {
        println("Employee -> Name: $name, ID: $employeeId")
    }
}

class Cars(val model: String) {
    var year: Int = 0

    constructor(model: String, year: Int) : this(model) {
        this.year = year
    }

    init {
        println("Car object created: $model")
    }

    fun showCar() {
        println("Car -> Model: $model, Year: $year")
    }
}

fun main() {
    // Person object
    val persons = Persons("Harshada", 22)
    persons.displayInfo()

    // Employee objects
    val emp1 = Employee("Amit", 101)
    val emp2 = Employee("Priya") // secondary constructor
    emp1.showDetails()
    emp2.showDetails()

    // Car objects
    val cars1 = Cars("Suzuki", 2021)
    val cars2 = Cars("Honda") // secondary constructor
    cars1.showCar()
    cars2.showCar()
}