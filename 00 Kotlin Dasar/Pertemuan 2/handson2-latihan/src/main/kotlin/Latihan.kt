
// Hands-on 2: Interface & Data Class

// TODO 1: Membuat interface Payable
interface Payable {
    fun calculateSalary(): Double
}

// TODO 2: Membuat data class Employee dan implementasi Payable
data class Employee(
    val name: String,
    val baseSalary: Double,
    val bonus: Double
) : Payable {

    // TODO 3: Menghitung total gaji
    override fun calculateSalary(): Double {
        return baseSalary + bonus
    }
}

fun main() {
    val alice = Employee(
        "Alice",
        baseSalary = 5_000_000.0,
        bonus = 500_000.0
    )

    // TODO 4: Menggunakan copy() untuk membuat Bob
    val bob = alice.copy(name = "Bob")

    println("Gaji ${alice.name}: ${alice.calculateSalary()}")
    println("Gaji ${bob.name}: ${bob.calculateSalary()}")

    // TODO 5: Membuat objek dengan data identik
    val aliceDuplicate = alice.copy()

    println("alice == aliceDuplicate? ${alice == aliceDuplicate}")

    // Menampilkan isi objek
    println(alice)
}
