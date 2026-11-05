package io.gizmolab.gizbookspace.feature.home

import app.cash.turbine.test
import assertk.assertThat
import assertk.assertions.isEqualTo
import io.gizmolab.gizbookspace.core.testing.MainDispatcherExtension
import io.gizmolab.gizbookspace.core.ui.LoadableListState
import io.gizmolab.gizbookspace.feature.home.presentation.PublicationViewItem
import kotlinx.coroutines.test.runTest
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.RegisterExtension

class HomeViewModelTest {
    @JvmField
    @RegisterExtension
    val mainDispatcher = MainDispatcherExtension()

    @Test
    fun `initial state contains loaded test data for recently added and empty list for recently seen`() =
        runTest {
            val viewModel = HomeViewModel()

            viewModel.homeState.test {
                val state = awaitItem()
                assertThat(state.recentlyAdded).isEqualTo(
                    LoadableListState.Success(HomeViewModel.sampleRecentlyAdded)
                )
                assertThat(state.recentlySeen).isEqualTo(
                    LoadableListState.Success(emptyList())
                )
            }
        }

    @Test
    fun `updating recently added state updates homeState correctly`() =
        runTest {
            val viewModel = HomeViewModel()

            viewModel.homeState.test {
                assertThat(awaitItem().recentlyAdded).isEqualTo(
                    LoadableListState.Success(HomeViewModel.sampleRecentlyAdded)
                )

                val newState = LoadableListState.Loading
                viewModel.setRecentlyAddedState(newState)

                assertThat(awaitItem().recentlyAdded).isEqualTo(newState)
            }
        }

    @Test
    fun `updating recently seen state updates homeState correctly`() =
        runTest {
            val viewModel = HomeViewModel()

            viewModel.homeState.test {
                assertThat(awaitItem().recentlySeen).isEqualTo(
                    LoadableListState.Success(emptyList())
                )

                val seenItems = listOf(
                    PublicationViewItem(id = "1", coverUrl = "", title = "Seen Book 1")
                )
                val newState = LoadableListState.Success(seenItems)
                viewModel.setRecentlySeenState(newState)

                assertThat(awaitItem().recentlySeen).isEqualTo(newState)
            }
        }

    @Test
    fun `loadData resets homeState to default test data`() =
        runTest {
            val viewModel = HomeViewModel()

            viewModel.setRecentlyAddedState(LoadableListState.Loading)
            viewModel.loadData()

            viewModel.homeState.test {
                val state = awaitItem()
                assertThat(state.recentlyAdded).isEqualTo(
                    LoadableListState.Success(HomeViewModel.sampleRecentlyAdded)
                )
                assertThat(state.recentlySeen).isEqualTo(
                    LoadableListState.Success(emptyList())
                )
            }
        }
}
