package io.gizmolab.gizbookspace.feature.settings.data.troubleshooting

import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import io.gizmolab.gizbookspace.feature.settings.domain.AboutContentRepository
import io.gizmolab.gizbookspace.feature.settings.domain.troubleshooting.TroubleShootingDispatcher
import io.gizmolab.gizbookspace.feature.settings.domain.troubleshooting.TroubleshootRequest
import androidx.core.net.toUri

class DefaultTroubleShootingDispatcher(
    private val context: Context,
    private val aboutContentRepository: AboutContentRepository,
) : TroubleShootingDispatcher {
    override suspend fun dispatch(request: TroubleshootRequest) {
        when (request) {
            TroubleshootRequest.Contact -> {

                val (emailSubject, emailBody) = aboutContentRepository.getContent().troubleShootingContent

                val intent =
                    Intent(Intent.ACTION_SENDTO).apply {
                        data = "mailto:".toUri()
                        putExtra(Intent.EXTRA_EMAIL, arrayOf("gizmolab@riseup.net"))
                        putExtra(Intent.EXTRA_SUBJECT, emailSubject)
                        putExtra(Intent.EXTRA_TEXT, emailBody)
                        addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                    }
                try {
                    context.startActivity(intent)
                } catch (_: ActivityNotFoundException) {
                    // Handle case when no email app is installed
                }
            }
        }
    }
}
