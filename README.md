# PokedexRetrofitApp

Aplicación Android en Kotlin que implementa la arquitectura **MVVM** para demostrar el consumo de una API RESTful usando la librería **Retrofit**.

## 📋 Características

- ✅ Arquitectura MVVM
- ✅ Consumo de API REST con Retrofit
- ✅ Serialización JSON con Gson
- ✅ Corrutinas de Kotlin para operaciones asíncronas
- ✅ Carga de imágenes con Coil
- ✅ Pruebas unitarias con MockWebServer y Strikt
- ✅ Diseño moderno con Material Design 3

## 🏗️ Estructura del Proyecto

```
app/src/main/java/com/tuusuario/pokedexretrofit/
├── data/
│   ├── model/
│   │   └── PokemonDetail.kt          # Data classes para el modelo de datos
│   ├── network/
│   │   ├── PokeApiService.kt         # Interfaz de Retrofit
│   │   └── RetrofitClient.kt         # Cliente singleton de Retrofit
│   └── repository/
│       └── PokemonRepository.kt      # Repositorio de datos
└── ui/
    ├── MainViewModel.kt               # ViewModel con lógica de negocio
    └── MainActivity.kt                # Activity principal

app/src/test/java/com/tuusuario/pokedexretrofit/
├── PokemonParsingTest.kt             # Prueba con MockWebServer + JUnit
└── PokemonParsingTestStrikt.kt       # Prueba con MockWebServer + Strikt
```

## 🚀 Configuración

### Requisitos
- Android Studio Hedgehog o superior
- JDK 17
- MinSdk: 24 (Android 7.0)
- TargetSdk: 34

### Instalación

1. Clona el repositorio:
```bash
git clone https://github.com/tuusuario/PokedexRetrofitApp.git
```

2. Abre el proyecto en Android Studio

3. Sincroniza las dependencias de Gradle

4. Ejecuta la aplicación en un emulador o dispositivo físico

## 📚 Documentación

### Pruebas de API
Consulta el archivo [PRUEBAS_API.md](./PRUEBAS_API.md) para:
- Investigación teórica sobre pruebas de API con Retrofit
- Análisis de la librería Strikt y alternativas
- Ejemplos de implementación
- Comparación de herramientas

### Ejecutar Pruebas

```bash
# Todas las pruebas
./gradlew test

# Pruebas específicas
./gradlew test --tests PokemonParsingTest
./gradlew test --tests PokemonParsingTestStrikt
```

## 🛠️ Tecnologías Utilizadas

- **Kotlin**: Lenguaje de programación
- **Retrofit 2.11.0**: Cliente HTTP para Android
- **Gson**: Serialización/Deserialización JSON
- **OkHttp**: Cliente HTTP subyacente
- **Coroutines**: Programación asíncrona
- **Material Design 3**: Diseño de UI
- **Coil**: Carga de imágenes
- **MockWebServer**: Pruebas de API
- **Strikt**: Aserciones expresivas en pruebas

## 📦 Dependencias Principales

```kotlin
// Retrofit + Gson
implementation("com.squareup.retrofit2:retrofit:2.11.0")
implementation("com.squareup.retrofit2:converter-gson:2.11.0")

// Pruebas
testImplementation("com.squareup.okhttp3:mockwebserver:4.12.0")
testImplementation("io.strikt:strikt-core:0.34.1")
```

## 🎯 Funcionalidad

La aplicación consume la [PokeAPI](https://pokeapi.co/) para mostrar información de Pokémon:
- Nombre
- ID
- Altura
- Imagen (sprite)

Incluye navegación con botones "Anterior" y "Siguiente" para explorar diferentes Pokémon.

## 📝 Licencia

Este proyecto es de uso educativo y demuestra el uso de Retrofit en Android con Kotlin.

## 👨‍💻 Autor

Desarrollado como proyecto educativo para demostrar:
- Arquitectura MVVM
- Consumo de APIs REST con Retrofit
- Pruebas unitarias de APIs
- Buenas prácticas en Android


