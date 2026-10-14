package io.gizmolab.gizbookspace.feature.settings

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import io.gizmolab.gizbookspace.feature.settings.domain.AboutContent
import io.gizmolab.gizbookspace.feature.settings.domain.AboutContentRepository
import io.gizmolab.gizbookspace.feature.settings.domain.troubleshooting.TroubleShootingDispatcher
import io.gizmolab.gizbookspace.feature.settings.domain.troubleshooting.TroubleshootRequest
import kotlinx.coroutines.flow.SharingStarted.Companion.WhileSubscribed
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import kotlin.time.Duration.Companion.seconds

class AboutViewModel(
    aboutRepository: AboutContentRepository,
    private val troubleShootingDispatcher: TroubleShootingDispatcher
) : ViewModel() {

    val aboutContent = aboutRepository.observeContent()
        .stateIn(
            viewModelScope,
            WhileSubscribed(5.seconds.inWholeMilliseconds),
            AboutContent()
        )

    fun onContactUsClick() {
        viewModelScope.launch {
            troubleShootingDispatcher.dispatch(TroubleshootRequest.Contact)
        }
    }
}
