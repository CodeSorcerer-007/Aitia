package com.aitia.app.ui.quickcapture

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertIsEnabled
import androidx.compose.ui.test.assertIsNotEnabled
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performTextInput
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.aitia.app.data.preferences.UserPreferencesRepository
import com.aitia.app.domain.model.UserPreferences
import com.aitia.app.domain.repository.EnvironmentRepository
import com.aitia.app.domain.repository.IssueRepository
import com.aitia.app.domain.repository.ProjectRepository
import com.aitia.app.domain.repository.TestingSessionRepository
import io.mockk.every
import io.mockk.mockk
import kotlinx.coroutines.flow.flowOf
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class QuickCaptureScreenTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun testQuickCaptureDialog_saveButtonDisabledWhenTitleEmpty() {
        val issueRepo = mockk<IssueRepository>(relaxed = true)
        val projectRepo = mockk<ProjectRepository>(relaxed = true)
        val sessionRepo = mockk<TestingSessionRepository>(relaxed = true)
        val envRepo = mockk<EnvironmentRepository>(relaxed = true)
        val prefsRepo = mockk<UserPreferencesRepository>(relaxed = true)

        every { issueRepo.getAllIssues() } returns flowOf(emptyList())
        every { projectRepo.getAllProjects() } returns flowOf(emptyList())
        every { sessionRepo.getActiveSession() } returns flowOf(null)
        every { envRepo.getAllEnvironments() } returns flowOf(emptyList())
        every { prefsRepo.userPreferences } returns flowOf(UserPreferences())

        val viewModel = QuickCaptureViewModel(
            issueRepo,
            projectRepo,
            sessionRepo,
            envRepo,
            prefsRepo
        )

        composeTestRule.setContent {
            QuickCaptureBottomSheet(
                viewModel = viewModel,
                onDismiss = {},
                onIssueCreated = {},
                onOpenExistingIssue = {}
            )
        }

        // Verify the title is present
        composeTestRule.onNodeWithText("Quick Capture").assertIsDisplayed()

        // Verify save button is initially disabled
        composeTestRule.onNodeWithText("Save & Continue Testing").assertIsNotEnabled()

        // Type something in the "What happened?" field
        composeTestRule.onNodeWithText("What happened? (e.g. Camera crashes when changing photo)")
            .performTextInput("Test issue title")

        // Verify save button is now enabled
        composeTestRule.onNodeWithText("Save & Continue Testing").assertIsEnabled()
    }
}
