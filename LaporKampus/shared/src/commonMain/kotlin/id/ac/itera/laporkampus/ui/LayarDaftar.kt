package id.ac.itera.laporkampus.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun LayarDaftar(
    bukaDetail: (Int) -> Unit,
    bukaForm: () -> Unit,
    vm: DaftarViewModel = viewModel { DaftarViewModel() }
) {
    val state by vm.uiState.collectAsState()

    LaunchedEffect(Unit) { vm.muat() }

    Scaffold(
        floatingActionButton = {
            FloatingActionButton(onClick = bukaForm) {
                Icon(Icons.Default.Add, contentDescription = "Buat laporan")
            }
        }
    ) { padding ->
        Column(Modifier.padding(padding).fillMaxSize()) {
            Text("LaporKampus", fontSize = 28.sp, modifier = Modifier.padding(16.dp))
            when (val s = state) {
                DaftarUiState.Memuat -> CircularProgressIndicator(Modifier.padding(16.dp))
                DaftarUiState.Kosong -> Text("Belum ada laporan", Modifier.padding(16.dp))
                is DaftarUiState.Galat -> Column(
                    Modifier.padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(s.pesan)
                    Button(onClick = { vm.muat() }) { Text("Coba Lagi") }
                }
                is DaftarUiState.Sukses ->
                    DaftarLaporan(s.daftar, onPilih = { bukaDetail(it.id) })
            }
        }
    }
}
