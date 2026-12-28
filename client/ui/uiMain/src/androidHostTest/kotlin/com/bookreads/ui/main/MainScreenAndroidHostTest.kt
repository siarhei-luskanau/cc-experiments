package com.bookreads.ui.main

import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onRoot
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.github.takahirom.roborazzi.AccessibilityLegend
import com.github.takahirom.roborazzi.ExperimentalRoborazziApi
import com.github.takahirom.roborazzi.RobolectricDeviceQualifiers
import com.github.takahirom.roborazzi.RoborazziATFAccessibilityCheckOptions
import com.github.takahirom.roborazzi.RoborazziATFAccessibilityChecker.CheckLevel
import com.github.takahirom.roborazzi.RoborazziOptions
import com.github.takahirom.roborazzi.captureRoboImage
import com.github.takahirom.roborazzi.checkRoboAccessibility
import org.junit.Rule
import org.junit.runner.RunWith
import org.robolectric.annotation.Config
import org.robolectric.annotation.GraphicsMode
import kotlin.test.Test

@OptIn(ExperimentalRoborazziApi::class)
@RunWith(AndroidJUnit4::class)
@GraphicsMode(GraphicsMode.Mode.NATIVE)
@Config(sdk = [37], qualifiers = RobolectricDeviceQualifiers.SmallPhone)
class MainScreenAndroidHostTest {
    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun accessibilityChecks() {
        composeTestRule.setContent { MainScreenPreview() }
        composeTestRule.onRoot().checkRoboAccessibility(
            roborazziATFAccessibilityCheckOptions =
                RoborazziATFAccessibilityCheckOptions(failureLevel = CheckLevel.Warning),
        )
    }

    @Test
    fun accessibilityLegend() {
        composeTestRule.setContent { MainScreenPreview() }
        composeTestRule.onRoot().captureRoboImage(
            roborazziOptions =
                RoborazziOptions(captureType = RoborazziOptions.CaptureType.AccessibilityLegend()),
        )
    }
}
