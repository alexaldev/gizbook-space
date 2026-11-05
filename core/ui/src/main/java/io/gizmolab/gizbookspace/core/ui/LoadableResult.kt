package io.gizmolab.gizbookspace.core.ui

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import io.gizmolab.gizbookspace.core.common.DataError
import kotlinx.coroutines.flow.StateFlow

/**
 * A generic Composable for handling [LoadableState] of any type [T].
 * Displays loading, error, or success content based on the current state.
 */
@Composable
@Suppress("LongParameterList")
fun <T> LoadableResult(
    state: LoadableState<T>,
    modifier: Modifier = Modifier,
    onRetry: (() -> Unit)? = null,
    loadingContent: @Composable () -> Unit = { LoadingState(modifier = modifier) },
    errorContent: @Composable (DataError) -> Unit = { error ->
        ErrorState(error = error, onRetry = onRetry, modifier = modifier)
    },
    successContent: @Composable (data: T) -> Unit,
) {
    when (state) {
        is LoadableState.Loading -> loadingContent()
        is LoadableState.Error -> errorContent(state.error)
        is LoadableState.Success -> successContent(state.data)
    }
}

/**
 * StateFlow overload for [LoadableResult].
 */
@Composable
@Suppress("LongParameterList")
fun <T> LoadableResult(
    state: StateFlow<LoadableState<T>>,
    modifier: Modifier = Modifier,
    onRetry: (() -> Unit)? = null,
    loadingContent: @Composable () -> Unit = { LoadingState(modifier = modifier) },
    errorContent: @Composable (DataError) -> Unit = { error ->
        ErrorState(error = error, onRetry = onRetry, modifier = modifier)
    },
    successContent: @Composable (data: T) -> Unit,
) {
    val currentState by state.collectAsStateWithLifecycle()
    LoadableResult(
        state = currentState,
        modifier = modifier,
        onRetry = onRetry,
        loadingContent = loadingContent,
        errorContent = errorContent,
        successContent = successContent,
    )
}

/**
 * A generic Composable for handling [LoadableListState] of type [T].
 * Displays loading, error, or success content based on the current state.
 */
@Composable
@Suppress("LongParameterList")
fun <T> LoadableListResult(
    state: LoadableListState<T>,
    modifier: Modifier = Modifier,
    onRetry: (() -> Unit)? = null,
    loadingContent: @Composable () -> Unit = { LoadingState(modifier = modifier) },
    errorContent: @Composable (DataError) -> Unit = { error ->
        ErrorState(error = error, onRetry = onRetry, modifier = modifier)
    },
    successContent: @Composable (data: List<T>) -> Unit,
) {
    when (state) {
        is LoadableListState.Error -> errorContent(state.error)
        LoadableListState.Loading -> loadingContent()
        is LoadableListState.Success -> successContent(state.data)
    }
}

/**
 * StateFlow overload for [LoadableListResult].
 */
@Composable
@Suppress("LongParameterList")
fun <T> LoadableListResult(
    state: StateFlow<LoadableListState<T>>,
    modifier: Modifier = Modifier,
    onRetry: (() -> Unit)? = null,
    loadingContent: @Composable () -> Unit = { LoadingState(modifier = modifier) },
    errorContent: @Composable (DataError) -> Unit = { error ->
        ErrorState(error = error, onRetry = onRetry, modifier = modifier)
    },
    successContent: @Composable (data: List<T>) -> Unit,
) {
    val currentState by state.collectAsStateWithLifecycle()
    LoadableListResult(
        state = currentState,
        modifier = modifier,
        onRetry = onRetry,
        loadingContent = loadingContent,
        errorContent = errorContent,
        successContent = successContent,
    )
}

/**
 * A specialized Composable for handling [LoadableState] containing a [List] of [T].
 * Handles Loading, Error, Empty list, and Non-empty list states seamlessly.
 */
@Composable
@Suppress("LongParameterList")
fun <T> ListResult(
    state: LoadableState<List<T>>,
    modifier: Modifier = Modifier,
    onRetry: (() -> Unit)? = null,
    emptyContent: (@Composable () -> Unit)? = null,
    loadingContent: @Composable () -> Unit = { LoadingState(modifier = modifier) },
    errorContent: @Composable (DataError) -> Unit = { error ->
        ErrorState(error = error, onRetry = onRetry, modifier = modifier)
    },
    successContent: @Composable (items: List<T>) -> Unit,
) {
    LoadableResult(
        state = state,
        modifier = modifier,
        onRetry = onRetry,
        loadingContent = loadingContent,
        errorContent = errorContent,
    ) { items ->
        if (items.isEmpty() && emptyContent != null) {
            emptyContent()
        } else {
            successContent(items)
        }
    }
}

/**
 * A specialized Composable for handling [LoadableListState] containing items of type [T].
 * Handles Loading, Error, Empty list, and Non-empty list states seamlessly.
 */
@Composable
@Suppress("LongParameterList")
fun <T> ListResult(
    state: LoadableListState<T>,
    modifier: Modifier = Modifier,
    onRetry: (() -> Unit)? = null,
    emptyContent: (@Composable () -> Unit)? = null,
    loadingContent: @Composable () -> Unit = { LoadingState(modifier = modifier) },
    errorContent: @Composable (DataError) -> Unit = { error ->
        ErrorState(error = error, onRetry = onRetry, modifier = modifier)
    },
    successContent: @Composable (items: List<T>) -> Unit,
) {
    LoadableListResult(
        state = state,
        modifier = modifier,
        onRetry = onRetry,
        loadingContent = loadingContent,
        errorContent = errorContent,
    ) { items ->
        if (items.isEmpty() && emptyContent != null) {
            emptyContent()
        } else {
            successContent(items)
        }
    }
}

/**
 * StateFlow overload for [ListResult] with [LoadableState].
 */
@Composable
@Suppress("LongParameterList")
fun <T> ListResult(
    state: StateFlow<LoadableState<List<T>>>,
    modifier: Modifier = Modifier,
    onRetry: (() -> Unit)? = null,
    emptyContent: (@Composable () -> Unit)? = null,
    loadingContent: @Composable () -> Unit = { LoadingState(modifier = modifier) },
    errorContent: @Composable (DataError) -> Unit = { error ->
        ErrorState(error = error, onRetry = onRetry, modifier = modifier)
    },
    successContent: @Composable (items: List<T>) -> Unit,
) {
    val currentState by state.collectAsStateWithLifecycle()
    ListResult(
        state = currentState,
        modifier = modifier,
        onRetry = onRetry,
        emptyContent = emptyContent,
        loadingContent = loadingContent,
        errorContent = errorContent,
        successContent = successContent,
    )
}

/**
 * StateFlow overload for [ListResult] with [LoadableListState].
 */
@Composable
@Suppress("LongParameterList")
@JvmName("ListResultLoadableListState")
fun <T> ListResult(
    state: StateFlow<LoadableListState<T>>,
    modifier: Modifier = Modifier,
    onRetry: (() -> Unit)? = null,
    emptyContent: (@Composable () -> Unit)? = null,
    loadingContent: @Composable () -> Unit = { LoadingState(modifier = modifier) },
    errorContent: @Composable (DataError) -> Unit = { error ->
        ErrorState(error = error, onRetry = onRetry, modifier = modifier)
    },
    successContent: @Composable (items: List<T>) -> Unit,
) {
    val currentState by state.collectAsStateWithLifecycle()
    ListResult(
        state = currentState,
        modifier = modifier,
        onRetry = onRetry,
        emptyContent = emptyContent,
        loadingContent = loadingContent,
        errorContent = errorContent,
        successContent = successContent,
    )
}
