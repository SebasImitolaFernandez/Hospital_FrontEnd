
package com.nurses.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.nurses.R

@Composable
fun NurseListScreen(onBackClick: () -> Unit) {

    var mostrarTotal by remember { mutableStateOf(false) }

    val enfermeros = listOf(
        "Enfermero 1",
        "Enfermero 2",
        "Enfermero 3",
        "Enfermero 4")

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(colorResource(R.color.home_background))
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Image(
            painter = painterResource(R.drawable.home_ic_nurse),
            contentDescription = stringResource(R.string.home_icon_desc),
            modifier = Modifier.size(90.dp)
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = stringResource(R.string.home_btn_list),
            color = colorResource(R.color.home_text),
            fontSize = 26.sp
        )

        Spacer(modifier = Modifier.height(24.dp))

        enfermeros.forEach { enfermero ->
            Text(
                text = enfermero,
                color = colorResource(R.color.home_text),
                fontSize = 18.sp
            )

            Spacer(modifier = Modifier.height(12.dp))
        }

        Button(
            onClick = { mostrarTotal = !mostrarTotal }
        ) {
            Text(
                text = stringResource(
                    if (mostrarTotal) R.string.nurse_list_hide_total
                    else R.string.nurse_list_show_total
                )
            )
        }

        if (mostrarTotal) {
            Text(
                text = stringResource(
                    R.string.nurse_list_total,
                    enfermeros.size
                ),
                color = colorResource(R.color.home_text)
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = onBackClick
        ) {
            Text(text = stringResource(R.string.nurse_list_back))
        }
    }
}
