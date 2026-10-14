package io.gizmolab.gizbookspace.feature.settings.screens

import android.content.ActivityNotFoundException
import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.LinkAnnotation
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextLinkStyles
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.withLink
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import io.gizmolab.gizbookspace.core.designsystem.AppTheme
import io.gizmolab.gizbookspace.feature.settings.AboutViewModel
import io.gizmolab.gizbookspace.feature.settings.R
import io.gizmolab.gizbookspace.feature.settings.domain.AboutContent
import io.gizmolab.gizbookspace.feature.settings.domain.TroubleShootingContent

@Composable
fun AboutScreenRoot(
    viewModel: AboutViewModel,
    onBackClick: (() -> Unit)? = null,
    modifier: Modifier = Modifier,
) {
    val aboutContent by viewModel.aboutContent.collectAsStateWithLifecycle()

    AboutScreen(
        aboutContent = aboutContent,
        onBackClick = onBackClick,
        modifier = modifier,
        onContactUsClick = viewModel::onContactUsClick
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AboutScreen(
    aboutContent: AboutContent,
    onBackClick: (() -> Unit)? = null,
    onContactUsClick: () -> Unit = {},
    modifier: Modifier = Modifier,
) {
    Scaffold(
        modifier = modifier,
        topBar = {
            TopAppBar(
                title = { Text(text = stringResource(R.string.settings_about)) },
                navigationIcon = {
                    if (onBackClick != null) {
                        IconButton(onClick = onBackClick) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                contentDescription = stringResource(R.string.settings_back),
                            )
                        }
                    }
                },
            )
        },
    ) { innerPadding ->
        Column(
            modifier =
                Modifier
                    .fillMaxWidth()
                    .padding(innerPadding)
                    .padding(AppTheme.spacing.medium),
            verticalArrangement = Arrangement.spacedBy(AppTheme.spacing.medium),
        ) {
            Text(
                modifier = Modifier.fillMaxWidth(),
                text = "Open Library Network",
                textAlign = TextAlign.Center,
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.primary,
            )

            VisionContent()
            HowItWorksContent()

            FooterContent(
                aboutContent = aboutContent,
                onContactUsClick = onContactUsClick
            )
        }
    }
}

@Composable
private fun VisionContent(modifier: Modifier = Modifier) {
    Card(
        modifier = modifier.fillMaxWidth(),
    ) {
        Column(
            modifier = Modifier.padding(AppTheme.spacing.medium),
            verticalArrangement = Arrangement.spacedBy(AppTheme.spacing.small),
        ) {
            Text(
                text = stringResource(R.string.our_vision),
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.primary,
            )
            Text(
                text = stringResource(R.string.vision_explanation),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
}

@Composable
private fun HowItWorksContent(modifier: Modifier = Modifier) {
    Card(
        modifier = modifier.fillMaxWidth(),
    ) {
        Column(
            modifier = Modifier.padding(AppTheme.spacing.medium),
            verticalArrangement = Arrangement.spacedBy(AppTheme.spacing.small),
        ) {
            Text(
                text = stringResource(R.string.how_it_works),
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.primary,
            )
            Text(
                text = stringResource(R.string.how_it_works_explanation),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
}

@Composable
private fun FooterContent(
    aboutContent: AboutContent,
    modifier: Modifier = Modifier,
    onContactUsClick: () -> Unit = {},
) {
    Column(
        modifier = modifier.fillMaxWidth(),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
        ) {
            val annotatedString =
                buildAnnotatedString {
                    append(stringResource(R.string.powered_by))
                    val link =
                        LinkAnnotation.Url(
                            url = aboutContent.developerUrl,
                            styles =
                                TextLinkStyles(
                                    style =
                                        SpanStyle(
                                            color = MaterialTheme.colorScheme.primary,
                                            textDecoration = TextDecoration.None,
                                            fontWeight = FontWeight.SemiBold,
                                        ),
                                ),
                        )
                    withLink(link) {
                        append(aboutContent.developerName)
                    }
                }

            Text(
                text = annotatedString,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Start,
            )

            Text(
                text = stringResource(R.string.version, aboutContent.appVersion),
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(horizontal = AppTheme.spacing.small),
            )
        }

        ContactUsText(
            modifier = modifier,
            onContactUsClick = onContactUsClick
        )
    }
}

@Composable
private fun ContactUsText(
    modifier: Modifier = Modifier,
    onContactUsClick: () -> Unit = {},
) {

    val contactUsAnnotated =
        buildAnnotatedString {
            append(stringResource(R.string.got_a_problem))
            val clickable =
                LinkAnnotation.Clickable(
                    tag = "contact_us",
                    styles =
                        TextLinkStyles(
                            style =
                                SpanStyle(
                                    color = MaterialTheme.colorScheme.primary,
                                    textDecoration = TextDecoration.None,
                                    fontWeight = FontWeight.SemiBold,
                                ),
                        ),
                    linkInteractionListener = {
                        onContactUsClick()
                    },
                )
            withLink(clickable) {
                append(" " + stringResource(R.string.contact_us))
            }
        }

    Text(
        modifier =
            modifier
                .fillMaxWidth()
                .padding(top = AppTheme.spacing.medium),
        textAlign = TextAlign.Center,
        text = contactUsAnnotated,
        style = MaterialTheme.typography.bodyMedium,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
    )
}

@Preview
@Composable
private fun AboutScreenPreview() {
    AppTheme {
        AboutScreen(
            AboutContent(
                appVersion = "1.0.0",
                developerName = "John Doe",
                developerUrl = "https://example.com",
                troubleShootingContent = TroubleShootingContent(),
            ),
        )
    }
}
