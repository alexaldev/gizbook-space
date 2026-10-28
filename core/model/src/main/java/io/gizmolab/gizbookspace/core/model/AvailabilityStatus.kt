package io.gizmolab.gizbookspace.core.model

sealed interface AvailabilityStatus {
    data object Nowhere : AvailabilityStatus
    data object AllRented: AvailabilityStatus
    data class Available(val librariesCount: Int): AvailabilityStatus
}
