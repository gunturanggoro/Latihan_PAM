package id.ac.itera.laporkampus.ui

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

// Layar uji khusus untuk mencoba TombolFoto dan tiga jalur izin kamera,
// terpisah dari alur aplikasi utama.
class UjiKameraActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { UjiKameraScreen() }
    }
}

@Composable
private fun UjiKameraScreen() {
    var info by remember { mutableStateOf("Belum ada foto.") }
    MaterialTheme {
        Surface {
            Column(Modifier.padding(16.dp)) {
                Text("Uji Izin Kamera (Foto Bukti)")
                TombolFoto { bitmap ->
                    info = if (bitmap == null) "Kamera dibatalkan / tanpa foto."
                    else "Foto terambil: ${bitmap.width}x${bitmap.height} px"
                }
                Text(info)
            }
        }
    }
}
