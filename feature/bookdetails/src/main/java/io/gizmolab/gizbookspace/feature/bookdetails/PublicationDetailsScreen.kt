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
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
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
import org.koin.androidx.compose.koinViewModel
import org.koin.core.parameter.parametersOf

private const val GRID_COLUMNS = 3
private const val MOCK_TOTAL_COPIES = 3

@Composable
internal fun PublicationDetailsScreenRoot(
    publicationId: String,
    modifier: Modifier = Modifier,
    viewModel: PublicationDetailsViewModel = koinViewModel { parametersOf(publicationId) }
) {

    val uiState: PublicationDetailsUIState by viewModel.uiState.collectAsStateWithLifecycle()

    Scaffold(
        modifier = modifier
    ) { innerPadding ->
        val contentModifier = Modifier.padding(innerPadding)

        PublicationDetailsScreen(
            uiState = uiState,
            modifier = contentModifier,
            onLibraryClick = viewModel::onLibraryClick,
            onContributorClick = viewModel::onContributorClick
        )
    }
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
        Text(
            text = publicationDetails.title,
            modifier = Modifier.padding(all = AppTheme.spacing.medium),
            style = MaterialTheme.typography.headlineMedium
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
            columns = GridCells.Fixed(GRID_COLUMNS),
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
@Suppress("UnusedPrivateMember")
private fun PublicationDetailsElementsPreview() {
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
@Suppress("UnusedPrivateMember")
private fun SuccessDetailsScreenPreview() {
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
                            MOCK_TOTAL_COPIES
                        )
                    )
                )
            ),
        )
    }
}
