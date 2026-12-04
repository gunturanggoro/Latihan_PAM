package id.ac.itera.laporkampus

import App
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import id.ac.itera.laporkampus.ai.KonfigurasiAi
import id.ac.itera.laporkampus.db.BasisData
import id.ac.itera.laporkampus.db.DatabaseDriverFactory
import id.ac.itera.laporkampus.db.LaporKampusDatabase

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)

        BasisData.pasang(LaporKampusDatabase(DatabaseDriverFactory(applicationContext).createDriver()))
        KonfigurasiAi.kunciGemini = BuildConfig.GEMINI_API_KEY

        setContent {
            App()
        }
    }
}

@Preview
@Composable
fun AppAndroidPreview() {
    App()
}