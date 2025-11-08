package com.tuusuario.pokedexretrofit.data.repository

import com.tuusuario.pokedexretrofit.data.model.PokemonDetail
import com.tuusuario.pokedexretrofit.data.network.PokeApiService
import com.tuusuario.pokedexretrofit.data.network.RetrofitClient

class PokemonRepository(
    private val api: PokeApiService = RetrofitClient.api
) {
    suspend fun fetchPokemon(id: Int): PokemonDetail {
        return api.getPokemonById(id)
    }

    //comentario
}


