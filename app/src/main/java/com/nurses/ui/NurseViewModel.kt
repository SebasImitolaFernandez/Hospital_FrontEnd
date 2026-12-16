package com.nurses.ui

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nurses.data.model.LoginRequest
import com.nurses.data.network.RetrofitClient
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.io.IOException

// ============================================================
//  ESTADO (data classes). Una sección por pantalla/funcionalidad.
//  Cuando se añada el registro, la lista, etc., se añade aquí
//  su data class y un campo en NurseUiState.
// ============================================================

/** Tipos de error que puede mostrar el login. La pantalla los traduce a texto (strings.xml). */
enum class LoginError {
    EMPTY_FIELDS,
    WRONG_CREDENTIALS,
    NO_CONNECTION,
    SERVER_ERROR
}

/** Sección LOGIN del estado. */
data class LoginState(
    val user: String = "",
    val password: String = "",
    val isLoading: Boolean = false,
    val error: LoginError? = null,
    val loginSuccess: Boolean = false
)

/**
 * Estado completo de la app, centralizado.
 *
 * TODO (siguientes pasos): register: RegisterState, nurses: List<Nurse>,
 * searchResults, profile...
 */
data class NurseUiState(
    val login: LoginState = LoginState(),
    /** Usuario con sesión iniciada (null = nadie logueado). Lo usará el perfil. */
    val loggedUser: String? = null
)

// ============================================================
//  VIEWMODEL ÚNICO
//  Se crea UNA vez en MainActivity y se pasa a todas las pantallas,
//  así todas leen y modifican la misma información.
// ============================================================
class NurseViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(NurseUiState())
    val uiState: StateFlow<NurseUiState> = _uiState.asStateFlow()

    // ---------------- LOGIN ----------------

    fun onLoginUserChange(value: String) = updateLogin { it.copy(user = value, error = null) }

    fun onLoginPasswordChange(value: String) = updateLogin { it.copy(password = value, error = null) }

    fun onLoginClick() {
        val login = _uiState.value.login

        if (login.isLoading) return

        if (login.user.isBlank() || login.password.isBlank()) {
            updateLogin { it.copy(error = LoginError.EMPTY_FIELDS) }

            return
        }

        viewModelScope.launch {
            updateLogin { it.copy(isLoading = true, error = null) }
            try {
                val response = RetrofitClient.api.login(
                    LoginRequest(user = login.user.trim(), password = login.password)
                )
                when {
                    response.isSuccessful && response.body() == true -> {
                        _uiState.update {
                            it.copy(
                                loggedUser = login.user.trim(),
                                login = it.login.copy(isLoading = false, loginSuccess = true)
                            )
                        }
                    }
                    response.code() == 401 ->

                        updateLogin { it.copy(isLoading = false, error = LoginError.WRONG_CREDENTIALS) }
                    else ->

                        updateLogin { it.copy(isLoading = false, error = LoginError.SERVER_ERROR) }
                }
            } catch (e: CancellationException) {
                throw e
            } catch (e: IOException) {
                e.message?.let { Log.e("DAM",it) }
                // Sin red, back apagado, IP incorrecta, timeout...
                updateLogin { it.copy(isLoading = false, error = LoginError.NO_CONNECTION) }
            } catch (e: Exception) {
                e.message?.let { Log.e("DAM",it) }
                updateLogin { it.copy(isLoading = false, error = LoginError.SERVER_ERROR) }
            }
        }
    }

    /** La pantalla ya navegó: limpiamos el formulario, pero mantenemos loggedUser. */
    fun onLoginHandled() = updateLogin { LoginState() }

    private fun updateLogin(transform: (LoginState) -> LoginState) {
        _uiState.update { it.copy(login = transform(it.login)) }
    }


    // ---------------- REGISTRO / LISTA / BÚSQUEDA / PERFIL ----------------
    // (se añadirán aquí, cada uno en su sección)
}