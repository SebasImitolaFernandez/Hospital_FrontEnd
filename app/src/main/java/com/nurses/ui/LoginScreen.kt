package com.nurses.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.nurses.R

/**
 * Pantalla de login (versión "con estado"): lee la sección `login` del
 * [NurseViewModel] compartido y se la pasa a [LoginContent], la parte visual pura.
 *
 * @param viewModel       el ViewModel único de la app (lo crea MainActivity).
 * @param onBackClick     se llama al pulsar "Volver".
 * @param onLoginSuccess  se llama cuando el back-end confirma el login.
 */
@Composable
fun LoginScreen(
    viewModel: NurseViewModel,
    onBackClick: () -> Unit,
    onLoginSuccess: () -> Unit
) {
    val uiState by viewModel.uiState.collectAsState()
    val state = uiState.login

    // Evento de un solo uso: navegar cuando el login sale bien y limpiar el formulario.
    LaunchedEffect(state.loginSuccess) {
        if (state.loginSuccess) {
            onLoginSuccess()
            viewModel.onLoginHandled()
        }
    }

    LoginContent(
        state = state,
        onUserChange = viewModel::onLoginUserChange,
        onPasswordChange = viewModel::onLoginPasswordChange,
        onLoginClick = viewModel::onLoginClick,
        onBackClick = onBackClick
    )
}

/**
 * Parte visual del login. No conoce el ViewModel: solo recibe el estado y lambdas.
 * Por eso se puede previsualizar fácilmente.
 */
@Composable
fun LoginContent(
    state: LoginState,
    onUserChange: (String) -> Unit,
    onPasswordChange: (String) -> Unit,
    onLoginClick: () -> Unit,
    onBackClick: () -> Unit
) {
    val errorText = when (state.error) {
        LoginError.EMPTY_FIELDS -> stringResource(R.string.login_msg_empty)
        LoginError.WRONG_CREDENTIALS -> stringResource(R.string.login_error_wrong)
        LoginError.NO_CONNECTION -> stringResource(R.string.login_error_connection)
        LoginError.SERVER_ERROR -> stringResource(R.string.login_error_server)
        null -> null
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(colorResource(R.color.home_background))
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        // IMAGEN / ICONO (el mismo de Home)
        Image(
            painter = painterResource(R.drawable.home_ic_nurse),
            contentDescription = stringResource(R.string.home_icon_desc),
            modifier = Modifier.size(120.dp)
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = stringResource(R.string.login_title),
            color = colorResource(R.color.home_text),
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold
        )

        Text(
            text = stringResource(R.string.login_subtitle),
            color = colorResource(R.color.home_text_secondary),
            fontSize = 16.sp
        )

        Spacer(modifier = Modifier.height(24.dp))

        // CAJA 1: usuario
        Text(
            text = stringResource(R.string.login_user_title),
            color = colorResource(R.color.home_text),
            fontSize = 16.sp,
            fontWeight = FontWeight.SemiBold,
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(4.dp))
        OutlinedTextField(
            value = state.user,
            onValueChange = onUserChange,
            enabled = !state.isLoading,
            singleLine = true,
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = colorResource(R.color.home_primary),
                unfocusedBorderColor = colorResource(R.color.home_text_secondary),
                focusedTextColor = colorResource(R.color.home_text),
                unfocusedTextColor = colorResource(R.color.home_text)
            ),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        // CAJA 2: contraseña
        Text(
            text = stringResource(R.string.login_password_title),
            color = colorResource(R.color.home_text),
            fontSize = 16.sp,
            fontWeight = FontWeight.SemiBold,
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(4.dp))
        OutlinedTextField(
            value = state.password,
            onValueChange = onPasswordChange,
            enabled = !state.isLoading,
            singleLine = true,
            visualTransformation = PasswordVisualTransformation(),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = colorResource(R.color.home_primary),
                unfocusedBorderColor = colorResource(R.color.home_text_secondary),
                focusedTextColor = colorResource(R.color.home_text),
                unfocusedTextColor = colorResource(R.color.home_text)
            ),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(24.dp))

        // BOTÓN DE LOGIN: avisa al ViewModel, que llama al back-end
        Button(
            onClick = onLoginClick,
            enabled = !state.isLoading,
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = colorResource(R.color.home_primary),
                contentColor = colorResource(R.color.home_on_primary)
            )
        ) {
            if (state.isLoading) {
                CircularProgressIndicator(
                    modifier = Modifier.size(24.dp),
                    strokeWidth = 2.dp,
                    color = colorResource(R.color.home_on_primary)
                )
            } else {
                Text(text = stringResource(R.string.login_btn_login), fontSize = 16.sp)
            }
        }

        // El mensaje de error solo se dibuja si hay error
        if (errorText != null) {
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = errorText,
                color = MaterialTheme.colorScheme.error
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        // NAVEGACIÓN: volver a Home
        OutlinedButton(
            onClick = onBackClick,
            enabled = !state.isLoading,
            border = BorderStroke(1.dp, colorResource(R.color.home_primary)),
            colors = ButtonDefaults.outlinedButtonColors(
                contentColor = colorResource(R.color.home_primary)
            )
        ) {
            Text(text = stringResource(R.string.login_btn_back))
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun LoginScreenPreview() {
    LoginContent(
        state = LoginState(),
        onUserChange = {},
        onPasswordChange = {},
        onLoginClick = {},
        onBackClick = {}
    )
}