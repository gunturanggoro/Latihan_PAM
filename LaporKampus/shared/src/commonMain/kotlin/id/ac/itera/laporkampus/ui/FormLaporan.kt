package id.ac.itera.laporkampus.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

// Soal 1: versi variabel biasa (TIDAK memicu recomposition).
// Ketik "AC" di emulator: konsol mencetak tiap huruf, tetapi layar tetap kosong.
@Composable
fun FormLaporanBiasa() {
    var judul = ""
    Column(modifier = Modifier.padding(16.dp)) {
        OutlinedTextField(
            value = judul,
            onValueChange = {
                judul = it
                println(it)
            },
            label = { Text("Judul") }
        )
        Text("${judul.length} dari 40 karakter")
    }
}

// Soal 2: versi benar dengan remember + mutableStateOf.
@Composable
fun FormLaporanRemember() {
    var judul by remember { mutableStateOf("") }
    Column(modifier = Modifier.padding(16.dp)) {
        OutlinedTextField(
            value = judul,
            onValueChange = { judul = it },
            label = { Text("Judul") }
        )
        Text("${judul.length} dari 40 karakter")
    }
}

// Soal 3: versi rememberSaveable — bertahan saat layar diputar.
@Composable
fun FormLaporanSaveable() {
    var judul by rememberSaveable { mutableStateOf("") }
    Column(modifier = Modifier.padding(16.dp)) {
        OutlinedTextField(
            value = judul,
            onValueChange = { judul = it },
            label = { Text("Judul") }
        )
        Text("${judul.length} dari 40 karakter")
    }
}

// Bagian 2: state hoisting dengan KolomTeks stateless.
// FormLaporan satu-satunya pemilik state (judul, lokasi, deskripsi).
// State turun lewat parameter; event naik lewat onValueChange.
@Composable
fun FormLaporan() {
    var judul by remember { mutableStateOf("") }
    var lokasi by remember { mutableStateOf("") }
    var deskripsi by remember { mutableStateOf("") }

    Column(
        modifier = Modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        KolomTeks("Judul", judul) { judul = it }
        KolomTeks("Lokasi", lokasi) { lokasi = it }
        KolomTeks("Deskripsi", deskripsi) { deskripsi = it }

        Text("Pratinjau: $judul di $lokasi")
        Text(deskripsi)

        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Button(onClick = { /* Modul 4 Langkah 8: kirim ke ViewModel */ }, modifier = Modifier.fillMaxWidth(0.5f)) {
                Text("Kirim")
            }
            OutlinedButton(
                onClick = {
                    judul = ""
                    lokasi = ""
                    deskripsi = ""
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Kosongkan")
            }
        }
    }
}
