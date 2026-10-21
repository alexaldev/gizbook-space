package io.gizmolab.gizbookspace.feature.bookdetails

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyHorizontalGrid
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import io.gizmolab.gizbookspace.core.designsystem.AppTheme
import io.gizmolab.gizbookspace.feature.bookdetails.presentation.PublicationDetail
import io.gizmolab.gizbookspace.feature.bookdetails.presentation.PublicationDetailElement

// title, summary-description, contributors, publisher, edition, Year, isbn, pages, language, series, subject(s),

// Now: title, summary, author, contributors; publisher, year, pages, languages . ISBN

@Composable
fun PublicationDetailsElements(
    details: List<PublicationDetailElement>,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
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