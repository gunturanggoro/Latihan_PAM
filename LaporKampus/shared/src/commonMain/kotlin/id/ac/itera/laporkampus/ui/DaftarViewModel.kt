package id.ac.itera.laporkampus.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import id.ac.itera.laporkampus.data.Sumber
import id.ac.itera.laporkampus.data.SumberLaporanJaringan
import id.ac.itera.laporkampus.data.pesanUntuk
import id.ac.itera.laporkampus.model.Laporan
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

// Tiga keadaan + keadaan keempat Kosong (untuk tantangan soal 4).
sealed class DaftarUiState {
    data object Memuat : DaftarUiState()
    data class Sukses(val daftar: List<Laporan>) : DaftarUiState()
    data object Kosong : DaftarUiState()
    data class Galat(val pesan: String) : DaftarUiState()
}

class DaftarViewModel(
    private val sumber: Sumber<Laporan> = SumberLaporanJaringan()
) : ViewModel() {
    private val _uiState = MutableStateFlow<DaftarUiState>(DaftarUiState.Memuat)
    val uiState: StateFlow<DaftarUiState> = _uiState.asStateFlow()

    fun muat() {
        viewModelScope.launch {
            _uiState.value = DaftarUiState.Memuat
            try {
                val data = sumber.semua()
                _uiState.value = if (data.isEmpty()) DaftarUiState.Kosong else DaftarUiState.Sukses(data)
            } catch (e: Exception) {
                _uiState.value = DaftarUiState.Galat(pesanUntuk(e))
            }
        }
    }
}
