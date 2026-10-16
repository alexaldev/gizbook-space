package io.gizmolab.gizbookspace.feature.settings.domain.troubleshooting

interface TroubleShootingDispatcher {
    suspend fun dispatch(request: TroubleshootRequest)
}

sealed interface TroubleshootRequest {
    data object Contact : TroubleshootRequest
}
