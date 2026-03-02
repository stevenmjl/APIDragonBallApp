package edu.ucne.apidragonballapp.domain.use_case

import edu.ucne.apidragonballapp.domain.model.Planet
import edu.ucne.apidragonballapp.domain.repository.PlanetRepository
import edu.ucne.apidragonballapp.util.Resource
import javax.inject.Inject

class GetPlanetsUseCase @Inject constructor(
    private val repository: PlanetRepository
) {
    suspend operator fun invoke(
        name: String? = null
    ): Resource<List<Planet>> = repository.getPlanets(name)
}