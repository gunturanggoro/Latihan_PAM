package id.ac.itera.laporkampus.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

// Soal 4: tiga gaya penulisan state yang sama maknanya.

// Gaya 1: by + mutableStateOf (paling ringkas).
@Composable
fun StateGaya1() {
    var judul by remember { mutableStateOf("") }
    OutlinedTextField(
        value = judul,
        onValueChange = { judul = it },
        label = { Text("Gaya 1: by") }
    )
}

// Gaya 2: val + mutableStateOf, ubah lewat .value.
@Composable
fun StateGaya2() {
    val judul = remember { mutableStateOf("") }
    OutlinedTextField(
        value = judul.value,
        onValueChange = { judul.value = it },
        label = { Text("Gaya 2: .value") }
    )
}

// Gaya 3: destructuring menjadi (nilai, setter), mirip gaya React.
@Composable
fun StateGaya3() {
    val (judul, setJudul) = remember { mutableStateOf("") }
    OutlinedTextField(
        value = judul,
        onValueChange = { setJudul(it) },
        label = { Text("Gaya 3: setter") }
    )
}
