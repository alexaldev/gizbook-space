package io.gizmolab.gizbookspace.feature.libraries.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import io.gizmolab.gizbookspace.feature.libraries.presentation.LibrariesScreen
import kotlinx.serialization.Serializable

@Serializable
data object LibrariesRoute

fun NavGraphBuilder.librariesScreen(
    onLibraryClick: (String) -> Unit
) {
    composable<LibrariesRoute> { LibrariesScreen(
        onLibraryClick = onLibraryClick
    ) }
}
