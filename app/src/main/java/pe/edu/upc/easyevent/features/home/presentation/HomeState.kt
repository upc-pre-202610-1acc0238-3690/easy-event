package pe.edu.upc.easyevent.features.home.presentation

import pe.edu.upc.easyevent.features.home.domain.model.Event

data class HomeState(
    val events: List<Event> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null
)
