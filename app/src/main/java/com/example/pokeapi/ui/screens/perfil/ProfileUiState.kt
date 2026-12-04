package com.example.pokeapi.ui.screens.perfil

import com.example.pokeapi.data.remote.dto.TrainerDto


data class ProfileUiState(
    val trainer: TrainerDto? = null,
    val name: String = "",
    val email: String = "",
    val region: String = "Kanto",
    val isLoading: Boolean = true,
    val isSaving: Boolean = false,
    val isDeleting: Boolean = false,
    val fieldErrors: Map<String, String> = emptyMap(),
    val errorMessage: String? = null,
    val sessionClosed: Boolean = false,
    val accountDeleted: Boolean = false,
) {
    val nameChanged: Boolean
        get() = trainer != null && name.trim() != trainer.name

    val emailChanged: Boolean
        get() = trainer != null && email.trim() != trainer.email

    val regionChanged: Boolean
        get() = trainer != null && region != trainer.region

    val hasChanges: Boolean
        get() = nameChanged || emailChanged || regionChanged


    val pokemonCount: Int
        get() = trainer?.pokemon_count ?: trainer?.pokemon?.size ?: 0
}