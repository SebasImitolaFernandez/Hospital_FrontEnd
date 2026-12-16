package com.nurses.data.model

/**
 * Cuerpo JSON que espera el endpoint POST /nurse/login del back-end:
 * { "user": "ana", "password": "1234" }
 *
 * Los nombres de los campos tienen que coincidir con los de la clase Nurse del back.
 */
data class LoginRequest(
    val user: String,
    val password: String
)
