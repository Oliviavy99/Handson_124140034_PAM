
// Hands-on 3: Sealed Class untuk State

// TODO 1: Membuat sealed class NetworkResult
sealed class NetworkResult {

    // TODO 2: State Loading
    object Loading : NetworkResult()

    // TODO 3: State Success
    data class Success(val data: String) : NetworkResult()

    // TODO 4: State Error
    data class Error(val message: String) : NetworkResult()
}

fun describe(result: NetworkResult): String {

    // TODO 5: Menangani semua state menggunakan when
    return when (result) {
        is NetworkResult.Loading -> "Sedang memuat..."
        is NetworkResult.Success -> "Berhasil: ${result.data}"
        is NetworkResult.Error -> "Gagal: ${result.message}"
    }
}

fun main() {
    println(describe(NetworkResult.Loading))
    println(describe(NetworkResult.Success("Data pengguna berhasil diambil")))
    println(describe(NetworkResult.Error("Koneksi terputus")))
}
