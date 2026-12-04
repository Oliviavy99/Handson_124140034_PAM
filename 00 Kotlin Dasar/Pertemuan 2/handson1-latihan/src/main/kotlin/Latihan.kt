
// Hands-on 1: Class & Inheritance

// TODO 1: Menggunakan open agar class bisa diwariskan
open class Vehicle(val name: String, val maxSpeed: Int) {

    // TODO 2: Menggunakan open agar fungsi bisa di-override
    open fun describe(): String {
        return "$name dapat melaju hingga $maxSpeed km/h"
    }
}

// TODO 3: Class Car merupakan turunan dari Vehicle
class Car(name: String, val numberOfDoors: Int) : Vehicle(name, 180) {

    override fun describe(): String {
        return "${super.describe()} dan punya $numberOfDoors pintu"
    }
}

// TODO 4: Class Motorcycle merupakan turunan dari Vehicle
class Motorcycle(name: String, val hasSidecar: Boolean) : Vehicle(name, 220) {

    override fun describe(): String {
        val sidecarInfo = if (hasSidecar) "dengan sidecar" else "tanpa sidecar"
        return "${super.describe()} ($sidecarInfo)"
    }
}

fun main() {
    val vehicles = listOf<Vehicle>(
        // TODO 5: Membuat objek kendaraan
        Car("Toyota", numberOfDoors = 4),
        Motorcycle("Ninja", hasSidecar = false)
    )

    // Polymorphism
    vehicles.forEach {
        println(it.describe())
    }
}
