package pe.edu.upc.easyevent.features.home.data.remote

import com.google.gson.annotations.SerializedName


data class EventsResponseDto(
    val count: Int,
    @SerializedName("results")
    val events: List<EventDto>
)
