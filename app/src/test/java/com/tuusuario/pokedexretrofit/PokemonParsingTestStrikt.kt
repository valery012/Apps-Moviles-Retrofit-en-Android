package com.tuusuario.pokedexretrofit

import com.google.gson.GsonBuilder
import com.tuusuario.pokedexretrofit.data.model.PokemonDetail
import com.tuusuario.pokedexretrofit.data.network.PokeApiService

import okhttp3.mockwebserver.MockResponse
import okhttp3.mockwebserver.MockWebServer
import org.junit.After
import org.junit.Before
import org.junit.Test
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import strikt.api.expectThat
import strikt.assertions.isEqualTo
import strikt.assertions.isNotNull
import strikt.assertions.isNull

/**
 * Prueba adicional que demuestra el uso de Strikt para aserciones más expresivas.
 * 
 * Esta prueba verifica el mismo comportamiento que PokemonParsingTest,
 * pero usando la sintaxis fluent de Strikt para mayor legibilidad.
 */
class PokemonParsingTestStrikt {

    private lateinit var server: MockWebServer
    private lateinit var api: PokeApiService

    @Before
    fun setup() {
        server = MockWebServer()
        server.start()

        val gson = GsonBuilder().create()
        api = Retrofit.Builder()
            .baseUrl(server.url("/"))
            .addConverterFactory(GsonConverterFactory.create(gson))
            .build()
            .create(PokeApiService::class.java)
    }

    @After
    fun tearDown() {
        server.shutdown()
    }

    @Test
    fun `deberia parsear detalle de pokemon correctamente con Strikt`() {
        val body = """
            {
              "id": 25,
              "name": "pikachu",
              "height": 4,
              "sprites": { "front_default": "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/25.png" }
            }
        """.trimIndent()

        server.enqueue(MockResponse().setBody(body).setResponseCode(200))

        val result: PokemonDetail = runBlockingWithResult { api.getPokemonById(25) }

        // Aserciones con Strikt - sintaxis más expresiva y legible
        expectThat(result.id).isEqualTo(25)
        expectThat(result.name).isEqualTo("pikachu")
        expectThat(result.height).isEqualTo(4)
        expectThat(result.sprites.front_default).isNotNull()
        
        // Validación adicional de la URL
        expectThat(result.sprites.front_default?.contains("25.png")).isEqualTo(true)
    }

    @Test
    fun `deberia manejar campos opcionales correctamente`() {
        val body = """
            {
              "id": 1,
              "name": "bulbasaur",
              "height": 7,
              "sprites": { "front_default": null }
            }
        """.trimIndent()

        server.enqueue(MockResponse().setBody(body).setResponseCode(200))

        val result: PokemonDetail = runBlockingWithResult { api.getPokemonById(1) }

        expectThat(result.id).isEqualTo(1)
        expectThat(result.name).isEqualTo("bulbasaur")
        expectThat(result.sprites.front_default).isNull()
    }

    @Test
    fun `deberia validar estructura completa del objeto PokemonDetail`() {
        val body = """
            {
              "id": 150,
              "name": "mewtwo",
              "height": 20,
              "sprites": { "front_default": "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/150.png" }
            }
        """.trimIndent()

        server.enqueue(MockResponse().setBody(body).setResponseCode(200))

        val result: PokemonDetail = runBlockingWithResult { api.getPokemonById(150) }

        // Validación completa con Strikt
        expectThat(result.id).isEqualTo(150)
        expectThat(result.name).isEqualTo("mewtwo")
        expectThat(result.height).isEqualTo(20)
        expectThat(result.sprites.front_default).isNotNull()
    }
}

