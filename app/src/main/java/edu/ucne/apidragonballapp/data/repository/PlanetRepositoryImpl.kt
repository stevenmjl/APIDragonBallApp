package edu.ucne.apidragonballapp.data.repository

import edu.ucne.apidragonballapp.data.remote.DragonBallApi
import edu.ucne.apidragonballapp.data.remote.dto.PlanetDto
import edu.ucne.apidragonballapp.data.remote.dto.toDomain
import edu.ucne.apidragonballapp.domain.model.Planet
import edu.ucne.apidragonballapp.domain.repository.PlanetRepository
import edu.ucne.apidragonballapp.util.Resource
import javax.inject.Inject

class PlanetRepositoryImpl @Inject constructor(
    private val api: DragonBallApi
) : PlanetRepository {

    override suspend fun getPlanets(
        name: String?
    ): Resource<List<Planet>> {
        return try {
            if (!name.isNullOrBlank()) {
                val response = api.getFilteredPlanets(name, null)
                val body = response.body()
                if (response.isSuccessful && body != null) {
                    val planets = body.map { dto: PlanetDto -> dto.toDomain() }
                    Resource.Success(planets)
                } else {
                    Resource.Error("Error servidor: ${response.message()}")
                }
            } else {
                val response = api.getPlanets(null, 50)
                val body = response.body()
                if (response.isSuccessful && body != null) {
                    val planets = body.items.map { dto: PlanetDto -> dto.toDomain() }
                    Resource.Success(planets)
                } else {
                    Resource.Error("Error servidor: ${response.message()}")
                }
            }
        } catch (e: Exception) {
            Resource.Error("Error conexión: ${e.localizedMessage}")
        }
    }

    override suspend fun getPlanetDetail(id: Int): Resource<Planet> {
        return try {
            val response = api.getPlanet(id)
            val body = response.body()
            if (response.isSuccessful && body != null) {
                Resource.Success(body.toDomain())
            } else {
                Resource.Error("Planeta no encontrado")
            }
        } catch (e: Exception) {
            Resource.Error("Error: ${e.message}")
        }
    }
}