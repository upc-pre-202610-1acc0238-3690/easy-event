package pe.edu.upc.easyevent.features.home.data.remote

data class EventDto(
    val id: Int,
    val title: String,
    val poster: String,
    val rating: Double,
    val location: String,
    val date: String,
    val type: String,
    val category: String,
    val description: String,
    val website: String
)
