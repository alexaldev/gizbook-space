package io.gizmolab.gizbookspace.feature.catalogue.navigation

import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavOptionsBuilder
import androidx.navigation.compose.composable
import io.gizmolab.gizbookspace.feature.catalogue.CatalogueScreen
import kotlinx.serialization.Serializable

@Serializable
data object CatalogueRoute

fun NavController.navigateToCatalogue(builder: NavOptionsBuilder.() -> Unit = {}) {
    navigate(CatalogueRoute, builder)
}

fun NavGraphBuilder.catalogueScreen() {
    composable<CatalogueRoute> { CatalogueScreen() }
}
