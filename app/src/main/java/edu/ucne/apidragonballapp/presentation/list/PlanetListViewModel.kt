package edu.ucne.apidragonballapp.presentation.list

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import edu.ucne.apidragonballapp.domain.use_case.GetPlanetsUseCase
import edu.ucne.apidragonballapp.util.Resource
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class PlanetListViewModel @Inject constructor(
    private val getPlanetsUseCase: GetPlanetsUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(PlanetListUiState())
    val state = _state.asStateFlow()

    private var searchJob: Job? = null

    init {
        loadPlanets()
    }

    fun onEvent(event: PlanetListEvent) {
        when (event) {
            is PlanetListEvent.OnNameChange -> {
                _state.update { it.copy(filterName = event.name) }
                searchJob?.cancel()
                searchJob = viewModelScope.launch {
                    delay(500L)  // debounce para no spamear la API
                    loadPlanets()
                }
            }
        }
    }

    private fun loadPlanets() {
        viewModelScope.launch {
            _state.update { it.copy(isLoading = true, error = null) }

            val currentName = _state.value.filterName
            val result = getPlanetsUseCase(name = currentName.takeIf { it.isNotBlank() })

            when (result) {
                is Resource.Success -> {
                    _state.update {
                        it.copy(
                            isLoading = false,
                            planets = result.data ?: emptyList()
                        )
                    }
                }
                is Resource.Error -> {
                    _state.update {
                        it.copy(
                            isLoading = false,
                            error = result.message
                        )
                    }
                }
                is Resource.Loading -> _state.update { it.copy(isLoading = true) }
            }
        }
    }
}