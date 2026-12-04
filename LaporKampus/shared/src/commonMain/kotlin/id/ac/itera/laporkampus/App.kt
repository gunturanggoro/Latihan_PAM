import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import id.ac.itera.laporkampus.di.dataModule
import id.ac.itera.laporkampus.di.uiModule
import id.ac.itera.laporkampus.nav.RuteAsisten
import id.ac.itera.laporkampus.nav.RuteBeranda
import id.ac.itera.laporkampus.nav.RuteDetail
import id.ac.itera.laporkampus.nav.RuteForm
import id.ac.itera.laporkampus.ui.DetailViewModel
import id.ac.itera.laporkampus.ui.FormLaporanScreen
import id.ac.itera.laporkampus.ui.LayarAsisten
import id.ac.itera.laporkampus.ui.LayarDaftar
import id.ac.itera.laporkampus.ui.LayarDetail
import org.koin.compose.KoinApplication
import org.koin.compose.viewmodel.koinViewModel
import org.koin.core.parameter.parametersOf

@Composable
fun App() = KoinApplication(application = { modules(dataModule, uiModule) }) {
    MaterialTheme {
    val nav = rememberNavController()
    NavHost(navController = nav, startDestination = RuteBeranda) {
        composable<RuteBeranda> {
            LayarDaftar(
                bukaDetail = { id -> nav.navigate(RuteDetail(id)) },
                bukaForm = { nav.navigate(RuteForm) },
                bukaAsisten = { nav.navigate(RuteAsisten) }
            )
        }
        composable<RuteDetail> { entry ->
            val id = entry.toRoute<RuteDetail>().id
            val vm = koinViewModel<DetailViewModel> { parametersOf(id) }
            val state by vm.uiState.collectAsState()
            LayarDetail(state = state, kembali = { nav.popBackStack() })
        }
        composable<RuteForm> {
            FormLaporanScreen(selesai = { nav.popBackStack() })
        }
        composable<RuteAsisten> {
            LayarAsisten()
        }
    }
    }
}
