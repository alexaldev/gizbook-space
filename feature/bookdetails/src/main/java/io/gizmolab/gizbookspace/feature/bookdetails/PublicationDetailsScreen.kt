package io.gizmolab.gizbookspace.feature.bookdetails

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import io.gizmolab.gizbookspace.core.designsystem.AppTheme
import io.gizmolab.gizbookspace.core.model.CopyAvailabilityPerLibrary
import io.gizmolab.gizbookspace.core.ui.ErrorState
import io.gizmolab.gizbookspace.core.ui.LoadingState
import io.gizmolab.gizbookspace.core.ui.PublicationCover
import io.gizmolab.gizbookspace.feature.bookdetails.presentation.LibrariesAvailabilityList
import io.gizmolab.gizbookspace.feature.bookdetails.presentation.LibraryAvailability
import io.gizmolab.gizbookspace.feature.bookdetails.presentation.PublicationContributorElement
import io.gizmolab.gizbookspace.feature.bookdetails.presentation.PublicationContributorsList
import io.gizmolab.gizbookspace.feature.bookdetails.presentation.PublicationDetail
import io.gizmolab.gizbookspace.feature.bookdetails.presentation.PublicationDetailElement

@Composable
internal fun PublicationDetailsScreenRoot(
    viewModel: BookDetailsViewModel,
    modifier: Modifier = Modifier
) {

}


@Composable
internal fun PublicationDetailsScreen(
    uiState: PublicationDetailsUIState,
    modifier: Modifier = Modifier,
    onLibraryClick: (LibraryAvailability) -> Unit = {},
    onContributorClick: (PublicationContributorElement) -> Unit = {}
) {
    when (uiState) {
        is PublicationDetailsUIState.Error -> ErrorState(error = uiState.error, modifier)
        PublicationDetailsUIState.Loading -> LoadingState(modifier)
        is PublicationDetailsUIState.Success -> {
            SuccessDetailsScreen(
                uiState.publicationDetails,
                onLibraryClick = onLibraryClick,
                onContributorClick = onContributorClick,
                modifier = modifier
            )
        }
    }
}

@Composable
fun SuccessDetailsScreen(
    publicationDetails: PublicationDetails,
    modifier: Modifier = Modifier,
    onLibraryClick: (LibraryAvailability) -> Unit = {},
    onContributorClick: (PublicationContributorElement) -> Unit = {}
) {
    Column(
        modifier = modifier
            .fillMaxSize(),
    ) {
        PublicationCover(
            url = publicationDetails.coverUrl,
            modifier = Modifier.fillMaxWidth().height(150.dp)
        )
        PublicationContributorsList(
            contributors = publicationDetails.contributors,
            onContributorClick = onContributorClick,
            modifier = Modifier.padding(horizontal = AppTheme.spacing.medium)
        )
        PublicationDetailsElements(
            details = publicationDetails.details,
            modifier = Modifier.padding(vertical = AppTheme.spacing.medium, horizontal = AppTheme.spacing.small)
        )
        LibrariesAvailabilityList(
            availabilities = publicationDetails.availabilityPerLibrary,
            totalAvailable = publicationDetails.totalAvailable,
            totalCopies = publicationDetails.totalCopies,
            onLibraryClick = onLibraryClick
        )
    }
}

// title, summary-description, contributors, publisher, edition, Year, isbn, pages, language, series, subject(s),

// Now: title, summary, author, contributors; publisher, year, pages, languages . ISBN

@Composable
fun PublicationDetailsElements(
    details: List<PublicationDetailElement>,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
    ) {
        LazyVerticalGrid(
            columns = GridCells.Fixed(3),
            modifier = Modifier.padding(AppTheme.spacing.medium),
            verticalArrangement = Arrangement.spacedBy(AppTheme.spacing.medium)
        ) {
            items(details.size) { index ->
                PublicationDetail(element = details[index])
            }
        }
    }
}

@Composable
@Preview
fun PublicationDetailsElementsPreview() {
    MaterialTheme {
        PublicationDetailsElements(
            details = listOf(
                PublicationDetailElement(description = "Έτος έκδοσης", value = "2020"),
                PublicationDetailElement(description = "Σελίδες", value = "680"),
                PublicationDetailElement(description = "Γλώσσα", value = "Ελληνικά"),
                PublicationDetailElement(description = "ISBN", value = "1230985871"),
            )
        )
    }
}

@Composable
@Preview(showBackground = true)
fun SuccessDetailsScreenPreview() {
    AppTheme {
        SuccessDetailsScreen(
            publicationDetails = PublicationDetails(
                coverUrl = "https://images.unsplash.com/photo-1543002588-bfa74002ed7e",
                title = "1984",
                contributors = listOf(
                    PublicationContributorElement(
                        name = "George Orwell",
                        role = "Author"
                    ),
                    PublicationContributorElement(
                        name = "George Orwell",
                        role = "Author"
                    ),
                    PublicationContributorElement(
                        name = "George Orwell",
                        role = "Author"
                    )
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