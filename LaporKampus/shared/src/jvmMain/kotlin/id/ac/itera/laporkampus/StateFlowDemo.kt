package id.ac.itera.laporkampus

import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking

fun main() = runBlocking {
    println("== Versi modul: AC, AC (sama), AC mati ==")
    run {
        val state = MutableStateFlow("")
        val ui = launch { state.collect { println("UI menggambar: '$it'") } }
        delay(100); state.value = "AC"
        delay(100); state.value = "AC"
        delay(100); state.value = "AC mati"
        delay(100); ui.cancel()
    }

    println("== Urutan diubah: AC mati, AC, AC (sama) ==")
    run {
        val state = MutableStateFlow("")
        val ui = launch { state.collect { println("UI menggambar: '$it'") } }
        delay(100); state.value = "AC mati"
        delay(100); state.value = "AC"
        delay(100); state.value = "AC"
        delay(100); ui.cancel()
    }
}
