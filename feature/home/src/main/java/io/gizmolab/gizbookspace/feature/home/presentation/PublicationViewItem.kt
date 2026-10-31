package io.gizmolab.gizbookspace.feature.home.presentation

import io.gizmolab.gizbookspace.core.model.AvailabilityStatus

data class PublicationViewItem(
    val id: String = "",
    val coverUrl: String = "",
    val title: String = "",
    val availabilityStatus: AvailabilityStatus = AvailabilityStatus.Nowhere
)
