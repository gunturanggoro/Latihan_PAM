package id.ac.itera.laporkampus.data

fun artiStatus(kode: Int): String = when (kode) {
    in 200..299 -> "Sukses: permintaan berhasil diproses"
    in 300..399 -> "Alih rute: sumber dipindahkan atau dialihkan"
    in 400..499 -> "Kesalahan klien: permintaan tidak valid atau tidak ditemukan"
    in 500..599 -> "Kesalahan server: server gagal memproses"
    else -> "Kode status tidak dikenali"
}
