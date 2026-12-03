package id.ac.itera.laporkampus.data

import id.ac.itera.laporkampus.model.Laporan
import id.ac.itera.laporkampus.model.StatusLaporan
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

// Terjemahan DTO jaringan -> model aplikasi.
fun TugasDto.keLaporan() = Laporan(
    id = id,
    judul = judul,
    lokasi = "GKU", // JSONPlaceholder tidak punya lokasi; placeholder
    fotoUrl = null,
    status = if (selesai) StatusLaporan.Selesai("Selesai") else StatusLaporan.Baru
)

class SumberLaporanJaringan(private val api: Api = Api()) : Sumber<Laporan> {
    override suspend fun semua(): List<Laporan> =
        api.getSemua().map { it.keLaporan() }

    override suspend fun ambil(id: Int): Laporan =
        api.getSatu(id).keLaporan()

    override fun pantau(id: Int): Flow<Laporan> = flow { emit(ambil(id)) }

    override suspend fun kirim(baru: Laporan): Laporan =
        api.post(TugasBaruDto(judul = baru.judul, selesai = false)).keLaporan()
}
