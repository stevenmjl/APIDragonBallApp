package edu.ucne.apidragonballapp.presentation.list

sealed interface PlanetListEvent {
    data class OnNameChange(val name: String) : PlanetListEvent
}