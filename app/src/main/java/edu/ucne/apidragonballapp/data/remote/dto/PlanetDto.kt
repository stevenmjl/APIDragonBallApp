package edu.ucne.apidragonballapp.data.remote.dto

import com.squareup.moshi.Json
import edu.ucne.apidragonballapp.domain.model.CharacterSummary
import edu.ucne.apidragonballapp.domain.model.Planet

data class PlanetDto(
    @Json(name = "id") val id: Int,
    @Json(name = "name") val name: String,
    @Json(name = "isDestroyed") val isDestroyed: Boolean,
    @Json(name = "description") val description: String,
    @Json(name = "image") val image: String,
    @Json(name = "characters") val characters: List<CharacterDto>? = emptyList()
)

data class CharacterDto(
    @Json(name = "id") val id: Int,
    @Json(name = "name") val name: String,
    @Json(name = "image") val image: String
)

fun PlanetDto.toDomain() = Planet(
    id = id,
    name = name,
    isDestroyed = isDestroyed,
    description = description,
    image = image,
    characters = characters?.map { it.toDomain() } ?: emptyList()
)

fun CharacterDto.toDomain() = CharacterSummary(
    id = id,
    name = name,
    image = image
)