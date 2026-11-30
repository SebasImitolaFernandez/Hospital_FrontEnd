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
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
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
 * Pantalla de login de un enfermero.
 *
 * Igual que HomeScreen, no navega por sí misma: recibe `onBackClick`
 * y quien monte la navegación (MainActivity) decide qué hacer.
 *
 * @param onBackClick se llama al pulsar "Volver".
 */
@Composable
fun LoginScreen(
    onBackClick: () -> Unit
) {
    // ESTADOS con mutableState
    var user by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var message by remember { mutableStateOf("") }

    val emptyMessage = stringResource(R.string.login_msg_empty)
    val successMessage = stringResource(R.string.login_msg_success)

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
            value = user,
            onValueChange = { user = it },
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
            value = password,
            onValueChange = { password = it },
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

        // BOTÓN DE LOGIN (modifica el mutableState `message`)
        Button(
            onClick = {
                message = if (user.isBlank() || password.isBlank()) {
                    emptyMessage
                } else {
                    successMessage
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = colorResource(R.color.home_primary),
                contentColor = colorResource(R.color.home_on_primary)
            )
        ) {
            Text(text = stringResource(R.string.login_btn_login), fontSize = 16.sp)
        }

        // El mensaje solo se dibuja si no está vacío
        if (message.isNotEmpty()) {
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = message,
                color = colorResource(R.color.home_text)
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        // NAVEGACIÓN: volver a Home
        OutlinedButton(
            onClick = onBackClick,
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
    LoginScreen(onBackClick = {})
}