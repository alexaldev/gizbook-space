package io.gizmolab.gizbookspace.feature.libraries.presentation

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import io.gizmolab.gizbookspace.core.designsystem.AppTheme
import io.gizmolab.gizbookspace.feature.libraries.R

/**
 * A composable displaying library details and contact actions, styled similarly
 * to PublicationDetailsElements.
 */
@Composable
fun LibraryDetails(
    viewItem: LibraryDetailsViewItem,
    modifier: Modifier = Modifier,
    actions: LibraryContactActions = LibraryContactActions(),
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant,
        ),
    ) {
        Column(
            modifier = Modifier.padding(AppTheme.spacing.medium),
            verticalArrangement = Arrangement.spacedBy(AppTheme.spacing.medium),
        ) {
            LibraryDetailsHeader(
                name = viewItem.name,
                description = viewItem.description,
            )

            val hasContactInfo = viewItem.hasContactInfo()

            if (hasContactInfo) {
                HorizontalDivider(
                    thickness = 1.dp,
                    color = MaterialTheme.colorScheme.outlineVariant,
                )

                LibraryContactDetails(
                    viewItem = viewItem,
                    actions = actions,
                )
            }
        }
    }
}

@Composable
private fun LibraryDetailsHeader(
    name: String,
    description: String?,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(AppTheme.spacing.extraSmall),
    ) {
        if (name.isNotBlank()) {
            Text(
                text = name,
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
        if (!description.isNullOrBlank()) {
            Text(
                text = description,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
}

@Composable
private fun LibraryContactDetails(
    viewItem: LibraryDetailsViewItem,
    actions: LibraryContactActions,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(AppTheme.spacing.medium),
    ) {
        if (!viewItem.address.isNullOrBlank()) {
            AddressDetailElement(
                address = viewItem.address,
                intentUri = viewItem.mapIntentUri,
                onAddressClick = actions.onAddressClick,
            )
        }

        if (!viewItem.phone.isNullOrBlank()) {
            PhoneDetailElement(
                phone = viewItem.phone,
                href = viewItem.phoneHref,
                onPhoneClick = actions.onPhoneClick,
            )
        }

        if (!viewItem.email.isNullOrBlank()) {
            EmailDetailElement(
                email = viewItem.email,
                href = viewItem.emailHref,
                onEmailClick = actions.onEmailClick,
            )
        }

        if (!viewItem.website.isNullOrBlank()) {
            WebsiteDetailElement(
                website = viewItem.website,
                href = viewItem.websiteHref,
                onWebsiteClick = actions.onWebsiteClick,
            )
        }
    }
}

@Composable
private fun AddressDetailElement(
    address: String,
    intentUri: String?,
    onAddressClick: ((address: String, mapIntentUri: String) -> Unit)?,
) {
    ContactDetailElement(
        label = stringResource(R.string.library_address),
        value = address,
        isAction = intentUri != null,
        onClick = if ((intentUri != null) && (onAddressClick != null)) {
            { onAddressClick(address, intentUri) }
        } else {
            null
        },
    )
}

@Composable
private fun PhoneDetailElement(
    phone: String,
    href: String?,
    onPhoneClick: ((phoneHref: String) -> Unit)?,
) {
    ContactDetailElement(
        label = stringResource(R.string.library_phone),
        value = phone,
        isAction = !href.isNullOrBlank(),
        onClick = if ((!href.isNullOrBlank()) && (onPhoneClick != null)) {
            { onPhoneClick(href) }
        } else {
            null
        },
    )
}

@Composable
private fun EmailDetailElement(
    email: String,
    href: String?,
    onEmailClick: ((emailHref: String) -> Unit)?,
) {
    ContactDetailElement(
        label = stringResource(R.string.library_email),
        value = email,
        isAction = !href.isNullOrBlank(),
        onClick = if ((!href.isNullOrBlank()) && (onEmailClick != null)) {
            { onEmailClick(href) }
        } else {
            null
        },
    )
}

@Composable
private fun WebsiteDetailElement(
    website: String,
    href: String?,
    onWebsiteClick: ((websiteHref: String) -> Unit)?,
) {
    ContactDetailElement(
        label = stringResource(R.string.library_website),
        value = website,
        isAction = !href.isNullOrBlank(),
        onClick = if ((!href.isNullOrBlank()) && (onWebsiteClick != null)) {
            { onWebsiteClick(href) }
        } else {
            null
        },
    )
}

@Composable
private fun ContactDetailElement(
    label: String,
    value: String,
    isAction: Boolean,
    modifier: Modifier = Modifier,
    onClick: (() -> Unit)? = null,
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .then(
                if (onClick != null) {
                    Modifier.clickable(onClick = onClick)
                } else {
                    Modifier
                },
            ),
        verticalArrangement = Arrangement.spacedBy(AppTheme.spacing.extraSmall),
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.8f),
        )
        Text(
            text = value,
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = FontWeight.Bold,
            color = if (isAction) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun LibraryDetailsFullPreview() {
    AppTheme {
        LibraryDetails(
            viewItem = LibraryDetailsViewItem(
                name = "Κεντρική Βιβλιοθήκη",
                description = "Δημόσια κεντρική βιβλιοθήκη με μεγάλη συλλογή βιβλίων και σπάνιων εκδόσεων.",
                address = "Πανεπιστημίου 28\n106 79 Αθήνα",
                phone = "+30 210 1234567",
                email = "info@library.gr",
                website = "https://www.library.gr",
            ),
            modifier = Modifier.padding(16.dp),
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun LibraryDetailsPartialPreview() {
    AppTheme {
        LibraryDetails(
            viewItem = LibraryDetailsViewItem(
                name = "Βιβλιοθήκη Τμήματος",
                description = "Ακαδημαϊκή βιβλιοθήκη",
                phone = "210 9876543",
                phoneHref = null, // Plain text test
            ),
            modifier = Modifier.padding(16.dp),
        )
    }
}
