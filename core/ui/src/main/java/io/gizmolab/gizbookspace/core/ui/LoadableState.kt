package io.gizmolab.gizbookspace.core.ui

import io.gizmolab.gizbookspace.core.common.DataError

/**
 * Generic sealed interface representing an asynchronous loadable UI state.
 */
sealed interface LoadableState<out T> {
    data object Loading : LoadableState<Nothing>
    data class Success<T>(val data: T) : LoadableState<T>
    data class Error(val error: DataError) : LoadableState<Nothing>
}

/**
 * Generic sealed interface representing an asynchronous loadable UI state containing a list of items of type [T].
 */
sealed interface LoadableListState<out T> {
    data object Loading : LoadableListState<Nothing>
    data class Success<T>(val data: List<T>) : LoadableListState<T>
    data class Error(val error: DataError) : LoadableListState<Nothing>
}
