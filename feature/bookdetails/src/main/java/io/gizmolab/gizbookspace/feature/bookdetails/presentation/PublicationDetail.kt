package io.gizmolab.gizbookspace.feature.bookdetails.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import io.gizmolab.gizbookspace.core.designsystem.AppTheme

@Composable
fun PublicationDetail(
    element: PublicationDetailElement,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.background(MaterialTheme.colorScheme.surface),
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

@Preview
@Composable
fun PublicationDetailPreview() {
    AppTheme {
        PublicationDetail(element = PublicationDetailElement(description = "Pages", value = "300"))
    }
}