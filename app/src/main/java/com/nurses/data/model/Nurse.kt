package com.nurses.data.model

data class Nurse(
    val id: Int = 0,
    val name: String = "",
    val user: String = "",
    val password: String? = null   // el back nunca la devuelve
)
