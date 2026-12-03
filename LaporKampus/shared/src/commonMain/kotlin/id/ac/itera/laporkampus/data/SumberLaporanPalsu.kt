package id.ac.itera.laporkampus.data

import id.ac.itera.laporkampus.model.Laporan
import id.ac.itera.laporkampus.model.StatusLaporan
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.flow

fun contohLaporan(id: Int): Laporan = Laporan(id, "Proyektor mati", "GKU 1 R201", null)

class SumberLaporanPalsu : Sumber<Laporan> {
    private val daftar = MutableStateFlow(listOf(contohLaporan(1), contohLaporan(2)))

    override suspend fun semua(): List<Laporan> {
        delay(500)
        return daftar.value
    }

    override suspend fun ambil(id: Int): Laporan {
        delay(1000)
        return contohLaporan(id)
    }

    override fun pantau(id: Int): Flow<Laporan> = flow {
        val awal = contohLaporan(id)
        emit(awal)
        delay(1500)
        emit(awal.copy(status = StatusLaporan.Diproses("Pak Joko")))
        delay(2000)
        emit(awal.copy(status = StatusLaporan.Selesai("Lampu proyektor diganti")))
    }

    override suspend fun kirim(baru: Laporan): Laporan {
        val tersimpan = baru.copy(id = daftar.value.size + 1)
        daftar.value = daftar.value + tersimpan
        return tersimpan
    }
}
