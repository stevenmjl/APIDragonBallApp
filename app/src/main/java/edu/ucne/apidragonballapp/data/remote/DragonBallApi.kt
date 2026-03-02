package edu.ucne.apidragonballapp.data.remote

import edu.ucne.apidragonballapp.data.remote.dto.PlanetDto
import edu.ucne.apidragonballapp.data.remote.dto.PlanetsResponseDto
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface DragonBallApi {
    @GET("planets")
    suspend fun getPlanets(
        @Query("page") page: Int? = null,
        @Query("limit") limit: Int? = null
    ): Response<PlanetsResponseDto>

    @GET("planets")
    suspend fun getFilteredPlanets(
        @Query("name") name: String? = null,
        @Query("isDestroyed") isDestroyed: Boolean? = null
    ): Response<List<PlanetDto>>

    @GET("planets/{id}")
    suspend fun getPlanet(
        @Path("id") id: Int
    ): Response<PlanetDto>
}