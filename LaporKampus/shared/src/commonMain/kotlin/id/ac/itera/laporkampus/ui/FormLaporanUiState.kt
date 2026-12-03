package id.ac.itera.laporkampus.ui

data class FormLaporanUiState(
    val judul: String = "",
    val lokasi: String = "",
    val prioritas: Int = 3,
    val sedangMengirim: Boolean = false,
    val pesan: String? = null
) {
    // Aturan bisnis: judul minimal 3 huruf. Dihitung, tidak disimpan.
    val judulValid: Boolean
        get() = judul.trim().length >= 3

    val bisaKirim: Boolean
        get() = judulValid && lokasi.isNotBlank() && !sedangMengirim

    // Pesan galat judul, tampil hanya bila judul sudah diisi tapi kurang dari 3 huruf.
    val galatJudul: String?
        get() = if (judul.isNotEmpty() && !judulValid) "Judul minimal 3 huruf" else null
}
