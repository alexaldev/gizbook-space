package io.gizmolab.gizbookspace.feature.home.presentation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import io.gizmolab.gizbookspace.core.designsystem.AppTheme
import io.gizmolab.gizbookspace.feature.home.HomeState
import io.gizmolab.gizbookspace.feature.home.HomeViewModel
import io.gizmolab.gizbookspace.feature.home.PublicationListState
import io.gizmolab.gizbookspace.feature.home.R
import org.koin.compose.viewmodel.koinViewModel

@Composable
internal fun HomeScreenRoot(
    onPublicationClick: (String) -> Unit,
    onCatalogueClick: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: HomeViewModel = koinViewModel(),
) {
    val homeState by viewModel.homeState.collectAsStateWithLifecycle()
    HomeScreen(
        homeState = homeState,
        onPublicationClick = onPublicationClick,
        onCatalogueClick = onCatalogueClick,
        modifier = modifier,
    )
}

@Composable
internal fun HomeScreen(
    homeState: HomeState,
    onPublicationClick: (String) -> Unit,
    onCatalogueClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(AppTheme.spacing.medium),
        verticalArrangement = Arrangement.spacedBy(AppTheme.spacing.large)
    ) {
        Text(
            text = stringResource(R.string.open_library_network),
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = AppTheme.spacing.small),
            textAlign = TextAlign.Center,
            style = MaterialTheme.typography.titleLarge,
            color = MaterialTheme.colorScheme.primary,
        )

        RecentlyAddedSection(
            state = homeState.recentlyAdded,
            onPublicationClick = onPublicationClick
        )

        RecentlySeenSection(
            state = homeState.recentlySeen,
            onPublicationClick = onPublicationClick,
            onCatalogueClick = onCatalogueClick
        )
    }
}

@Composable
private fun RecentlyAddedSection(
    state: PublicationListState,
    onPublicationClick: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(AppTheme.spacing.small)
    ) {
        Text(
            text = stringResource(R.string.home_recently_added),
            style = MaterialTheme.typography.titleMedium
        )
        when (state) {
            PublicationListState.Loading -> {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(180.dp),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator()
                }
            }
            is PublicationListState.Error -> {
                Text(
                    text = state.message.ifEmpty { "Failed to load" },
                    color = MaterialTheme.colorScheme.error,
                    style = MaterialTheme.typography.bodySmall
                )
            }
            is PublicationListState.Success -> {
                if (state.items.isNotEmpty()) {
                    PublicationItemsHorizontalList(
                        publications = state.items,
                        onItemClick = onPublicationClick
                    )
                } else {
                    Text(
                        text = stringResource(R.string.home_no_recent_additions),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(vertical = AppTheme.spacing.medium)
                    )
                }
            }
        }
    }
}

@Composable
private fun RecentlySeenSection(
    state: PublicationListState,
    onPublicationClick: (String) -> Unit,
    onCatalogueClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier.fillMaxWidth(),
    ) {
        Text(
            text = stringResource(R.string.home_recently_seen),
            style = MaterialTheme.typography.titleMedium
        )
        when (state) {
            PublicationListState.Loading -> {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(180.dp),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator()
                }
            }
            is PublicationListState.Error -> {
                Text(
                    text = state.message.ifEmpty { "Failed to load" },
                    color = MaterialTheme.colorScheme.error,
                    style = MaterialTheme.typography.bodySmall
                )
            }
            is PublicationListState.Success -> {
                if (state.items.isNotEmpty()) {
                    PublicationItemsHorizontalList(
                        publications = state.items,
                        onItemClick = onPublicationClick
                    )
                } else {
                    Button(
                        onClick = onCatalogueClick,
                        modifier = Modifier
                            .padding(vertical = AppTheme.spacing.large)
                            .align(Alignment.Center),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.9f)
                        ),

                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(text = stringResource(R.string.home_go_to_catalogue))
                            Spacer(modifier = Modifier.width(AppTheme.spacing.small))
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                                contentDescription = null
                            )
                        }
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun HomeScreenPreview() {
    AppTheme {
        HomeScreen(
            homeState = HomeState(
                recentlyAdded = PublicationListState.Success(
                    listOf(
                        PublicationViewItem("1", "", "Book 1"),
                        PublicationViewItem("2", "", "Book 2")
                    )
                ),
                recentlySeen = PublicationListState.Success(listOf()
//                    PublicationViewItem("1", "", "Book 1"),
//                    PublicationViewItem("2", "", "Book 2")
//                )
            )
            ),
            onPublicationClick = {},
            onCatalogueClick = {}
        )
    }
}
