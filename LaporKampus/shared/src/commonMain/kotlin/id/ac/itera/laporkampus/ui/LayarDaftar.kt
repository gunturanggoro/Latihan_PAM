package id.ac.itera.laporkampus.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import id.ac.itera.laporkampus.model.Laporan
import id.ac.itera.laporkampus.model.StatusLaporan

val contohLaporanDaftar = listOf(
    Laporan(1, "Proyektor mati", "GKU 1 R201", null),
    Laporan(2, "AC mati", "GKU 2 R305", null, StatusLaporan.Diproses("Pak Joko")),
    Laporan(3, "Keran bocor", "Perpustakaan", null, StatusLaporan.Selesai("Keran diganti"))
)

enum class SusunanDaftar { SpacedBy, SpaceBetween, Center }

@Composable
fun LayarDaftar(
    semua: List<Laporan>,
    susunan: SusunanDaftar = SusunanDaftar.SpacedBy
) {
    val arrangement = when (susunan) {
        SusunanDaftar.SpacedBy -> Arrangement.spacedBy(12.dp)
        SusunanDaftar.SpaceBetween -> Arrangement.SpaceBetween
        SusunanDaftar.Center -> Arrangement.Center
    }
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = arrangement
    ) {
        Text("LaporKampus", fontSize = 28.sp)
        Text("${semua.size} laporan aktif", color = Color.Gray)
        semua.take(3).forEach { Text(it.judul) }
    }
}
