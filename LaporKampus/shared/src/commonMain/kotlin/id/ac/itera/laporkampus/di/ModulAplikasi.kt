package id.ac.itera.laporkampus.di

import id.ac.itera.laporkampus.ai.AsistenLaporan
import id.ac.itera.laporkampus.ai.AsistenPalsu
import id.ac.itera.laporkampus.data.DrafSqlDelight
import id.ac.itera.laporkampus.data.PenyimpanDraf
import id.ac.itera.laporkampus.data.Sumber
import id.ac.itera.laporkampus.data.SumberLaporanJaringan
import id.ac.itera.laporkampus.data.SumberLaporanOffline
import id.ac.itera.laporkampus.db.BasisData
import id.ac.itera.laporkampus.model.Laporan
import id.ac.itera.laporkampus.ui.AsistenViewModel
import id.ac.itera.laporkampus.ui.DaftarViewModel
import id.ac.itera.laporkampus.ui.DetailViewModel
import id.ac.itera.laporkampus.ui.FormLaporanViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val dataModule = module {
    single { SumberLaporanOffline(BasisData.ambil()) }
    single<Sumber<Laporan>> { SumberLaporanJaringan() }
    single<PenyimpanDraf> { DrafSqlDelight(BasisData.ambil().drafQueries) }
    single<AsistenLaporan> { AsistenPalsu() }
}

val uiModule = module {
    viewModel { FormLaporanViewModel(get(), get()) }
    viewModel { AsistenViewModel(get()) }
    viewModel { DaftarViewModel(get()) }
    viewModel { (id: Int) -> DetailViewModel(id) }
}