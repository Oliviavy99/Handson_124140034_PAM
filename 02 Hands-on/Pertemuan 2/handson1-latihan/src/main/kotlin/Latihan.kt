import kotlinx.coroutines.*

// Hands-on 1: Coroutines Dasar
// Tugas: Ambil data dari 2 sumber secara PARALEL menggunakan async/await,
// lalu gabungkan hasilnya. Total waktu eksekusi harus < 2 detik (bukan ~1800ms
// yang akan terjadi jika dijalankan secara sequential).

suspend fun fetchUserProfile(userId: String): String {
    delay(1000) // Simulasi network delay
    return "User: John Doe"
}

suspend fun fetchUserPosts(userId: String): List<String> {
    delay(1500)
    return listOf("Post 1", "Post 2", "Post 3")
}

fun main() = runBlocking {

    println("MENJALANKAN SECARA PARALEL")

    val parallelStart = System.currentTimeMillis()

    val profile = async { fetchUserProfile("1") }
    val posts = async { fetchUserPosts("1") }

    val hasilProfile = profile.await()
    val hasilPosts = posts.await()

    println("Hasil gabungan:")
    println(hasilProfile)
    println(hasilPosts)

    val parallelEnd = System.currentTimeMillis()
    println("Waktu paralel: ${parallelEnd - parallelStart}ms")

    println("\nMENJALANKAN SECARA BERURUTAN")

    val sequentialStart = System.currentTimeMillis()

    val profile2 = fetchUserProfile("1")
    val posts2 = fetchUserPosts("1")

    println(profile2)
    println(posts2)

    val sequentialEnd = System.currentTimeMillis()
    println("Waktu berurutan: ${sequentialEnd - sequentialStart}ms")
}