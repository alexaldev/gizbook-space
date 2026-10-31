@file:Suppress("TooManyFunctions", "UnusedPrivateMember")

package io.gizmolab.gizbookspace.core.ui

import android.content.Context
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.pluralStringResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import coil3.request.ImageRequest
import coil3.request.crossfade
import io.gizmolab.gizbookspace.core.designsystem.AppTheme
import io.gizmolab.gizbookspace.core.model.AvailabilityStatus
import io.gizmolab.gizbookspace.core.model.PublicationType
import io.gizmolab.gizbookspace.core.model.SearchResultGroup

@Composable
fun PublicationsList(
    items: List<PublicationViewItem>,
    onClick: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(all = AppTheme.spacing.medium),
        verticalArrangement = Arrangement.spacedBy(AppTheme.spacing.medium),
        content = {
            items(
                count = items.size,
                key = { index -> items[index].id.ifEmpty { index } }
            ) { index ->
                PublicationRowCard(
                    publicationViewItem = items[index],
                    onClick = onClick

                )
            }
        }
    )
}

@Composable
private fun PublicationRowCard(
    publicationViewItem: PublicationViewItem,
    onClick: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    Card(
        modifier = modifier.fillMaxWidth().clickable(onClick = {onClick(publicationViewItem.id)}),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant,
        ),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(150.dp),
        ) {
            PublicationCover(
                url = publicationViewItem.coverUrl,
                modifier = Modifier
                    .width(100.dp)
                    .fillMaxHeight()
            )
            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()
                    .padding(AppTheme.spacing.medium),
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = publicationViewItem.title,
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
                PublicationTypeLabel(
                    modifier = Modifier.padding(bottom = AppTheme.spacing.medium),
                    context = LocalContext.current,
                    publicationType = publicationViewItem.publicationType
                )
                Availability(
                    availabilityStatus = publicationViewItem.availabilityStatus
                )
            }
        }
    }
}

@Composable
fun Availability(
    availabilityStatus: AvailabilityStatus,
    modifier: Modifier = Modifier
) {
    val text = when (availabilityStatus) {
        is AvailabilityStatus.Available -> pluralStringResource(
            R.plurals.available_in_library,
            availabilityStatus.librariesCount,
            availabilityStatus.librariesCount
        )
        AvailabilityStatus.AllRented -> stringResource(R.string.all_copies_rented)
        AvailabilityStatus.Nowhere -> stringResource(R.string.not_available)
    }

    Surface(
        modifier = modifier,
        shape = MaterialTheme.shapes.medium,
        color = surfaceColorForAvailability(availabilityStatus)
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.labelSmall,
            color = textColorForAvailability(availabilityStatus),
            modifier = Modifier.padding(
                horizontal = AppTheme.spacing.small,
                vertical = AppTheme.spacing.small
            ),

        )
    }
}

@Composable
private fun surfaceColorForAvailability(availabilityStatus: AvailabilityStatus) = when (availabilityStatus) {
    AvailabilityStatus.AllRented -> MaterialTheme.colorScheme.errorContainer
    is AvailabilityStatus.Available -> MaterialTheme.colorScheme.tertiaryContainer
    AvailabilityStatus.Nowhere -> MaterialTheme.colorScheme.surfaceVariant
}

@Composable
private fun textColorForAvailability(availabilityStatus: AvailabilityStatus) = when (availabilityStatus) {
    AvailabilityStatus.AllRented -> MaterialTheme.colorScheme.onErrorContainer
    is AvailabilityStatus.Available -> MaterialTheme.colorScheme.onTertiaryContainer
    AvailabilityStatus.Nowhere -> MaterialTheme.colorScheme.onSurfaceVariant
}

@Composable
private fun PublicationTypeLabel(
    context: Context,
    publicationType: PublicationType,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        shape = MaterialTheme.shapes.small,
        color = MaterialTheme.colorScheme.primaryContainer
    ) {
        Text(
            text = textForPublicationType(context, publicationType),
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onPrimaryContainer,
            modifier = Modifier.padding(
                horizontal = AppTheme.spacing.small,
                vertical = AppTheme.spacing.extraSmall
            )
        )
    }
}

private fun textForPublicationType(context: Context, type: PublicationType) = when (type) {
    PublicationType.Book -> context.getString(R.string.book)
    PublicationType.Magazine -> context.getString(R.string.magazine)
    PublicationType.Brochure -> context.getString(R.string.brochure)
}

@Composable
fun PublicationCover(
    modifier: Modifier = Modifier,
    url: String = "",
) {
    val context = LocalContext.current

    Box(
        modifier = modifier.background(MaterialTheme.colorScheme.surface),
        contentAlignment = Alignment.Center
    ) {
        if (url.isBlank()) {
            Icon(
                painter = painterResource(R.drawable.ic_book),
                contentDescription = "Publication Cover",
                tint = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.6f)
            )
        } else {
            AsyncImage(
                model = ImageRequest.Builder(context)
                    .data(url)
                    .crossfade(true)
                    .build(),
                placeholder = painterResource(R.drawable.ic_book),
                error = painterResource(R.drawable.ic_book),
                contentDescription = "Publication Cover",
                contentScale = ContentScale.Crop,
                alignment = Alignment.Center,
                modifier = Modifier.fillMaxSize()
            )
        }
    }
}

@Preview
@Composable
private fun PublicationRowCardPreview() {
    AppTheme {
        PublicationRowCard(
            PublicationViewItem(
                coverUrl = "",
                title = "How i lived with my demons",
                publicationType = PublicationType.Brochure,
                searchResultGroup = SearchResultGroup.Catalogue,
                availabilityStatus = AvailabilityStatus.AllRented
            ),
            onClick = {},
            modifier = Modifier.padding(AppTheme.spacing.medium)
        )
    }
}
