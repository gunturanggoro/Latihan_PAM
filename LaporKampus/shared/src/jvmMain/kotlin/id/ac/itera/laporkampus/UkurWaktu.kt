package id.ac.itera.laporkampus

import id.ac.itera.laporkampus.data.ambilLaporan
import id.ac.itera.laporkampus.data.ambilRiwayat
import kotlinx.coroutines.async
import kotlinx.coroutines.runBlocking
import kotlin.system.measureTimeMillis

fun main() = runBlocking {
    val bersamaan = measureTimeMillis {
        val laporan = async { ambilLaporan(7) }
        val riwayat = async { ambilRiwayat(7) }
        laporan.await()
        riwayat.await()
    }
    val berurutan = measureTimeMillis {
        ambilLaporan(7)
        ambilRiwayat(7)
    }
    println("Bersamaan: $bersamaan ms")
    println("Berurutan: $berurutan ms")
}
