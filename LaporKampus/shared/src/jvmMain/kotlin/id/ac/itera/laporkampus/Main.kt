package id.ac.itera.laporkampus

import id.ac.itera.laporkampus.db.DatabaseDriverFactory
import id.ac.itera.laporkampus.db.LaporKampusDatabase

fun main() {
    val database = LaporKampusDatabase(DatabaseDriverFactory().createDriver())
    val queries = database.laporanQueries

    queries.hapusSemua()
    queries.simpan(1L, "Pintu macet", "GKU 2 R305", null, "Baru")
    queries.simpan(2L, "Lampu mati", "Lab RB", null, "Diproses")

    val hasil = queries.semua().executeAsList()
    println("Jumlah laporan: ${hasil.size}")
    hasil.forEach { println(it) }
}
