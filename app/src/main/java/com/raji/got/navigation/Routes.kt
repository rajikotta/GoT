package com.raji.got.navigation


import kotlinx.serialization.Serializable

sealed interface Routes {

    @Serializable
    data object MainGraph : Routes


    @Serializable
    data object CharacterList : Routes

    @Serializable
    data class CharacterDetails(val characterId: String) : Routes
}