package edu.ucne.apidragonballapp.domain.use_case

import edu.ucne.apidragonballapp.domain.model.Planet
import edu.ucne.apidragonballapp.domain.repository.PlanetRepository
import edu.ucne.apidragonballapp.util.Resource
import javax.inject.Inject

class GetPlanetDetailUseCase @Inject constructor(
    private val repository: PlanetRepository
) {
    suspend operator fun invoke(id: Int): Resource<Planet> = repository.getPlanetDetail(id)
}