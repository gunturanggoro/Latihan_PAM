package id.ac.itera.laporkampus.data

import id.ac.itera.laporkampus.db.DrafQueries

// Draf dibungkus di balik interface kecil supaya FormLaporanViewModel bisa
// diuji di commonTest tanpa SQLDelight (lihat Modul 10).
interface PenyimpanDraf {
    fun ambil(): Pair<String, String>?
    fun simpan(judul: String, lokasi: String)
    fun hapus()
}

class DrafSqlDelight(private val q: DrafQueries) : PenyimpanDraf {
    override fun ambil(): Pair<String, String>? =
        q.ambilDraf().executeAsOneOrNull()?.let { it.judul to it.lokasi }

    override fun simpan(judul: String, lokasi: String) {
        q.simpanDraf(judul, lokasi)
    }

    override fun hapus() {
        q.hapusDraf()
    }
}