package id.ac.itera.laporkampus.platform

// Versi palsu untuk pengujian: tidak menampilkan notifikasi sungguhan,
// hanya menyimpan setiap pesan ke list agar bisa diperiksa di unit test.
class PemberitahuPalsu : Pemberitahu {
    val pesan: MutableList<String> = mutableListOf()

    override fun tampilkan(judul: String, isi: String) {
        pesan.add("$judul: $isi")
    }
}
