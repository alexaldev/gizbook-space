package io.gizmolab.gizbookspace.feature.bookdetails

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import io.gizmolab.gizbookspace.core.designsystem.AppTheme
import io.gizmolab.gizbookspace.core.model.CopyAvailabilityPerLibrary
import io.gizmolab.gizbookspace.core.ui.ErrorState
import io.gizmolab.gizbookspace.core.ui.LoadingState
import io.gizmolab.gizbookspace.core.ui.PublicationCover
import io.gizmolab.gizbookspace.feature.bookdetails.presentation.LibraryAvailability
import io.gizmolab.gizbookspace.feature.bookdetails.presentation.PublicationContributorElement
import io.gizmolab.gizbookspace.feature.bookdetails.presentation.PublicationDetailElement
import org.koin.androidx.compose.koinViewModel
import org.koin.core.parameter.parametersOf

private const val GRID_COLUMNS = 3
private const val MOCK_TOTAL_COPIES = 3

@Composable
internal fun PublicationDetailsScreenRoot(
    publicationId: String,
    onOverviewClick: (title: String, overview: String) -> Unit,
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
            onContributorClick = viewModel::onContributorClick,
            onOverviewClick = onOverviewClick
        )
    }
}

@Composable
internal fun PublicationDetailsScreen(
    uiState: PublicationDetailsUIState,
    modifier: Modifier = Modifier,
    onLibraryClick: (LibraryAvailability) -> Unit = {},
    onContributorClick: (PublicationContributorElement) -> Unit = {},
    onOverviewClick: (title: String, overview: String) -> Unit = { _, _ -> }
) {
    when (uiState) {
        is PublicationDetailsUIState.Error -> ErrorState(error = uiState.error, modifier)
        PublicationDetailsUIState.Loading -> LoadingState(modifier)
        is PublicationDetailsUIState.Success -> {
            SuccessDetailsScreen(
                uiState.publicationDetails,
                onLibraryClick = onLibraryClick,
                onContributorClick = onContributorClick,
                onOverviewClick = onOverviewClick,
                modifier = modifier
            )
        }
    }
}

@Composable
private fun SuccessDetailsScreen(
    publicationDetails: PublicationDetails,
    modifier: Modifier = Modifier,
    onLibraryClick: (LibraryAvailability) -> Unit = {},
    onContributorClick: (PublicationContributorElement) -> Unit = {},
    onOverviewClick: (title: String, overview: String) -> Unit = { _, _ -> }
) {
    Column(
        modifier = modifier
            .fillMaxSize(),
    ) {
        PublicationCover(
            url = publicationDetails.coverUrl,
            modifier = Modifier.fillMaxWidth().height(150.dp)
        )
        TitleAndOverview(
            title = publicationDetails.title,
            overview = publicationDetails.overview,
            onOverviewClick = { onOverviewClick(publicationDetails.title, publicationDetails.overview) }
        )

        PublicationContributorsList(
            contributors = publicationDetails.contributors,
            onContributorClick = onContributorClick,
            modifier = Modifier.padding(horizontal = AppTheme.spacing.medium)
        )
        PublicationDetailsElements(
            details = publicationDetails.details,
            modifier = Modifier.padding(
                top = AppTheme.spacing.medium,
                start = AppTheme.spacing.small,
                end = AppTheme.spacing.small
            )
        )
        HorizontalDivider(
            thickness = 2.dp,
            modifier = Modifier.padding(horizontal = AppTheme.spacing.small, vertical = AppTheme.spacing.medium)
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
private fun TitleAndOverview(
    title: String,
    overview: String,
    onOverviewClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier.fillMaxWidth().padding(all = AppTheme.spacing.medium)
    ) {
        Text(
            text = title,
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clickable(onClick = onOverviewClick),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = overview,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                style = MaterialTheme.typography.bodyMedium,
                modifier = Modifier
                    .weight(1f)
                    .padding(top = AppTheme.spacing.small)
            )
            Spacer(modifier = Modifier.size(AppTheme.spacing.medium))
            Icon(
                imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                contentDescription = null,
                modifier = Modifier
                    .size(16.dp)
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun PublicationOverviewScreen(
    title: String,
    overview: String,
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Scaffold(
        modifier = modifier,
        topBar = {
            TopAppBar(
                title = { Text(text = stringResource(R.string.overview_of_title, title)) },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = stringResource(R.string.bookdetails_back),
                        )
                    }
                },
            )
        },
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(AppTheme.spacing.medium),
        ) {
            Text(
                text = overview,
                style = MaterialTheme.typography.bodyLarge,
            )
        }
    }
}

@Composable
private fun PublicationDetailsElements(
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
private fun AvailabilityHeader(
    totalCopiesCount: Int,
    totalAvailable: Int,
    modifier: Modifier = Modifier.Companion
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            modifier = Modifier.padding(start = AppTheme.spacing.medium),
            text = stringResource(R.string.availability_per_library),
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold
        )
        Text(
            modifier = Modifier.padding(end = AppTheme.spacing.medium),
            text = stringResource(R.string.total_available, totalAvailable, totalCopiesCount),
            style = MaterialTheme.typography.labelSmall
        )
    }
}

@Composable
private fun LibrariesAvailabilityList(
    availabilities: List<LibraryAvailability>,
    totalCopies: Int,
    totalAvailable: Int,
    modifier: Modifier = Modifier,
    onLibraryClick: ((LibraryAvailability) -> Unit)? = null
) {
    Column(
        modifier = modifier.fillMaxWidth()
    ) {
        AvailabilityHeader(
            totalCopiesCount = totalCopies,
            totalAvailable = totalAvailable
        )
        LazyColumn(
            modifier = Modifier.padding(top = AppTheme.spacing.small),
            contentPadding = PaddingValues(all = AppTheme.spacing.small),
            verticalArrangement = Arrangement.spacedBy(AppTheme.spacing.medium),

            ) {
            items(availabilities.size) {
                LibraryAvailabilityListItem(
                    libraryAvailability = availabilities[it],
                    onLibraryClick = onLibraryClick
                )
                if (it < availabilities.size - 1) HorizontalDivider(
                    modifier = Modifier.padding(top = AppTheme.spacing.small)
                )
            }
        }
    }
}

@Composable
private fun PublicationContributorsList(
    contributors: List<PublicationContributorElement>,
    modifier: Modifier = Modifier,
    onContributorClick: ((PublicationContributorElement) -> Unit)? = null
) {

    LazyColumn(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(AppTheme.spacing.small)
    ) {
        items(contributors.size) {
            PublicationContributorElement(
                contributorElement = contributors[it],
                onContributorClick = onContributorClick
            )
        }
    }
}

@Composable
private fun PublicationDetail(
    element: PublicationDetailElement,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier,
    ) {
        Text(
            text = element.description,
            style = MaterialTheme.typography.bodyMedium
        )
        Text(
            text = element.value,
            style = MaterialTheme.typography.labelLarge,
            fontWeight = FontWeight.Bold
        )
    }
}

@Composable
private fun LibraryAvailabilityListItem(
    libraryAvailability: LibraryAvailability,
    onLibraryClick: ((LibraryAvailability) -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxWidth()
    ) {

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = libraryAvailability.libraryName,
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Bold
            )
            Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                contentDescription = null,
                modifier = Modifier
                    .size(16.dp)
                    .clickable(onClick = { onLibraryClick?.invoke(libraryAvailability) })
            )
        }
        Surface(
            modifier = Modifier.padding(top = AppTheme.spacing.small),
            shape = MaterialTheme.shapes.small,
            color = if (libraryAvailability.availabilityPerLibrary.copiesLeft > 0)
                MaterialTheme.colorScheme.tertiaryContainer else MaterialTheme.colorScheme.errorContainer
        ) {
            Text(
                modifier = Modifier.padding(all = AppTheme.spacing.extraSmall),
                style = MaterialTheme.typography.labelSmall,
                text = textForAvailability(libraryAvailability)
            )
        }
    }
}

@Composable
private fun textForAvailability(availability: LibraryAvailability): String {
    if (availability.availabilityPerLibrary.copiesLeft == 0) return stringResource(R.string.all_rented)

    return stringResource(
        R.string.copies_left_from_available,
        availability.availabilityPerLibrary.copiesLeft,
        availability.availabilityPerLibrary.totalAvailable
    )
}

@Composable
private fun PublicationContributorElement(
    contributorElement: PublicationContributorElement,
    modifier: Modifier = Modifier,
    onContributorClick: ((PublicationContributorElement) -> Unit)? = null
) {
    Row(
        modifier = modifier.fillMaxWidth()
    ) {
        Text(
            text = contributorElement.role,
            style = MaterialTheme.typography.labelSmall
        )
        Spacer(modifier = Modifier.size(AppTheme.spacing.medium))
        Text(
            text = contributorElement.name,
            style = MaterialTheme.typography.labelMedium,
            modifier = Modifier.clickable(enabled = onContributorClick != null, onClick = {
                onContributorClick?.invoke(contributorElement)
            })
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
                ),
                overview = "This is the overview of the book".repeat(3)
            ),
        )
    }
}
