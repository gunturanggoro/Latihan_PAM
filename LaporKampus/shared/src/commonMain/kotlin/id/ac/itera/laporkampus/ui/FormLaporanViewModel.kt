package id.ac.itera.laporkampus.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import id.ac.itera.laporkampus.data.PenyimpananLaporan
import id.ac.itera.laporkampus.data.Sumber
import id.ac.itera.laporkampus.data.SumberLaporanPalsu
import id.ac.itera.laporkampus.data.pesanUntuk
import id.ac.itera.laporkampus.model.Laporan
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class FormLaporanViewModel(
    private val sumber: Sumber<Laporan> = SumberLaporanPalsu()
) : ViewModel() {
    private val _uiState = MutableStateFlow(FormLaporanUiState())
    val uiState = _uiState.asStateFlow()

    fun ubahJudul(teks: String) =
        _uiState.update { it.copy(judul = teks.take(40)) }

    fun ubahLokasi(teks: String) =
        _uiState.update { it.copy(lokasi = teks) }

    fun kirim() {
        if (!_uiState.value.bisaKirim) return
        viewModelScope.launch {
            _uiState.update { it.copy(sedangMengirim = true) }
            try {
                val state = _uiState.value
                val tersimpan = sumber.kirim(
                    Laporan(id = 0, judul = state.judul, lokasi = state.lokasi, fotoUrl = null)
                )
                PenyimpananLaporan.tambah(tersimpan.judul, tersimpan.lokasi)
                _uiState.value = FormLaporanUiState(pesan = "Laporan terkirim")
            } catch (e: Exception) {
                _uiState.update { it.copy(sedangMengirim = false, pesan = pesanUntuk(e)) }
            }
        }
    }
}
