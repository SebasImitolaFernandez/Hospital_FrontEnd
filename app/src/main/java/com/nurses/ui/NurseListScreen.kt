package com.nurses.ui

import android.util.Log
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
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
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
 * Modelo de datos SOLO para esta pantalla visual.
 * Más adelante, cuando se conecte con el backend, se sustituirá por la clase real.
 */
private data class NurseItem(
    val name: String,
    val email: String
)

/**
 * Datos de ejemplo (mock). Sirven solo para que la lista se vea en pantalla.
 */
private val sampleNurses = listOf(
    NurseItem("Laura Martínez", "laura.martinez@hospital.com"),
    NurseItem("Carlos Gómez", "carlos.gomez@hospital.com"),
    NurseItem("Ana Torres", "ana.torres@hospital.com"),
    NurseItem("Pablo Ruiz", "pablo.ruiz@hospital.com"),
    NurseItem("Marta Sánchez", "marta.sanchez@hospital.com"),
    NurseItem("David Fernández", "david.fernandez@hospital.com"),
    NurseItem("Elena Navarro", "elena.navarro@hospital.com"),
    NurseItem("Jorge Molina", "jorge.molina@hospital.com")
)

/**
 * Pantalla con la información de todos los enfermeros registrados.
 *
 * Igual que HomeScreen, esta pantalla NO navega por sí misma:
 * recibe una función [onBackClick] que se llama al pulsar "Volver".
 * Quien monte la navegación (MainActivity) decide a dónde ir.
 */
@Composable
fun NurseListScreen(
    onBackClick: () -> Unit
) {
    Log.e("DAM","NURSE LIST");



    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(colorResource(R.color.list_background))
            .statusBarsPadding()
            .padding(horizontal = 24.dp, vertical = 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Cabecera: icono + título + subtítulo (mismo estilo que Home)
        Image(
            painter = painterResource(R.drawable.home_ic_nurse),
            contentDescription = stringResource(R.string.list_icon_desc),
            modifier = Modifier.size(72.dp)
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = stringResource(R.string.list_title),
            color = colorResource(R.color.list_text),
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = stringResource(R.string.list_subtitle),
            color = colorResource(R.color.list_text_secondary),
            fontSize = 16.sp
        )

        Spacer(modifier = Modifier.height(16.dp))

        // LazyColumn: lista con scroll que solo dibuja los elementos visibles.
        LazyColumn(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(sampleNurses) { nurse ->
                NurseCard(nurse)
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Botón para volver (mismo estilo que los botones de Home)
        Button(
            onClick = onBackClick,
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = colorResource(R.color.list_primary),
                contentColor = colorResource(R.color.list_on_primary)
            )
        ) {
            Text(text = stringResource(R.string.list_btn_back), fontSize = 16.sp)
        }
    }
}


@Composable
private fun NurseCard(nurse: NurseItem) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = colorResource(R.color.list_card_bg)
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
                contentDescription = stringResource(R.string.list_icon_desc),
                modifier = Modifier.size(48.dp)
            )

            Spacer(modifier = Modifier.width(16.dp))

            Column {
                Text(
                    text = nurse.name,
                    color = colorResource(R.color.list_text),
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = nurse.email,
                    color = colorResource(R.color.list_text_secondary),
                    fontSize = 14.sp
                )
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun NurseListScreenPreview() {
    NurseListScreen(onBackClick = {})
}