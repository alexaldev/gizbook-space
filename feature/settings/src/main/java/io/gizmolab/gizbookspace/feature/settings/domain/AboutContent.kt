package io.gizmolab.gizbookspace.feature.settings.domain

data class AboutContent(
    val appVersion: String = "",
    val developerName: String = "",
    val developerUrl: String = "",
    val troubleShootingContent: TroubleShootingContent = TroubleShootingContent(),
)

data class TroubleShootingContent(
    val title: String = "",
    val message: String = "",
)
