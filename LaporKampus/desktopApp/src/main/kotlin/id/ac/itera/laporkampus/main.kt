package id.ac.itera.laporkampus

import App
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import id.ac.itera.laporkampus.db.BasisData
import id.ac.itera.laporkampus.db.DatabaseDriverFactory
import id.ac.itera.laporkampus.db.LaporKampusDatabase

fun main() = application {
    BasisData.pasang(LaporKampusDatabase(DatabaseDriverFactory().createDriver()))
    Window(
        onCloseRequest = ::exitApplication,
        title = "LaporKampus",
    ) {
        App()
    }
}
