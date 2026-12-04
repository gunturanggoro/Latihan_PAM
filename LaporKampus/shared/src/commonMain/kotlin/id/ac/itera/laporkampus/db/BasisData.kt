package id.ac.itera.laporkampus.db

import id.ac.itera.laporkampus.data.SumberLaporanOffline

// Penyimpan satu database aplikasi. Diinisialisasi sekali per platform (Android/desktop/iOS)
// dengan driver yang sesuai, lalu dipakai bersama oleh ViewModel.
object BasisData {
    private var database: LaporKampusDatabase? = null

    fun pasang(db: LaporKampusDatabase) { database = db }

    fun ambil(): LaporKampusDatabase =
        requireNotNull(database) { "BasisData belum dipasang. Panggil BasisData.pasang() di entry point." }
}

fun sumberOffline(): SumberLaporanOffline = SumberLaporanOffline(BasisData.ambil())
