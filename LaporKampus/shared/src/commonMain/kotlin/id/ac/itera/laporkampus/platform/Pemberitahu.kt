package id.ac.itera.laporkampus.platform

// Kebutuhan notifikasi ditulis di commonMain sebagai interface. Implementasi
// asli diberikan dari titik masuk tiap platform; versi palsu dipakai di test.
interface Pemberitahu {
    fun tampilkan(judul: String, isi: String)
}
