package io.gizmolab.gizbookspace.feature.bookdetails

import io.gizmolab.gizbookspace.core.common.DataError
import io.gizmolab.gizbookspace.feature.bookdetails.presentation.LibraryAvailability
import io.gizmolab.gizbookspace.feature.bookdetails.presentation.PublicationContributorElement
import io.gizmolab.gizbookspace.feature.bookdetails.presentation.PublicationDetailElement

sealed interface PublicationDetailsUIState {
    data object Loading: PublicationDetailsUIState
    data class Error(val error: DataError): PublicationDetailsUIState
    data class Success(val publicationDetails: PublicationDetails): PublicationDetailsUIState
}

data class PublicationDetails(
    val coverUrl: String,
    val title: String,
    val contributors: List<PublicationContributorElement>,
    val details: List<PublicationDetailElement>,
    val totalCopies: Int,
    val totalAvailable: Int,
    val availabilityPerLibrary: List<LibraryAvailability>,
    val overview: String
)
