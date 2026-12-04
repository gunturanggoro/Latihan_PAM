package id.ac.itera.laporkampus.di

import id.ac.itera.laporkampus.ai.AsistenGagal
import id.ac.itera.laporkampus.ai.AsistenLaporan
import id.ac.itera.laporkampus.data.DrafUji
import id.ac.itera.laporkampus.data.PenyimpanDraf
import id.ac.itera.laporkampus.data.Sumber
import id.ac.itera.laporkampus.data.SumberUji
import id.ac.itera.laporkampus.model.Laporan
import id.ac.itera.laporkampus.ui.FormLaporanViewModel
import org.koin.core.context.startKoin
import org.koin.core.context.stopKoin
import org.koin.dsl.module
import org.koin.test.KoinTest
import org.koin.test.get
import kotlin.test.AfterTest
import kotlin.test.BeforeTest
import kotlin.test.Test
import kotlin.test.assertFalse

val modulUji = module {
    single<Sumber<Laporan>> { SumberUji() }
    single<PenyimpanDraf> { DrafUji() }
    single<AsistenLaporan> { AsistenGagal() }
}

class ModulAplikasiTest : KoinTest {

    @BeforeTest
    fun mulai() {
        startKoin { modules(uiModule, modulUji) }
    }

    @AfterTest
    fun selesai() = stopKoin()

    @Test
    fun formViewModelDirakitKoin() {
        val vm = get<FormLaporanViewModel>()
        assertFalse(vm.uiState.value.bisaKirim)
    }
}