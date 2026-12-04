package id.ac.itera.laporkampus.ui

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.provider.Settings

// Membuka halaman detail aplikasi di Pengaturan Android, tempat pengguna
// bisa mengaktifkan izin yang sebelumnya ditolak.
fun bukaPengaturan(context: Context) {
    val intent = Intent(
        Settings.ACTION_APPLICATION_DETAILS_SETTINGS,
        Uri.fromParts("package", context.packageName, null)
    )
    context.startActivity(intent)
}
