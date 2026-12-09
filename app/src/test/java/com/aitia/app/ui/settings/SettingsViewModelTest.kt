package com.aitia.app.ui.settings

import app.cash.turbine.test
import com.aitia.app.data.preferences.UserPreferencesRepository
import com.aitia.app.data.repository.BackupExportRepository
import com.aitia.app.data.repository.SettingsRepository
import com.aitia.app.data.sample.SampleDataSeeder
import com.aitia.app.domain.model.AppThemeMode
import com.aitia.app.domain.model.Priority
import com.aitia.app.domain.model.UserPreferences
import com.aitia.app.domain.repository.IssueRepository
import com.aitia.app.domain.repository.ProjectRepository
import com.aitia.app.util.MainDispatcherRule
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.every
import io.mockk.mockk
import io.mockk.verify
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Rule
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class SettingsViewModelTest {

    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    private lateinit var preferencesRepository: UserPreferencesRepository
    private lateinit var backupExportRepository: BackupExportRepository
    private lateinit var sampleDataSeeder: SampleDataSeeder
    private lateinit var issueRepository: IssueRepository
    private lateinit var projectRepository: ProjectRepository
    private lateinit var settingsRepository: SettingsRepository

    private lateinit var viewModel: SettingsViewModel

    @Before
    fun setup() {
        preferencesRepository = mockk(relaxed = true)
        backupExportRepository = mockk(relaxed = true)
        sampleDataSeeder = mockk(relaxed = true)
        issueRepository = mockk(relaxed = true)
        projectRepository = mockk(relaxed = true)
        settingsRepository = mockk(relaxed = true)

        every { preferencesRepository.userPreferences } returns flowOf(UserPreferences())
        every { settingsRepository.getGeminiApiKey() } returns "test-gemini-key"
        every { settingsRepository.getGithubPat() } returns "test-github-key"
        every { settingsRepository.getDefaultRepo() } returns "test/repo"

        viewModel = SettingsViewModel(
            preferencesRepository,
            backupExportRepository,
            sampleDataSeeder,
            issueRepository,
            projectRepository,
            settingsRepository
        )
    }

    @Test
    fun `uiState initially loads with preferences and keys`() = runTest {
        viewModel.uiState.test {
            var state = awaitItem()
            if (state.geminiApiKey.isEmpty()) {
                state = awaitItem()
            }

            assertEquals("test-gemini-key", state.geminiApiKey)
            assertEquals("test-github-key", state.githubPat)
            assertEquals("test/repo", state.defaultRepo)
            assertEquals(UserPreferences(), state.preferences)
        }
    }

    @Test
    fun `updateThemeMode updates repository`() = runTest {
        viewModel.setThemeMode(AppThemeMode.DARK_SLATE)
        coVerify { preferencesRepository.setThemeMode(AppThemeMode.DARK_SLATE) }
    }

    @Test
    fun `saveGeminiApiKey calls settings repository`() = runTest {
        viewModel.setGeminiApiKey("new-gemini")
        verify { settingsRepository.setGeminiApiKey("new-gemini") }
    }

    @Test
    fun `saveGithubPat calls settings repository`() = runTest {
        viewModel.setGithubPat("new-pat")
        verify { settingsRepository.setGithubPat("new-pat") }
    }
}
