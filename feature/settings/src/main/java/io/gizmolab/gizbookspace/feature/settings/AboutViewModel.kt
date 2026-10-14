package io.gizmolab.gizbookspace.feature.settings

import androidx.lifecycle.ViewModel
import io.gizmolab.gizbookspace.feature.settings.domain.AboutContent
import kotlinx.coroutines.flow.MutableStateFlow

class AboutViewModel : ViewModel() {

    val aboutContent = MutableStateFlow<AboutContent>(AboutContent())
}
