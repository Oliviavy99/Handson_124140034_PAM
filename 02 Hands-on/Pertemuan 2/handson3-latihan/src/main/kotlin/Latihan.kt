import kotlinx.coroutines.*
import kotlinx.coroutines.flow.*

class CounterManager {

    // Menyimpan nilai counter dengan nilai awal 0
    private val _count = MutableStateFlow(0)

    // StateFlow agar nilai hanya bisa dibaca dari luar
    val count: StateFlow<Int> = _count

    fun increment() {
        _count.value++
    }

    fun decrement() {
        if (_count.value > 0) {
            _count.value--
        }
    }

    fun reset() {
        _count.value = 0
    }
}

fun main() = runBlocking {
    val counter = CounterManager()

    // Collect di background
    val job = launch {
        counter.count.collect {
            println("Count: $it")
        }
    }

    delay(100)
    counter.increment()
    delay(100)
    counter.increment()
    delay(100)
    counter.decrement()
    delay(100)
    counter.reset()
    delay(100)

    job.cancel()
}