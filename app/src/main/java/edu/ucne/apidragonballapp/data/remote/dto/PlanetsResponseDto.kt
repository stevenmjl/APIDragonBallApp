package edu.ucne.apidragonballapp.data.remote.dto

import com.squareup.moshi.Json

data class PlanetsResponseDto(
    @Json(name = "items") val items: List<PlanetDto>
)