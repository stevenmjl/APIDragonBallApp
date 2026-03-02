package edu.ucne.apidragonballapp.domain.model

data class Planet(
    val id: Int,
    val name: String,
    val isDestroyed: Boolean,
    val description: String,
    val image: String,
    val characters: List<CharacterSummary> = emptyList()
)

data class CharacterSummary(
    val id: Int,
    val name: String,
    val image: String
)