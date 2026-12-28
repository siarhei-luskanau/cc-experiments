import com.github.takahirom.roborazzi.ExperimentalRoborazziApi

plugins {
    id("composeMultiplatformConvention")
    id("roborazziConvention")
}

kotlin {
    android.namespace = "com.bookreads.di"
    sourceSets {
        commonMain.dependencies {
            implementation(projects.client.core.coreCommon)
            implementation(projects.client.core.coreData)
            implementation(projects.client.core.coreNetworkKtor)
            implementation(projects.client.core.corePref)
            implementation(projects.client.navigation)
            implementation(projects.client.ui.uiHome)
            implementation(projects.client.ui.uiLeaderboard)
            implementation(projects.client.ui.uiSession)
            implementation(projects.client.ui.uiSplash)
            implementation(libs.androidx.datastore.core.okio)
        }
    }
}

@OptIn(ExperimentalRoborazziApi::class)
roborazzi.generateComposePreviewRobolectricTests.enable = false
