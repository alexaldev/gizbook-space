package io.gizmolab.gizbookspace.feature.home.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import io.gizmolab.gizbookspace.feature.home.presentation.HomeScreenRoot
import kotlinx.serialization.Serializable

@Serializable
data object HomeRoute

fun NavGraphBuilder.homeScreen(
    onCatalogueClick: () -> Unit,
    onPublicationClick: (String) -> Unit
) {
    composable<HomeRoute> {
        HomeScreenRoot(
            onPublicationClick = onPublicationClick,
            onCatalogueClick = onCatalogueClick
        )
    }
}
