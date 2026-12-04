package id.ac.itera.laporkampus.ui

import android.Manifest
import android.graphics.Bitmap
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp

// Tombol "Ambil foto bukti" untuk Android: minta izin CAMERA saat ditekan,
// buka kamera (TakePicturePreview), dan tetap berfungsi saat izin ditolak.
@Composable
fun TombolFoto(onFoto: (Bitmap?) -> Unit) {
    var ditolak by remember { mutableStateOf(false) }
    val context = LocalContext.current

    val kamera = rememberLauncherForActivityResult(
        ActivityResultContracts.TakePicturePreview()
    ) { bitmap -> onFoto(bitmap) }

    val izin = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { boleh ->
        ditolak = !boleh
        if (boleh) kamera.launch(null)
    }

    Button(onClick = { izin.launch(Manifest.permission.CAMERA) }) {
        Text("Ambil foto bukti")
    }
    if (ditolak) {
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Text("Tanpa foto, laporan tetap terkirim.")
            TextButton(onClick = { bukaPengaturan(context) }) { Text("Buka Pengaturan") }
        }
    }
}
