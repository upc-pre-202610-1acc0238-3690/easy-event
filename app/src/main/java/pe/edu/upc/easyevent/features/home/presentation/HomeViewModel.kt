package pe.edu.upc.easyevent.features.home.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import pe.edu.upc.easyevent.features.home.domain.repository.EventRepository

@HiltViewModel
class HomeViewModel @Inject constructor(private val eventRepository: EventRepository) :
    ViewModel() {

    private val _state = MutableStateFlow(HomeState())
    val state: StateFlow<HomeState> = _state

    init {
        observeEvents()
        syncEvents()
    }

    fun observeEvents() {
        viewModelScope.launch {
            eventRepository.getEvents().collect { events ->
                _state.update {
                    it.copy(
                        events = events
                    )
                }
            }
        }
    }

    fun syncEvents() {
        _state.update { it.copy(isLoading = true) }

        viewModelScope.launch {
            try {
                eventRepository.syncEvents()
                _state.update { it.copy(isLoading = false) }
            } catch (e: Exception) {
                _state.update {
                    it.copy(
                        isLoading = false,
                        error = e.message ?: "Synchronization failed"
                    )
                }
            }
        }
    }

    fun toggleFavorite(id: Int) {
        viewModelScope.launch {
            eventRepository.toggleFavorite(id)
        }
    }

    fun clearError() {
        _state.update { it.copy(error = null) }
    }
}