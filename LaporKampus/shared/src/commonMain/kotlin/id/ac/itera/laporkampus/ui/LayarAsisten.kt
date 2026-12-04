package id.ac.itera.laporkampus.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun LayarAsisten(
    vm: AsistenViewModel = viewModel { AsistenViewModel() }
) {
    val state by vm.ui.collectAsState()
    var deskripsi by rememberSaveable { mutableStateOf("") }
    var pesanPakai by rememberSaveable { mutableStateOf<String?>(null) }

    Column(
        Modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Asisten Laporan", fontSize = 24.sp)
        Text("Ceritakan kerusakan. AI menyarankan kategori, gedung, dan urgensi. Kamu tetap yang memutuskan.")

        OutlinedTextField(
            value = deskripsi,
            onValueChange = {
                deskripsi = it
                pesanPakai = null
            },
            label = { Text("Deskripsi kerusakan") },
            modifier = Modifier.fillMaxWidth(),
            minLines = 3
        )

        Button(
            onClick = { vm.minta(deskripsi) },
            enabled = deskripsi.isNotBlank() && state != AsistenUiState.Memuat
        ) {
            Text(if (state == AsistenUiState.Memuat) "Meminta saran..." else "Minta saran")
        }

        pesanPakai?.let { Text(it) }

        when (val s = state) {
            AsistenUiState.Kosong -> Unit
            AsistenUiState.Memuat -> CircularProgressIndicator()
            is AsistenUiState.Saran -> KartuSaran(
                saran = s.isi,
                onPakai = {
                    pesanPakai = "Saran dipakai. Ubah bila perlu, lalu kirim laporan sendiri."
                    vm.abaikan()
                },
                onAbaikan = { vm.abaikan() }
            )
            is AsistenUiState.Gagal -> Text(s.pesan, color = Color(0xFF8C1515))
        }
    }
}