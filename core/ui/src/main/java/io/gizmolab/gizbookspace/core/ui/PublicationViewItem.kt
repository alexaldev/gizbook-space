package io.gizmolab.gizbookspace.core.ui

import androidx.compose.runtime.Immutable
import io.gizmolab.gizbookspace.core.model.AvailabilityStatus
import io.gizmolab.gizbookspace.core.model.PublicationType
import io.gizmolab.gizbookspace.core.model.SearchResultGroup

@Immutable
data class PublicationViewItem(
    val id: String = "",
    val publicationType: PublicationType = PublicationType.Book,
    val coverUrl: String = "",
    val title: String = "",
    val searchResultGroup: SearchResultGroup = SearchResultGroup.Catalogue,
    val availabilityStatus: AvailabilityStatus = AvailabilityStatus.Nowhere
)
