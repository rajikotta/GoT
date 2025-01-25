package com.raji.got.data

import kotlinx.serialization.Serializable

@Serializable
data class GotCharacter(
    val family: String,
    val firstName: String,
    val fullName: String,
    val id: Int,
    val image: String,
    val imageUrl: String,
    val lastName: String,
    val title: String
)