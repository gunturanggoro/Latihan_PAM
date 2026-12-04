package id.ac.itera.laporkampus.ui

import kotlin.test.Test
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class FormLaporanUiStateTest {

    @Test
    fun formKosongTidakBisaKirim() {
        val state = FormLaporanUiState()
        assertFalse(state.bisaKirim)
    }

    @Test
    fun lokasiHanyaSpasiTidakBisaKirim() {
        val state = FormLaporanUiState(judul = "AC mati", lokasi = "   ")
        assertFalse(state.bisaKirim)
    }

    @Test
    fun judulDanLokasiTerisiBisaKirim() {
        val state = FormLaporanUiState(judul = "AC mati", lokasi = "GKU 1 R201")
        assertTrue(state.bisaKirim)
    }

    @Test
    fun sedangMengirimTidakBisaKirimLagi() {
        val state = FormLaporanUiState(
            judul = "AC mati",
            lokasi = "GKU 1 R201",
            sedangMengirim = true
        )
        assertFalse(state.bisaKirim)
    }
}