package com.crabgrassbr.telacopy

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import org.junit.Rule
import org.junit.Test

class NavigationTest {
    @get:Rule val compose = createAndroidComposeRule<MainActivity>()

    private fun tab(name: String) {
        compose.onNode(hasContentDescription(name) or (hasText(name) and hasClickAction())).performClick()
    }

    @Test fun navigationAndAvailability() {
        compose.waitUntil(10000) {
            compose.onAllNodesWithText("HTTrack Engine").fetchSemanticsNodes().isNotEmpty()
        }
        compose.onNodeWithText("◇  Não integrado").assertExists()
        tab("Workspace")
        compose.onNodeWithText("Projetos").assertExists()
        tab("Análise")
        compose.onNodeWithText("HTTP e TLS").assertExists()
        tab("Console")
        compose.onNodeWithText("Terminal · Indisponível").assertExists()
        tab("Sistema")
        compose.onNodeWithText("Ghost Protocol").performScrollTo().performClick()
        compose.waitUntil(5000) {
            compose.onAllNodes(hasText("Ghost Protocol") and isSelected() and isEnabled())
                .fetchSemanticsNodes().isNotEmpty()
        }
        compose.onNodeWithText("Immersive").performScrollTo().performClick()
        compose.waitUntil(5000) {
            compose.onAllNodes(hasText("Immersive") and isSelected() and isEnabled())
                .fetchSemanticsNodes().isNotEmpty()
        }
        val reduced = compose.onNodeWithText("Reduzir movimentos").performScrollTo()
        if (compose.onAllNodes(hasText("Reduzir movimentos") and isOff()).fetchSemanticsNodes().isNotEmpty()) {
            reduced.performClick()
        }
        compose.waitUntil(5000) {
            compose.onAllNodes(hasText("Reduzir movimentos") and isOn() and isEnabled())
                .fetchSemanticsNodes().isNotEmpty()
        }
        compose.activityRule.scenario.recreate()
        compose.waitUntil(10000) {
            compose.onAllNodes(hasText("Ghost Protocol") and isSelected()).fetchSemanticsNodes().isNotEmpty()
        }
        compose.onNodeWithText("Immersive").assertIsSelected()
        compose.onNodeWithText("Reduzir movimentos").assertIsOn()
        tab("Central")
        compose.onNodeWithText("Ghost Protocol", substring = true).assertExists()
    }
}
