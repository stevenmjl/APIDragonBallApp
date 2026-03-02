package edu.ucne.apidragonballapp.domain.repository

import edu.ucne.apidragonballapp.domain.model.Planet
import edu.ucne.apidragonballapp.util.Resource

interface PlanetRepository {
    suspend fun getPlanets(
        name: String? = null
    ): Resource<List<Planet>>

    suspend fun getPlanetDetail(id: Int): Resource<Planet>
}