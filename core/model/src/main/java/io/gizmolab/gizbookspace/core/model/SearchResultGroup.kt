package io.gizmolab.gizbookspace.core.model

sealed interface SearchResultGroup {
    data object Catalogue: SearchResultGroup
    data object Library: SearchResultGroup
    data object Person: SearchResultGroup
}
