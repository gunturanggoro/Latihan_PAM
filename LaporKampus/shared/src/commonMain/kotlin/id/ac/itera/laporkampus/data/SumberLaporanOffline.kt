package id.ac.itera.laporkampus.data

import app.cash.sqldelight.coroutines.asFlow
import app.cash.sqldelight.coroutines.mapToList
import id.ac.itera.laporkampus.db.LaporKampusDatabase
import id.ac.itera.laporkampus.model.Laporan
import id.ac.itera.laporkampus.model.StatusLaporan
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

// Offline-first: layar membaca dari database, jaringan hanya menyegarkan isi database.
// Status disimpan sebagai teks; petugas null untuk status yang tidak butuh nama.
class SumberLaporanOffline(
    private val db: LaporKampusDatabase,
    private val api: Api = Api()
) {
    fun pantauSemua(): Flow<List<Laporan>> =
        db.laporanQueries.semua()
            .asFlow()
            .mapToList(Dispatchers.Default)
            .map { daftar -> daftar.map { it.keLaporan() } }

    suspend fun segarkan() {
        // Ambil dulu dari server; kalau gagal, exception keluar sebelum database disentuh.
        val dariServer = api.getSemua().map { it.keLaporan() }
        db.transaction {
            db.laporanQueries.hapusSemua()
            dariServer.forEach {
                db.laporanQueries.simpan(
                    it.id.toLong(), it.judul, it.lokasi, it.fotoUrl, statusKeTeks(it.status)
                )
            }
        }
    }
}

private fun statusKeTeks(status: StatusLaporan): String = when (status) {
    is StatusLaporan.Baru -> "Baru"
    is StatusLaporan.Diproses -> "Diproses"
    is StatusLaporan.Selesai -> "Selesai"
    is StatusLaporan.Ditolak -> "Ditolak"
}

private fun id.ac.itera.laporkampus.db.LaporanLokal.keLaporan() = Laporan(
    id = id.toInt(),
    judul = judul,
    lokasi = lokasi,
    fotoUrl = fotoUrl,
    status = when (status) {
        "Diproses" -> StatusLaporan.Diproses("Petugas")
        "Selesai" -> StatusLaporan.Selesai("Selesai")
        "Ditolak" -> StatusLaporan.Ditolak("Ditolak")
        else -> StatusLaporan.Baru
    }
)
