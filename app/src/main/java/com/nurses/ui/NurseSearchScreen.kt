package com.nurses.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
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
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.nurses.R

/**
 * Modelo de datos SOLO para esta pantalla visual (igual que en la lista).
 * Más adelante se sustituirá por la clase real del backend.
 */
private data class SearchNurseItem(
    val name: String,
    val email: String
)

/**
 * Resultados de ejemplo (mock): simulan una búsqueda que devuelve 3 enfermeros.
 */
private val sampleResults = listOf(
    SearchNurseItem("Marta Sánchez", "marta.sanchez@hospital.com"),
    SearchNurseItem("Mario López", "mario.lopez@hospital.com"),
    SearchNurseItem("Marina Castro", "marina.castro@hospital.com")
)

/**
 * Pantalla de búsqueda de enfermeros por nombre.
 *
 * Es solo visual: muestra cómo se vería la pantalla cuando la búsqueda
 * devuelve 3 resultados. Igual que HomeScreen, no navega por sí misma:
 * recibe [onBackClick] y quien monte la navegación decide qué hacer.
 */
@Composable
fun NurseSearchScreen(
    onBackClick: () -> Unit
) {
    // mutableState: guarda el texto escrito en el campo. Cada vez que el usuario
    // teclea, Compose redibuja el campo con el nuevo valor.
    // Empieza con "Mar" para que se vea un ejemplo de búsqueda ya hecha.
    var query by remember { mutableStateOf("Mar") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(colorResource(R.color.search_background))
            .statusBarsPadding()
            .padding(horizontal = 24.dp, vertical = 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Cabecera (mismo estilo que Home y Lista)
        Image(
            painter = painterResource(R.drawable.home_ic_nurse),
            contentDescription = stringResource(R.string.search_icon_desc),
            modifier = Modifier.size(72.dp)
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = stringResource(R.string.search_title),
            color = colorResource(R.color.search_text),
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = stringResource(R.string.search_subtitle),
            color = colorResource(R.color.search_text_secondary),
            fontSize = 16.sp
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Campo de texto para escribir el nombre
        OutlinedTextField(
            value = query,
            onValueChange = { query = it },
            label = { Text(stringResource(R.string.search_field_label)) },
            singleLine = true,
            shape = RoundedCornerShape(16.dp),
            modifier = Modifier.fillMaxWidth(),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = colorResource(R.color.search_primary),
                focusedLabelColor = colorResource(R.color.search_primary),
                cursorColor = colorResource(R.color.search_primary),
                focusedTextColor = colorResource(R.color.search_text),
                unfocusedTextColor = colorResource(R.color.search_text),
                unfocusedContainerColor = colorResource(R.color.search_card_bg),
                focusedContainerColor = colorResource(R.color.search_card_bg)
            )
        )

        Spacer(modifier = Modifier.height(12.dp))

        // Botón de buscar (visual: de momento no hace nada)
        Button(
            onClick = { },
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = colorResource(R.color.search_primary),
                contentColor = colorResource(R.color.search_on_primary)
            )
        ) {
            Text(text = stringResource(R.string.search_btn_search), fontSize = 16.sp)
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Contador de resultados. %1$d en strings.xml se sustituye por el número.
        Text(
            text = stringResource(R.string.search_results_count, sampleResults.size),
            color = colorResource(R.color.search_text_secondary),
            fontSize = 14.sp,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        // Lista de resultados (3 tarjetas)
        LazyColumn(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(sampleResults) { nurse ->
                SearchResultCard(nurse)
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Botón volver (estilo secundario, contorno azul como en Home)
        OutlinedButton(
            onClick = onBackClick,
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp),
            border = androidx.compose.foundation.BorderStroke(
                1.dp, colorResource(R.color.search_primary)
            ),
            colors = ButtonDefaults.outlinedButtonColors(
                contentColor = colorResource(R.color.search_primary)
            )
        ) {
            Text(text = stringResource(R.string.search_btn_back), fontSize = 16.sp)
        }
    }
}

/** Tarjeta de un resultado: icono a la izquierda, nombre y correo a la derecha. */
@Composable
private fun SearchResultCard(nurse: SearchNurseItem) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = colorResource(R.color.search_card_bg)
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                painter = painterResource(R.drawable.home_ic_nurse),
                contentDescription = stringResource(R.string.search_icon_desc),
                modifier = Modifier.size(48.dp)
            )

            Spacer(modifier = Modifier.width(16.dp))

            Column {
                Text(
                    text = nurse.name,
                    color = colorResource(R.color.search_text),
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = nurse.email,
                    color = colorResource(R.color.search_text_secondary),
                    fontSize = 14.sp
                )
            }
        }
    }
}

/** Preview para ver la pantalla en Android Studio sin ejecutar la app. */
@Preview(showBackground = true, showSystemUi = true)
@Composable
fun NurseSearchScreenPreview() {
    NurseSearchScreen(onBackClick = {})
}