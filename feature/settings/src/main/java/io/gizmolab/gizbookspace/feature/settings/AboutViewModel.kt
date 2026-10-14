package io.gizmolab.gizbookspace.feature.settings

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import io.gizmolab.gizbookspace.feature.settings.domain.AboutContent
import io.gizmolab.gizbookspace.feature.settings.domain.AboutContentRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.SharingStarted.Companion.WhileSubscribed
import kotlinx.coroutines.flow.stateIn
import kotlin.time.Duration.Companion.seconds

class AboutViewModel(
    repository: AboutContentRepository
) : ViewModel() {

    val aboutContent = repository.observeContent()
        .stateIn(
            viewModelScope,
            WhileSubscribed(5.seconds.inWholeMilliseconds),
            AboutContent()
        )
}
