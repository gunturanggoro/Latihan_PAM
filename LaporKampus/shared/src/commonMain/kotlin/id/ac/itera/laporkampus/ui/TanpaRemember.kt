package id.ac.itera.laporkampus.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

// Soal 2: mutableStateOf TANPA remember.
// Setiap recomposition membuat objek state baru dengan nilai kosong,
// sehingga ketikan tidak pernah tertinggal.
@Composable
fun FormLaporanTanpaRemember() {
    var judul by mutableStateOf("")
    Column(modifier = Modifier.padding(16.dp)) {
        OutlinedTextField(
            value = judul,
            onValueChange = { judul = it },
            label = { Text("Judul") }
        )
        Text("${judul.length} dari 40 karakter")
    }
}
