// Ruta: app/src/main/java/com/example/pokeapi/data/remote/dto/Responses.kt
package com.example.pokeapi.data.remote.dto

// Los nombres de las propiedades son IGUALES a los de la API (sin @SerializedName)

data class TrainerDto(
    val id: Int,
    val name: String,
    val email: String,
    val region: String,
    val pokemon_count: Int? = null,
    val pokemon: List<PokemonDto>? = null,
    val created_at: String? = null,
)

data class PokemonDto(
    val id: Int,
    val user_id: Int,
    val nombre: String,
    val tipo: String, // ejemplo: "grass,poison"
    val nivel: Int,
    val sprite_url: String?,
    val created_at: String? = null,
    val trainer: TrainerDto? = null, // solo viene en GET pokemons/{id}
) {
    // Separa "grass,poison" en una lista: ["grass", "poison"]
    val tipos: List<String>
        get() = tipo.split(",").map { it.trim() }.filter { it.isNotEmpty() }
}

data class AuthResponse(
    val trainer: TrainerDto,
    val access_token: String,
    val token_type: String,
)

data class DataResponse<T>(val data: T)

data class PageResponse<T>(val data: List<T>, val meta: PageMeta)

data class PageMeta(
    val current_page: Int,
    val last_page: Int,
    val total: Int,
)

data class MessageResponse(val message: String)

data class ApiErrorResponse(
    val message: String,
    val errors: Map<String, List<String>>? = null,
)