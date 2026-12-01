// Ruta: app/src/main/java/com/example/poketrainer/data/remote/dto/Requests.kt
package com.example.poketrainer.data.remote.dto

import com.google.gson.annotations.SerializedName

data class LoginRequest(
    val email: String,
    val password: String,
    @SerializedName("device_name") val deviceName: String = "android",
)

data class RegisterRequest(
    val name: String,
    val email: String,
    val password: String,
    @SerializedName("password_confirmation") val passwordConfirmation: String,
    val region: String = "Kanto",
    @SerializedName("device_name") val deviceName: String = "android",
)

// En PATCH, Gson no envía los campos null: solo viaja lo que cambió.
data class UpdateTrainerRequest(
    val name: String? = null,
    val email: String? = null,
    val region: String? = null,
)

data class StorePokemonRequest(
    val nombre: String,
    val tipo: String,
    val nivel: Int = 1,
)

data class UpdatePokemonRequest(
    val nombre: String? = null,
    val tipo: String? = null,
    val nivel: Int? = null,
)
