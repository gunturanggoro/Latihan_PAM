package id.ac.itera.laporkampus.data

import id.ac.itera.laporkampus.model.Laporan
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf

// Fake sumber data untuk test: cepat, bisa diatur gagal, bisa diperiksa.
class SumberUji : Sumber<Laporan> {
    val terkirim = mutableListOf<Laporan>()
    var gagal = false

    override suspend fun semua() = terkirim.toList()
    override suspend fun ambil(id: Int) = terkirim.first { it.id == id }
    override fun pantau(id: Int): Flow<Laporan> = flowOf(terkirim.first { it.id == id })
    override suspend fun kirim(baru: Laporan): Laporan {
        if (gagal) error("internet kampus mati")
        val hasil = baru.copy(id = terkirim.size + 1)
        terkirim += hasil
        return hasil
    }
}

class DrafUji : PenyimpanDraf {
    var isi: Pair<String, String>? = null

    override fun ambil() = isi
    override fun simpan(judul: String, lokasi: String) {
        isi = judul to lokasi
    }
    override fun hapus() {
        isi = null
    }
}