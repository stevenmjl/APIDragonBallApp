package edu.ucne.apidragonballapp.presentation.detail

import edu.ucne.apidragonballapp.domain.model.Planet

data class PlanetDetailUiState(
    val isLoading: Boolean = false,
    val planet: Planet? = null,
    val error: String? = null
)