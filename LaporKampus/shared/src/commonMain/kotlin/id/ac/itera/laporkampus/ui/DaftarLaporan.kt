package id.ac.itera.laporkampus.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import id.ac.itera.laporkampus.model.Laporan
import id.ac.itera.laporkampus.model.StatusLaporan

fun belumSelesaiTerbaru(semua: List<Laporan>): List<Laporan> =
    semua
        .filter { it.status !is StatusLaporan.Selesai }
        .sortedByDescending { it.id }

@Composable
fun DaftarLaporan(
    semua: List<Laporan>,
    onPilih: (Laporan) -> Unit = {}
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(semua, key = { it.id }) { laporan ->
            KartuLaporan(laporan, onKlik = { onPilih(laporan) })
        }
    }
}

@Composable
fun DaftarLaporanColumn(
    semua: List<Laporan>,
    onPilih: (Laporan) -> Unit = {}
) {
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        semua.forEach { laporan ->
            KartuLaporan(laporan, onKlik = { onPilih(laporan) })
        }
    }
}

fun duaRatusLaporan(): List<Laporan> = List(200) { i ->
    contohLaporanDaftar[i % contohLaporanDaftar.size].copy(
        id = i,
        judul = "Laporan ke-$i",
        lokasi = "GKU ${i % 3 + 1}"
    )
}
