package com.tuusuario.pokedexretrofit.data.model

data class PokemonDetail(
    val id: Int,
    val name: String,
    val height: Int,
    val sprites: Sprites
)

data class Sprites(
    val front_default: String?
)


