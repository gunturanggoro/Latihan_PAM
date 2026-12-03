package id.ac.itera.laporkampus.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import id.ac.itera.laporkampus.nav.RuteBeranda
import kotlinx.serialization.Serializable

@Serializable
object RuteTabAsisten

@Serializable
object RuteTabProfil

private data class TabMenu(
    val route: Any,
    val label: String,
    val ikon: ImageVector
)

private val daftarTab = listOf(
    TabMenu(RuteBeranda, "Beranda", Icons.Default.Home),
    TabMenu(RuteTabAsisten, "Asisten", Icons.Default.Add),
    TabMenu(RuteTabProfil, "Profil", Icons.Default.Person)
)

@Composable
private fun MenuBawah(nav: NavHostController, pakaiPindahTab: Boolean, restoreState: Boolean) {
    val entry by nav.currentBackStackEntryAsState()
    val currentRoute = entry?.destination?.route

    NavigationBar {
        daftarTab.forEach { tab ->
            val selected = currentRoute == tab.route::class.qualifiedName
            NavigationBarItem(
                selected = selected,
                onClick = {
                    if (pakaiPindahTab) {
                        pindahTab(nav, tab.route, restore = restoreState)
                    } else {
                        // navigate polos: back stack menumpuk setiap pindah tab
                        nav.navigate(tab.route)
                    }
                },
                icon = { Icon(tab.ikon, contentDescription = tab.label) },
                label = { Text(tab.label) }
            )
        }
    }
}

fun pindahTab(nav: NavHostController, route: Any, restore: Boolean = true) {
    nav.navigate(route) {
        popUpTo(nav.graph.findStartDestination().id) {
            saveState = true
        }
        launchSingleTop = true
        restoreState = restore
    }
}

@Composable
fun LayarMenuBawah(pakaiPindahTab: Boolean = true, restoreState: Boolean = true) {
    val nav = rememberNavController()
    Scaffold(
        bottomBar = { MenuBawah(nav, pakaiPindahTab, restoreState) }
    ) { padding ->
        NavHost(
            navController = nav,
            startDestination = RuteBeranda,
            modifier = Modifier.padding(padding)
        ) {
            composable<RuteBeranda> {
                val daftar = remember { (1..50).map { "Item $it" } }
                val scroll = rememberScrollState()
                Column(Modifier.fillMaxSize().verticalScroll(scroll)) {
                    daftar.forEach { Text(it, Modifier.padding(8.dp)) }
                }
            }
            composable<RuteTabAsisten> {
                var teks by rememberSaveable { mutableStateOf("") }
                Column(Modifier.padding(16.dp)) {
                    Text("Halaman Asisten")
                    OutlinedTextField(
                        value = teks,
                        onValueChange = { teks = it },
                        label = { Text("Ketik di sini") }
                    )
                }
            }
            composable<RuteTabProfil> { Text("Halaman Profil") }
        }
    }
}
