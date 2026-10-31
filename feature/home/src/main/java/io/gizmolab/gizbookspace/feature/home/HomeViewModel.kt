package io.gizmolab.gizbookspace.feature.home

import androidx.lifecycle.ViewModel
import io.gizmolab.gizbookspace.core.model.AvailabilityStatus
import io.gizmolab.gizbookspace.feature.home.presentation.PublicationViewItem
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update

internal class HomeViewModel : ViewModel() {

    val homeState: StateFlow<HomeState>
        field = MutableStateFlow(HomeState())

    init {
        loadData()
    }

    fun loadData() {
        homeState.value = HomeState(
            recentlyAdded = PublicationListState.Success(
                items = sampleRecentlyAdded,
            ),
            recentlySeen = PublicationListState.Success(
                items = emptyList(),
            )
        )
    }

    fun setRecentlyAddedState(state: PublicationListState) {
        homeState.update { it.copy(recentlyAdded = state) }
    }

    fun setRecentlySeenState(state: PublicationListState) {
        homeState.update { it.copy(recentlySeen = state) }
    }

    companion object {
        val sampleRecentlyAdded = listOf(
            PublicationViewItem(
                id = "1",
                coverUrl = "https://picsum.photos/200/300",
                title = "The Great Gatsby",
                availabilityStatus = AvailabilityStatus.Available(3),
            ),
            PublicationViewItem(
                id = "2",
                coverUrl = "https://picsum.photos/200/301",
                title = "1984",
                availabilityStatus = AvailabilityStatus.AllRented,
            ),
            PublicationViewItem(
                id = "3",
                coverUrl = "https://picsum.photos/200/302",
                title = "To Kill a Mockingbird",
                availabilityStatus = AvailabilityStatus.Nowhere,
            )
        )

        val sampleRecentlySeen = listOf(
            PublicationViewItem(
                id = "4",
                coverUrl = "https://picsum.photos/200/303",
                title = "Moby Dick",
                availabilityStatus = AvailabilityStatus.Available(1),
            ),
            PublicationViewItem(
                id = "5",
                coverUrl = "https://picsum.photos/200/304",
                title = "Pride and Prejudice",
                availabilityStatus = AvailabilityStatus.AllRented,
            )
        )
    }
}

internal data class HomeState(
    val recentlyAdded: PublicationListState = PublicationListState.Loading,
    val recentlySeen: PublicationListState = PublicationListState.Loading,
)

internal sealed interface PublicationListState {
    data object Loading : PublicationListState
    data class Error(val message: String = "") : PublicationListState
    data class Success(val items: List<PublicationViewItem>) : PublicationListState
}
