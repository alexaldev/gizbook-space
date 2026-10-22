package io.gizmolab.gizbookspace.feature.bookdetails.presentation

import io.gizmolab.gizbookspace.core.model.BookCopy
import io.gizmolab.gizbookspace.core.model.CopyAvailabilityPerLibrary

data class LibraryAvailability(
    val libraryName: String,
    val availabilityPerLibrary: CopyAvailabilityPerLibrary
)
