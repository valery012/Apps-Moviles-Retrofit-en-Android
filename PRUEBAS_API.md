# Pruebas de API con Retrofit en Android/Kotlin

## 📚 Investigación Teórica: Pruebas de API con Retrofit

### 1. Introducción a las Pruebas de API

Las pruebas de API son fundamentales para garantizar que nuestras aplicaciones consuman correctamente los servicios web. En Android con Retrofit, las pruebas unitarias nos permiten verificar:

- **Serialización/Deserialización**: Que los datos JSON se conviertan correctamente a objetos Kotlin
- **Mapeo de Respuestas**: Que los campos de la API se mapeen correctamente a nuestras data classes
- **Manejo de Errores**: Que los errores HTTP se manejen apropiadamente
- **Lógica de Negocio**: Que el procesamiento de datos funcione como se espera

### 2. Herramientas para Pruebas de API en Kotlin/Android

#### 2.1 MockWebServer (OkHttp)

**¿Qué es?**
MockWebServer es una biblioteca de OkHttp que permite simular un servidor HTTP local. Es ideal para pruebas unitarias de Retrofit porque no requiere conexión a internet real.

**Ventajas:**
- ✅ No requiere conexión a internet
- ✅ Pruebas rápidas y deterministas
- ✅ Control total sobre las respuestas (códigos HTTP, headers, body)
- ✅ Simula diferentes escenarios (errores 404, 500, timeouts)
- ✅ Ya incluido en las dependencias de OkHttp

**Desventajas:**
- ❌ Requiere configuración manual de respuestas JSON
- ❌ No valida automáticamente la estructura de datos

**Ejemplo de uso:**
```kotlin
val server = MockWebServer()
server.enqueue(MockResponse().setBody(jsonResponse).setResponseCode(200))
val api = Retrofit.Builder().baseUrl(server.url("/")).build().create(MyApi::class.java)
```

#### 2.2 Strikt

**¿Qué es?**
Strikt es una biblioteca de aserciones fluent para Kotlin que proporciona una sintaxis más expresiva y legible que JUnit estándar.

**Ventajas:**
- ✅ Sintaxis fluent y legible
- ✅ Mensajes de error descriptivos
- ✅ Soporte para tipos de Kotlin (null safety, data classes)
- ✅ Integración con corrutinas
- ✅ Aserciones encadenables

**Desventajas:**
- ❌ Dependencia adicional
- ❌ Curva de aprendizaje para desarrolladores acostumbrados a JUnit

**Ejemplo de uso:**
```kotlin
strikt {
    that(result).isA<PokemonDetail>()
    that(result.id).isEqualTo(25)
    that(result.name).isEqualTo("pikachu")
}
```

#### 2.3 Otras Alternativas

##### **JUnit 5 (Jupiter)**
- Framework estándar de pruebas para Java/Kotlin
- Sintaxis tradicional con `assertEquals`, `assertTrue`, etc.
- Ventaja: Muy conocido y documentado
- Desventaja: Sintaxis menos expresiva que Strikt

##### **KotlinTest**
- Framework de pruebas diseñado específicamente para Kotlin
- Soporta múltiples estilos de aserciones (should, expect, etc.)
- Ventaja: Muy expresivo y flexible
- Desventaja: Menos común en proyectos Android

##### **Truth (Google)**
- Biblioteca de aserciones de Google
- Sintaxis fluent similar a Strikt
- Ventaja: Buen soporte para colecciones y tipos complejos
- Desventaja: Menos común en proyectos Kotlin puros

##### **MockK**
- Biblioteca de mocking para Kotlin
- Útil para mockear dependencias en pruebas
- Ventaja: Sintaxis nativa de Kotlin
- Desventaja: No específico para pruebas de API

### 3. Estrategia de Pruebas Implementada

En este proyecto, hemos implementado una estrategia híbrida:

1. **MockWebServer**: Para simular las respuestas de la API sin necesidad de conexión real
2. **JUnit 4**: Framework base para la estructura de pruebas
3. **Strikt** (opcional): Para aserciones más expresivas y legibles

### 4. Comparación: MockWebServer vs Strikt

| Característica | MockWebServer | Strikt |
|---------------|---------------|--------|
| Propósito | Simular servidor HTTP | Aserciones expresivas |
| Dependencia | OkHttp (ya incluida) | Externa |
| Sintaxis | Imperativa | Fluent/Funcional |
| Legibilidad | Media | Alta |
| Uso conjunto | ✅ Compatible | ✅ Compatible |

**Recomendación**: Usar ambos en conjunto para obtener lo mejor de ambos mundos:
- MockWebServer para simular la API
- Strikt para validaciones más expresivas

### 5. Casos de Prueba Implementados

#### 5.1 Prueba con MockWebServer + JUnit (Básica)
Ubicación: `app/src/test/java/com/tuusuario/pokedexretrofit/PokemonParsingTest.kt`

Esta prueba verifica:
- ✅ La deserialización correcta de JSON a `PokemonDetail`
- ✅ El mapeo de todos los campos (id, name, height, sprites)
- ✅ La validación de la URL de la imagen

#### 5.2 Prueba con MockWebServer + Strikt (Avanzada)
Ubicación: `app/src/test/java/com/tuusuario/pokedexretrofit/PokemonParsingTestStrikt.kt`

Esta prueba demuestra:
- ✅ Uso de Strikt para aserciones más expresivas
- ✅ Validación de tipos y null safety
- ✅ Mensajes de error más descriptivos

### 6. Ejecución de Pruebas

Para ejecutar las pruebas:

```bash
# Todas las pruebas
./gradlew test

# Pruebas específicas
./gradlew test --tests PokemonParsingTest

# Con reporte HTML
./gradlew test
# Reporte en: app/build/reports/tests/test/index.html
```

### 7. Conclusión

Las pruebas de API son esenciales para garantizar la calidad de nuestra aplicación. La combinación de **MockWebServer** (para simular la API) con **Strikt** (para aserciones expresivas) proporciona una base sólida para pruebas unitarias en proyectos Android con Retrofit.

---

## 📖 Referencias

- [MockWebServer Documentation](https://github.com/square/okhttp/tree/master/mockwebserver)
- [Strikt GitHub](https://github.com/robfletcher/strikt)
- [Testing REST APIs with Retrofit](https://proandroiddev.com/testing-rest-apis-with-retrofit-2-1c2b5b8d0e75)
- [Android Testing Guide](https://developer.android.com/training/testing)


