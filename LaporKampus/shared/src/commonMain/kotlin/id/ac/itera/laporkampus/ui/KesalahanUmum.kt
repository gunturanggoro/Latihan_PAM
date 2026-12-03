package id.ac.itera.laporkampus.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

// SALAH: komponen stateful menyimpan state sendiri.
// Pemanggil tidak bisa membaca, mengisi, atau mengosongkannya.
@Composable
fun KolomJudulStateful() {
    var teks by remember { mutableStateOf("") }
    OutlinedTextField(
        value = teks,
        onValueChange = { teks = it },
        label = { Text("Judul") }
    )
}

// SALAH: tombol Kosongkan di luar tidak bisa menghapus isi KolomJudulStateful,
// karena state-nya terkunci di dalam komponen.
@Composable
fun FormKesalahanUmum() {
    Column(
        modifier = Modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        KolomJudulStateful()
        OutlinedButton(onClick = { /* tidak bisa mengosongkan: state ada di dalam */ }) {
            Text("Kosongkan (tidak berfungsi)")
        }
    }
}
