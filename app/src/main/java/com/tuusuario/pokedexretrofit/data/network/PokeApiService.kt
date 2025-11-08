package com.tuusuario.pokedexretrofit.data.network

import com.tuusuario.pokedexretrofit.data.model.PokemonDetail
import retrofit2.http.GET
import retrofit2.http.Path

interface PokeApiService {
    @GET("pokemon/{id}")
    suspend fun getPokemonById(
        @Path("id") id: Int
    ): PokemonDetail
}


