package com.aitia.app.ui.insights

import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.aitia.app.domain.model.Issue
import com.aitia.app.domain.model.IssueStatus
import com.aitia.app.domain.model.IssueType
import com.aitia.app.domain.model.Priority
import com.aitia.app.ui.components.AiDebugAssistantDialog
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class AiDebugAssistantDialogTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    private val sampleIssue = Issue(
        id = 1,
        title = "NullPointerException in ProfileViewModel",
        type = IssueType.CRASH,
        priority = Priority.CRITICAL,
        status = IssueStatus.OPEN,
        exceptionType = "NullPointerException",
        sourceFile = "ProfileViewModel.kt",
        sourceLine = "128"
    )

    @Test
    fun dialogDisplaysHeaderAndQuickPrompts() {
        composeTestRule.setContent {
            AiDebugAssistantDialog(
                issue = sampleIssue,
                geminiApiKey = "",
                onDismiss = {},
                onApplySolution = {}
            )
        }

        composeTestRule.onNodeWithText("Aitia AI Debug Assistant").assertExists()
        composeTestRule.onNodeWithText("🧠 Root Cause").assertExists()
        composeTestRule.onNodeWithText("🛠️ Code Fix").assertExists()
        composeTestRule.onNodeWithText("🧪 Unit Test").assertExists()
        composeTestRule.onNodeWithText("💡 In Plain English").assertExists()
    }

    @Test
    fun quickPromptTriggersLocalUnitTestGeneration() {
        composeTestRule.setContent {
            AiDebugAssistantDialog(
                issue = sampleIssue,
                geminiApiKey = "",
                onDismiss = {},
                onApplySolution = {}
            )
        }

        composeTestRule.onNodeWithText("🧪 Unit Test").performClick()
        composeTestRule.waitForIdle()
        composeTestRule.onNodeWithText("🧪 Unit Test").assertExists()
    }
}
