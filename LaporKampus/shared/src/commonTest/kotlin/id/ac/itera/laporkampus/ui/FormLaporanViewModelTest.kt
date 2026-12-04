package id.ac.itera.laporkampus.ui

import id.ac.itera.laporkampus.data.DrafUji
import id.ac.itera.laporkampus.data.SumberUji
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import kotlin.test.AfterTest
import kotlin.test.BeforeTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull

@OptIn(ExperimentalCoroutinesApi::class)
class FormLaporanViewModelTest {
    private val sumber = SumberUji()
    private val dispatcher = StandardTestDispatcher()

    @BeforeTest
    fun mulai() {
        Dispatchers.setMain(dispatcher)
    }

    @AfterTest
    fun selesai() {
        Dispatchers.resetMain()
    }

    private fun isi(vm: FormLaporanViewModel) {
        vm.ubahJudul("AC mati")
        vm.ubahLokasi("GKU 1 R201")
    }

    @Test
    fun kirimBerhasilMengirimSatuLaporan() = runTest(dispatcher) {
        val vm = FormLaporanViewModel(sumber, DrafUji())
        isi(vm)
        vm.kirim()
        advanceUntilIdle()
        assertEquals(1, sumber.terkirim.size)
    }

    @Test
    fun kirimGagalTidakMenghapusIsian() = runTest(dispatcher) {
        sumber.gagal = true
        val vm = FormLaporanViewModel(sumber, DrafUji())
        isi(vm)
        vm.kirim()
        advanceUntilIdle()
        assertEquals("AC mati", vm.uiState.value.judul)
        assertNotNull(vm.uiState.value.pesan)
    }

    @Test
    fun judulLebihDari40KarakterDipotong() {
        val vm = FormLaporanViewModel(sumber, DrafUji())
        vm.ubahJudul("x".repeat(50))
        assertEquals(40, vm.uiState.value.judul.length)
    }
}