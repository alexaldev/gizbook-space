package io.gizmolab.gizbookspace.feature.settings.navigation

import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import io.gizmolab.gizbookspace.feature.settings.SettingsScreen
import io.gizmolab.gizbookspace.feature.settings.screens.AboutScreenRoot
import kotlinx.serialization.Serializable
import org.koin.compose.viewmodel.koinViewModel

@Serializable
data object SettingsRoute

@Serializable
data object SettingsMainRoute

@Serializable
data object AboutRoute

fun NavController.navigateToSettings() {
    navigate(SettingsRoute) { launchSingleTop = true }
}

fun NavGraphBuilder.settingsGraph(
    navController: NavController,
    onBackClick: (() -> Unit)? = null,
) {
    navigation<SettingsRoute>(startDestination = SettingsMainRoute) {
        composable<SettingsMainRoute> {
            SettingsScreen(
                onAboutTheAppClick = { navController.navigate(AboutRoute) },
                onBackClick = onBackClick,
            )
        }
        composable<AboutRoute> {
            AboutScreenRoot(
                viewModel = koinViewModel(),
                onBackClick = { navController.popBackStack() },
            )
        }
    }
}
