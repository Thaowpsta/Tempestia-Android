package com.example.tempestia.ui.settings.viewModel

import com.example.tempestia.MainDispatcherRule
import com.example.tempestia.data.WeatherRepository
import io.mockk.coVerify
import io.mockk.every
import io.mockk.mockk
import junit.framework.TestCase.assertEquals
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Rule
import org.junit.Test

class SettingsViewModelTest {

    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    private lateinit var mockRepository: WeatherRepository
    private lateinit var viewModel: SettingsViewModel

    @Before
    fun setup() {
        mockRepository = mockk(relaxed = true)

        every { mockRepository.isCelsiusFlow } returns MutableStateFlow(true)
        every { mockRepository.is24HourFlow } returns MutableStateFlow(false)
        every { mockRepository.themeModeFlow } returns MutableStateFlow("System")
        every { mockRepository.languageFlow } returns MutableStateFlow("en")
        every { mockRepository.locationFlow } returns MutableStateFlow(Pair(31.2, 29.9))

        viewModel = SettingsViewModel(mockRepository)
    }

    @Test
    fun testSettingsViewModel_setCelsius_savesPreference() = runTest {
        // Given: A boolean value for the Celsius preference
        val isCelsius = false

        // When: We call setCelsius on the ViewModel
        viewModel.setCelsius(isCelsius)

        // Then: Verify the ViewModel successfully delegated the save action to the Repository
        coVerify(exactly = 1) { mockRepository.saveIsCelsius(isCelsius) }
    }

    @OptIn(ExperimentalCoroutinesApi::class)
    @Test
    fun testSettingsViewModel_showToast_emitsToSharedFlow() = runTest {
        // Given: We set up a variable to catch the emitted event
        var receivedMessage: Int? = null

        val job = launch(UnconfinedTestDispatcher(testScheduler)) {
            receivedMessage = viewModel.toastMessage.first()
        }

        // When: We trigger the toast message
        viewModel.showToast(12345)

        // Then: Assert the SharedFlow successfully caught and emitted the exact resource ID
        assertEquals(12345, receivedMessage)

        job.cancel()
    }
}