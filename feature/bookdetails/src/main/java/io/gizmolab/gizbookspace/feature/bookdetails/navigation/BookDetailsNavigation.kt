package io.gizmolab.gizbookspace.feature.bookdetails.navigation

import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavOptionsBuilder
import androidx.navigation.compose.composable
import androidx.navigation.toRoute
import io.gizmolab.gizbookspace.feature.bookdetails.PublicationDetailsScreenRoot
import io.gizmolab.gizbookspace.feature.bookdetails.PublicationOverviewScreen
import kotlinx.serialization.Serializable

@Serializable
data class PublicationDetailsRoute(val publicationId: String)

@Serializable
data class PublicationOverviewRoute(val title: String, val overview: String)

fun NavController.navigateToPublicationDetails(
    bookId: String,
    builder: NavOptionsBuilder.() -> Unit = {},
) {
    navigate(PublicationDetailsRoute(bookId), builder)
}

fun NavGraphBuilder.publicationDetailsScreen(
    onBackClick: () -> Unit,
    onOverviewClick: (title: String, overview: String) -> Unit,
) {
    composable<PublicationDetailsRoute> { entry ->
        PublicationDetailsScreenRoot(
            publicationId = entry.toRoute<PublicationDetailsRoute>().publicationId,
            onOverviewClick = onOverviewClick,
        )
    }
    composable<PublicationOverviewRoute> { entry ->
        val route = entry.toRoute<PublicationOverviewRoute>()
        PublicationOverviewScreen(
            title = route.title,
            overview = route.overview,
            onBackClick = onBackClick,
        )
    }
}
