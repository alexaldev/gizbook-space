package io.gizmolab.gizbookspace.feature.bookdetails.presentation

import android.R.attr.text
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import io.gizmolab.gizbookspace.core.designsystem.AppTheme
import io.gizmolab.gizbookspace.core.model.AvailabilityStatus
import io.gizmolab.gizbookspace.feature.bookdetails.R

@Composable
fun AvailabilityHeader(
    totalCopiesCount: Int,
    totalAvailable: Int,
    modifier: Modifier = Modifier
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
        Row(
            modifier = Modifier.padding(end = AppTheme.spacing.medium),
            verticalAlignment = Alignment.CenterVertically
        ) {
//            Text(
//                text = stringResource(R.string.total_copies, totalCopiesCount),
//            )
//            Spacer(modifier = Modifier.size(AppTheme.spacing.small))
            Text(
                text = stringResource(R.string.total_available, totalAvailable, totalCopiesCount),
            )
        }

    }
}

@Composable
fun LibrariesAvailabilityList(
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
fun PublicationContributorsList(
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
fun PublicationDetail(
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
fun LibraryAvailabilityListItem(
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
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )
            Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                contentDescription = null,
                modifier = Modifier.clickable(onClick = {onLibraryClick?.invoke(libraryAvailability)})
            )
        }
        Surface(
            modifier = Modifier.padding(top = AppTheme.spacing.small),
            shape = MaterialTheme.shapes.small,
            color = if (libraryAvailability.availabilityPerLibrary.copiesLeft > 0)
                MaterialTheme.colorScheme.tertiaryContainer else MaterialTheme.colorScheme.errorContainer
        ) {
            Text(
                modifier = Modifier.padding(all = AppTheme.spacing.small),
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
        availability.availabilityPerLibrary.copiesLeft, availability.availabilityPerLibrary.totalAvailable
    )
}

@Composable
fun PublicationContributorElement(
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

@Preview
@Composable
@Suppress("UnusedPrivateMember")
private fun PublicationDetailPreview() {
    AppTheme {
        PublicationDetail(element = PublicationDetailElement(description = "Pages", value = "300"))
    }
}

@Preview(showBackground = true)
@Composable
@Suppress("UnusedPrivateMember")
private fun AvailabilityHeaderPreview() {
    AppTheme {
        AvailabilityHeader(totalCopiesCount = 10, totalAvailable = 5)
    }
}

