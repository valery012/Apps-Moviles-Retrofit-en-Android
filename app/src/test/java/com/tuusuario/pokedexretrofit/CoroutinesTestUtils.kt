package com.tuusuario.pokedexretrofit

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.runBlocking


fun <T> runBlockingWithResult(block: suspend CoroutineScope.() -> T): T {
    return runBlocking { block() }
}

