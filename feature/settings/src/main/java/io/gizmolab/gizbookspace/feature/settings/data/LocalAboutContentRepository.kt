package io.gizmolab.gizbookspace.feature.settings.data

import android.content.Context
import io.gizmolab.gizbookspace.feature.settings.domain.AboutContent
import io.gizmolab.gizbookspace.feature.settings.domain.AboutContentRepository
import io.gizmolab.gizbookspace.feature.settings.domain.TroubleShootingContent
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class LocalAboutContentRepository(
    private val context: Context
) : AboutContentRepository {

    override fun observeContent(): Flow<AboutContent> {

        return flow {
            val appVersion = context.packageManager.getPackageInfo(context.packageName, 0).versionName ?: "Unspecified"
            emit(AboutContent(
                appVersion = appVersion,
                developerName = "Gizmolab",
                developerUrl = "https://gizmolab.net/",
                troubleShootingContent = TroubleShootingContent(
                    title = "Πρόβλημα/Σχόλιο για το Gizbook Space",
                    message = "Έκδοση εφαρμογής: $appVersion"
                )
            ))
        }
    }

    override suspend fun getContent(): AboutContent {
        val appVersion = context.packageManager.getPackageInfo(context.packageName, 0).versionName ?: "Unspecified"
        return AboutContent(
            appVersion = appVersion,
            developerName = "Gizmolab",
            developerUrl = "https://gizmolab.net/",
            troubleShootingContent = TroubleShootingContent(
                title = "Πρόβλημα/Σχόλιο για το Gizbook Space",
                message = "Έκδοση εφαρμογής: $appVersion"
            )
        )
    }
}
