package io.gizmolab.gizbookspace.feature.libraries.presentation

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import io.gizmolab.gizbookspace.core.designsystem.AppTheme
import io.gizmolab.gizbookspace.core.ui.ListItemCard
import io.gizmolab.gizbookspace.core.ui.ListResult
import io.gizmolab.gizbookspace.core.ui.LoadableListState
import io.gizmolab.gizbookspace.core.ui.ScreenTitleText
import io.gizmolab.gizbookspace.feature.libraries.R
import org.koin.androidx.compose.koinViewModel

@Composable
fun LibrariesScreen(
    onLibraryClick: (String) -> Unit,
    modifier: Modifier = Modifier,
    viewModel: LibrariesViewModel = koinViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    LibrariesList(
        state = state,
        modifier = modifier,
        onItemClick = onLibraryClick
    )
}

@Composable
fun LibrariesList(
    state: LoadableListState<LibraryViewItem>,
    onItemClick: (String) -> Unit,
    modifier: Modifier = Modifier
) {

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(AppTheme.spacing.medium)
    ) {

        ScreenTitleText(
            text = stringResource(R.string.network_libraries),
        )

        ListResult(
            state = state,
        ) { libraries ->
            LazyColumn(
                modifier = Modifier.fillMaxSize().padding(top = AppTheme.spacing.medium),
                verticalArrangement = Arrangement.spacedBy(AppTheme.spacing.medium)
            ) {
                items(
                    count = libraries.size
                ) {
                    LibraryItem(libraries[it], onItemClick)
                }
            }
        }
    }
}

@Composable
fun LibraryItem(
    viewItem: LibraryViewItem,
    onClick: (String) -> Unit,
    modifier: Modifier = Modifier
) {

    ListItemCard(
        modifier = modifier
            .clickable(onClick = { onClick(viewItem.title) })
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(all = AppTheme.spacing.small),
        ) {
            Column(
                modifier = Modifier.align(Alignment.CenterStart),
                verticalArrangement = Arrangement.spacedBy(AppTheme.spacing.extraSmall)
            ) {
                Text(
                    text = viewItem.title,
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.primary
                )
                Text(
                    text = viewItem.description,
                    style = MaterialTheme.typography.labelSmall
                )
            }
            Icon(
                imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                contentDescription = "Open library ${viewItem.title}",
                modifier = Modifier.align(Alignment.CenterEnd)

            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun LbrariesListPreview() {
    AppTheme {
        LibrariesList(
            state = LoadableListState.Success(
                listOf(
                    LibraryViewItem("1", "Library 1 description"),
                    LibraryViewItem("2", "Library 2 description"),
                    LibraryViewItem("3", "Library 3 description"),
                    LibraryViewItem("4", "Library 4 description"),
                    LibraryViewItem("5", "Library 5 description"),
                    LibraryViewItem("6", ""),
                    LibraryViewItem("7", ""),
                    LibraryViewItem("8", ""),
                )
            ),
            onItemClick = {}
        )
    }
}