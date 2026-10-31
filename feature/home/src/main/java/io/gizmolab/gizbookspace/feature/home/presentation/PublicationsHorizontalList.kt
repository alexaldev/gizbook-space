package io.gizmolab.gizbookspace.feature.home.presentation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import io.gizmolab.gizbookspace.core.designsystem.AppTheme
import io.gizmolab.gizbookspace.core.model.AvailabilityStatus
import io.gizmolab.gizbookspace.core.ui.Availability
import io.gizmolab.gizbookspace.core.ui.PublicationCover

@Composable
fun PublicationItemsHorizontalList(
    publications: List<PublicationViewItem>,
    onItemClick: (String) -> Unit = {},
    listTitle: String? = null,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxWidth()
    ) {
        if (!listTitle.isNullOrEmpty()) {
            Text(
                text = listTitle,
                style = MaterialTheme.typography.titleMedium
            )
        }
        LazyRow(
            modifier = Modifier.padding(top = if (!listTitle.isNullOrEmpty()) AppTheme.spacing.small else 0.dp),
        ) {
            items(
                items = publications,
                key = { it.id }
            ) { item ->
                PublicationItem(
                    publication = item,
                    onClick = { onItemClick(item.id) },
                    modifier = Modifier.padding(end = AppTheme.spacing.medium)
                )
            }
        }
    }
}

@Composable
fun PublicationItem(
    publication: PublicationViewItem,
    onClick: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    Card(
        onClick = onClick,
        modifier = modifier.width(140.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        )
    ) {
        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            PublicationCover(
                url = publication.coverUrl,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(140.dp)
            )
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(AppTheme.spacing.small),
                verticalArrangement = Arrangement.spacedBy(AppTheme.spacing.extraSmall)
            ) {
                Text(
                    text = publication.title,
                    modifier = Modifier.fillMaxWidth(),
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Availability(
                    availabilityStatus = publication.availabilityStatus
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun ListPreview() {
    AppTheme {
        PublicationItemsHorizontalList(
            listTitle = "Recently viewed",
            publications = listOf(
                PublicationViewItem(
                    id = "1",
                    coverUrl = "",
                    title = "Horrors in the second floor",
                    availabilityStatus = AvailabilityStatus.Available(2)
                ),
                PublicationViewItem(
                    id = "2",
                    coverUrl = "",
                    title = "1984",
                    availabilityStatus = AvailabilityStatus.AllRented
                ),
                PublicationViewItem(
                    id = "3",
                    coverUrl = "",
                    title = "To Kill a Mockingbird",
                    availabilityStatus = AvailabilityStatus.Nowhere
                )
            )
        )
    }
}
