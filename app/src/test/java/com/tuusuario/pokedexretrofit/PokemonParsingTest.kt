package com.tuusuario.pokedexretrofit

import com.google.gson.GsonBuilder
import com.tuusuario.pokedexretrofit.data.model.PokemonDetail
import com.tuusuario.pokedexretrofit.data.network.PokeApiService
import okhttp3.mockwebserver.MockResponse
import okhttp3.mockwebserver.MockWebServer
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class PokemonParsingTest {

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
    fun `deberia parsear detalle de pokemon correctamente`() {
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

        assertEquals(25, result.id)
        assertEquals("pikachu", result.name)
        assertEquals(4, result.height)
        assertEquals(true, result.sprites.front_default?.contains("25.png") == true)
    }
}

