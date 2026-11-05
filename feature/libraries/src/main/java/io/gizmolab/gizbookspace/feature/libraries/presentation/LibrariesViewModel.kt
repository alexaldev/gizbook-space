package io.gizmolab.gizbookspace.feature.libraries.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import io.gizmolab.gizbookspace.core.ui.LoadableListState
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlin.time.Duration.Companion.seconds

class LibrariesViewModel : ViewModel() {
    val state: StateFlow<LoadableListState<LibraryViewItem>>
        field = MutableStateFlow<LoadableListState<LibraryViewItem>>(LoadableListState.Loading)

    init {
        viewModelScope.launch {
            delay(1.seconds)
            state.update {
                LoadableListState.Success(listOf(
                    LibraryViewItem(
                        title = "Ovradera",
                        description = "Konwnikos xwros"
                    ),
                    LibraryViewItem(
                        title = "Ovradera12",
                        description = "Konwnikos xwros"
                    ),
                    LibraryViewItem(
                        title = "Ovradera23",
                    description = "Konwnikos xwros yes"
                )
                ))
            }

        }
    }
}

