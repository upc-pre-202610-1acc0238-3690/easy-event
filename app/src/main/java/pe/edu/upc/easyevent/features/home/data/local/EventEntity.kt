package pe.edu.upc.easyevent.features.home.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "events")
data class EventEntity(
    @PrimaryKey
    val id: Int,
    val title: String,
    val poster: String,
    val rating: Double,
    val isFavorite: Boolean
)
