package id.ac.itera.laporkampus.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import id.ac.itera.laporkampus.db.sumberOffline

@Composable
fun LayarDaftar(
    bukaDetail: (Int) -> Unit,
    bukaForm: () -> Unit,
    bukaAsisten: () -> Unit = {},
    vm: DaftarViewModel = viewModel { DaftarViewModel(sumberOffline()) }
) {
    val laporan by vm.laporan.collectAsState()
    val pesan by vm.pesan.collectAsState()

    LaunchedEffect(Unit) { vm.segarkan() }

    Scaffold(
        floatingActionButton = {
            FloatingActionButton(onClick = bukaForm) {
                Icon(Icons.Default.Add, contentDescription = "Buat laporan")
            }
        }
    ) { padding ->
        Column(Modifier.padding(padding).fillMaxSize()) {
            Row(
                Modifier.fillMaxWidth().padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("LaporKampus", fontSize = 28.sp, modifier = Modifier.weight(1f))
                TextButton(onClick = bukaAsisten) { Text("Asisten") }
            }
            pesan?.let { teks ->
                Row(
                    Modifier.fillMaxWidth().background(Color(0xFFF6EDCF)).padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(teks, Modifier.weight(1f))
                    TextButton(onClick = { vm.segarkan() }) { Text("Coba lagi") }
                }
            }
            if (laporan.isEmpty() && pesan == null) {
                Text("Belum ada laporan", Modifier.padding(16.dp))
            } else {
                DaftarLaporan(laporan, onPilih = { bukaDetail(it.id) })
            }
        }
    }
}
