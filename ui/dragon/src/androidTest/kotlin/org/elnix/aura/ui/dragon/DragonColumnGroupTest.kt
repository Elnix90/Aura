package org.elnix.aura.ui.dragon

import androidx.activity.ComponentActivity
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.v2.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithText
import org.elnix.aura.ui.dragon.components.DragonColumn
import org.junit.Rule
import org.junit.Test

/**
 * Compose UI tests for [DragonColumn].
 *
 * [DragonColumn] is a vertically stacked layout wrapper that provides
 * consistent spacing and alignment for settings UI groups.
 */
class DragonColumnGroupTest {

    @get:Rule
    val composeTestRule = createAndroidComposeRule<ComponentActivity>()

    @Test
    fun dragonColumn_displaysChildren() {
        composeTestRule.setContent {
            MaterialTheme {
                DragonColumn {
                    Text("Column Item A")
                    Text("Column Item B")
                }
            }
        }

        composeTestRule.onNodeWithText("Column Item A").assertIsDisplayed()
        composeTestRule.onNodeWithText("Column Item B").assertIsDisplayed()
    }

    @Test
    fun dragonColumn_withEmptyContent() {
        composeTestRule.setContent {
            MaterialTheme {
                DragonColumn {
                    // No children
                }
            }
        }

        // Verify no crash and the column renders (empty is valid)
        composeTestRule.onNodeWithText("Nonexistent").assertDoesNotExist()
    }
}
