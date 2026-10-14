package io.gizmolab.gizbookspace.feature.settings.di

import io.gizmolab.gizbookspace.feature.settings.AboutViewModel
import io.gizmolab.gizbookspace.feature.settings.SettingsViewModel
import io.gizmolab.gizbookspace.feature.settings.data.LocalAboutContentRepository
import io.gizmolab.gizbookspace.feature.settings.data.troubleshooting.DefaultTroubleShootingDispatcher
import io.gizmolab.gizbookspace.feature.settings.domain.AboutContentRepository
import io.gizmolab.gizbookspace.feature.settings.domain.troubleshooting.TroubleShootingDispatcher
import org.koin.core.module.dsl.singleOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.bind
import org.koin.dsl.binds
import org.koin.dsl.module

val settingsModule =
    module {
        viewModelOf(::SettingsViewModel)
        viewModelOf(::AboutViewModel)
        singleOf(::LocalAboutContentRepository) bind AboutContentRepository::class
        singleOf(::DefaultTroubleShootingDispatcher) bind TroubleShootingDispatcher::class
    }
