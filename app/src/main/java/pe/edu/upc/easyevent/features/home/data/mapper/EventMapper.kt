package pe.edu.upc.easyevent.features.home.data.mapper

import pe.edu.upc.easyevent.features.home.data.local.EventEntity
import pe.edu.upc.easyevent.features.home.data.remote.EventDto
import pe.edu.upc.easyevent.features.home.domain.model.Event

fun EventEntity.toDomain(): Event = Event(id, title, poster, rating, isFavorite)

fun EventDto.toEntity(isFavorite: Boolean): EventEntity =
    EventEntity(id, title, poster, rating, isFavorite)