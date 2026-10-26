package io.gizmolab.gizbookspace.feature.bookdetails.navigation

import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavOptionsBuilder
import androidx.navigation.compose.composable
import androidx.navigation.toRoute
import io.gizmolab.gizbookspace.feature.bookdetails.PublicationDetailsScreenRoot
import kotlinx.serialization.Serializable

@Serializable
data class PublicationDetailsRoute(val publicationId: String)

fun NavController.navigateToPublicationDetails(
    bookId: String,
    builder: NavOptionsBuilder.() -> Unit = {},
) {
    navigate(PublicationDetailsRoute(bookId), builder)
}

fun NavGraphBuilder.publicationDetailsScreen(onBackClick: () -> Unit) {
    composable<PublicationDetailsRoute> { entry ->
        PublicationDetailsScreenRoot(
            publicationId = entry.toRoute<PublicationDetailsRoute>().publicationId,
//            onBackClick = onBackClick,
        )
    }
}
