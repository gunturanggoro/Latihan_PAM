package id.ac.itera.laporkampus

import id.ac.itera.laporkampus.data.PenyimpananLaporan
import id.ac.itera.laporkampus.model.StatusLaporan
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking

fun main() = runBlocking {
    // Soal 2: id yang tidak ada -> TidakDitemukan
    println("id=99 -> " + PenyimpananLaporan.daftar.value.find { it.id == 99 })
    println("id=2  -> " + PenyimpananLaporan.daftar.value.find { it.id == 2 }?.status?.let { it::class.simpleName })

    // Soal 3: pantau id=2 sambil ubah status
    val job = launch {
        PenyimpananLaporan.daftar.collect { semua ->
            val l = semua.find { it.id == 2 }
            println("Detail id=2 status: ${l?.status?.let { s -> s::class.simpleName }}")
        }
    }
    delay(100)
    println(">> ubah status id=2 jadi Selesai")
    PenyimpananLaporan.ubahStatus(2, StatusLaporan.Selesai("2026-12-04"))
    delay(200)
    job.cancel()
}
