package pe.edu.upc.easyevent.features.home.domain.repository

import kotlinx.coroutines.flow.Flow
import pe.edu.upc.easyevent.features.home.domain.model.Event

interface EventRepository {
    fun getEvents(): Flow<List<Event>>
    fun getFavoriteEvents(): Flow<List<Event>>
    suspend fun syncEvents()
    suspend fun toggleFavorite(id: Int)
}