package id.ac.itera.laporkampus

import id.ac.itera.laporkampus.data.SumberLaporanPalsu
import id.ac.itera.laporkampus.model.StatusLaporan
import id.ac.itera.laporkampus.model.label
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.runBlocking
import kotlin.system.measureTimeMillis

fun main() = runBlocking {
    val aliran = SumberLaporanPalsu().pantau(7)

    println("== Soal 1: collect dua kali ==")
    val sekali = measureTimeMillis {
        aliran.collect { println(it.status.label()) }
    }
    println("collect #1 selesai: $sekali ms")

    val kedua = measureTimeMillis {
        aliran.collect { println(it.status.label()) }
    }
    println("collect #2 selesai: $kedua ms")

    println("== Soal 2: rantai operator (urutan benar) ==")
    aliran
        .filter { it.status !is StatusLaporan.Baru }
        .map { it.status.label() }
        .collect { println("Notifikasi: $it") }
}
