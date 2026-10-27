package io.gizmolab.gizbookspace.feature.bookdetails

import app.cash.turbine.test
import assertk.assertThat
import assertk.assertions.isEqualTo
import io.gizmolab.gizbookspace.core.testing.MainDispatcherExtension
import io.gizmolab.gizbookspace.core.testing.repository.FakeBookRepository
import io.gizmolab.gizbookspace.core.testing.repository.FakeFavoritesRepository
import kotlinx.coroutines.test.runTest
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.RegisterExtension

class PublicationDetailsViewModelTest {
    @JvmField
    @RegisterExtension
    val mainDispatcher = MainDispatcherExtension()

    private val bookRepository = FakeBookRepository(books = emptyList(), copies = emptyMap())
    private val favoritesRepository = FakeFavoritesRepository()

    private fun viewModel(publicationId: String = "1") =
        PublicationDetailsViewModel(
            publicationId = publicationId,
            bookRepository = bookRepository,
            favoritesRepository = favoritesRepository,
        )

    @Test
    fun `loads publication details successfully`() =
        runTest {
            viewModel().uiState.test {
                assertThat(awaitItem()).isEqualTo(PublicationDetailsUIState.Loading)
                val success = awaitItem() as PublicationDetailsUIState.Success
                assertThat(success.publicationDetails.title).isEqualTo("1984")
            }
        }
}
