package io.gizmolab.gizbookspace.feature.settings.domain

import kotlinx.coroutines.flow.Flow

interface AboutContentRepository {
    fun observeContent(): Flow<AboutContent>
    suspend fun getContent(): AboutContent
}
