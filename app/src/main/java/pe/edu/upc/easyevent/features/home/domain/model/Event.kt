package pe.edu.upc.easyevent.features.home.domain.model

data class Event(
    val id: Int,
    val title: String,
    val poster: String,
    val rating: Double,
    val isFavorite: Boolean
)
