import kotlinx.coroutines.*
import kotlinx.coroutines.flow.*
import kotlin.random.Random

// Hands-on 2: Flow dengan Operators
// Simulasi sensor suhu

fun temperatureSensor(): Flow<Int> = flow {
    repeat(10) {
        delay(500)
        val temp = Random.nextInt(20, 40)
        emit(temp)
    }
}

fun main() = runBlocking {

    temperatureSensor()
        .filter { suhu -> suhu > 30 }
        .map { suhu ->
            "⚠️ WARNING: Suhu tinggi terdeteksi: ${suhu}°C"
        }
        .collect { warning ->
            println(warning)
        }
}