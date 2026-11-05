package io.gizmolab.gizbookspace.feature.libraries.di

import io.gizmolab.gizbookspace.feature.libraries.presentation.LibrariesViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val librariesModule = module {
    viewModelOf(::LibrariesViewModel)
}