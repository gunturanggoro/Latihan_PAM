package id.ac.itera.laporkampus.ui

import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable

// Komponen stateless: hanya menerima nilai dan melaporkan ketikan lewat onValueChange.
// Tidak menyimpan state sendiri (tanpa remember) sehingga bisa dipakai ulang.
@Composable
fun KolomTeks(
    label: String,
    value: String,
    onValueChange: (String) -> Unit
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label) }
    )
}
