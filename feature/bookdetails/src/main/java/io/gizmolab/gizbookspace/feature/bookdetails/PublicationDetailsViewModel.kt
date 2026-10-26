package io.gizmolab.gizbookspace.feature.bookdetails

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.github.michaelbull.result.andThen
import com.github.michaelbull.result.fold
import com.github.michaelbull.result.map
import io.gizmolab.gizbookspace.core.common.DataError
import io.gizmolab.gizbookspace.core.data.repository.BookRepository
import io.gizmolab.gizbookspace.core.data.repository.FavoritesRepository
import io.gizmolab.gizbookspace.core.model.Book
import io.gizmolab.gizbookspace.core.model.BookCopy
import io.gizmolab.gizbookspace.core.model.CopyAvailabilityPerLibrary
import io.gizmolab.gizbookspace.feature.bookdetails.presentation.LibraryAvailability
import io.gizmolab.gizbookspace.feature.bookdetails.presentation.PublicationContributorElement
import io.gizmolab.gizbookspace.feature.bookdetails.presentation.PublicationDetailElement
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlin.time.Duration.Companion.seconds

internal class PublicationDetailsViewModel(
    private val publicationId: String,
    private val bookRepository: BookRepository,
    private val favoritesRepository: FavoritesRepository,
) : ViewModel() {
    private val loaded = MutableStateFlow<BookDetailsUiState>(BookDetailsUiState.Loading)

    private val _uiState: MutableStateFlow<PublicationDetailsUIState> = MutableStateFlow(PublicationDetailsUIState.Loading)
    val uiState = _uiState.asStateFlow()

    init {
        load()

    }

    fun onLibraryClick(libraryAvailability: LibraryAvailability) {

    }

    fun onContributorClick(contributor: PublicationContributorElement) {

    }

    fun retry() = load()

    fun toggleFavorite() {
        val state = _uiState.value as? BookDetailsUiState.Success ?: return
        viewModelScope.launch {
            if (state.isFavorite) {
                favoritesRepository.removeFavorite(state.book.id)
            } else {
                favoritesRepository.addFavorite(state.book)
            }
        }
    }

    private fun load() {
        loaded.value = BookDetailsUiState.Loading
        viewModelScope.launch {
            delay(2.seconds)
            _uiState.update {
                PublicationDetailsUIState.Success(
                    publicationDetails = PublicationDetails(
                        coverUrl = "https://images.unsplash.com/photo-1543002588-bfa74002ed7e",
                        title = "1984",
                        contributors = listOf(
                            PublicationContributorElement(
                                name = "George Orwell",
                                role = "Author"
                            ),
                        ),
                        details = listOf(
                            PublicationDetailElement(description = "Έτος έκδοσης", value = "2020"),
                            PublicationDetailElement(description = "Σελίδες", value = "680"),
                            PublicationDetailElement(description = "Γλώσσα", value = "Ελληνικά"),
                            PublicationDetailElement(description = "ISBN", value = "1230985871"),
                        ),
                        totalCopies = 5,
                        totalAvailable = 3,
                        availabilityPerLibrary = listOf(
                            LibraryAvailability(
                                "Library 1", availabilityPerLibrary = CopyAvailabilityPerLibrary(
                                    1,
                                    1
                                )
                            ),
                            LibraryAvailability(
                                "Library 2", availabilityPerLibrary = CopyAvailabilityPerLibrary(
                                    0,
                                    1
                                )
                            ),
                            LibraryAvailability(
                                "Library 3", availabilityPerLibrary = CopyAvailabilityPerLibrary(
                                    2,
                                    3
                                )
                            )
                        )
                    ),
                )
            }
        }
    }

    private companion object {
        const val STOP_TIMEOUT_MILLIS = 5_000L
    }
}

internal sealed interface BookDetailsUiState {
    data object Loading : BookDetailsUiState

    data class Success(
        val book: Book,
        val copies: List<BookCopy>,
        val isFavorite: Boolean,
    ) : BookDetailsUiState

    data class Error(val error: DataError) : BookDetailsUiState
}
