package com.example.ejercicio1zaratediaz.Buttons


import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ejercicio1zaratediaz.R

import com.example.ejercicio1zaratediaz.ui.theme.PrimaryPinkBlendedTwo

import com.example.ejercicio1zaratediaz.ui.theme.PurpleLight

//----Funcion para el botón de regresar a pantalla de pago-------
@Composable
fun BackButton(onBack: () -> Unit) {
    Button(
        onClick = onBack,
        modifier = Modifier .padding(vertical=4.dp)
                            .height(36.dp),

        colors = ButtonDefaults.buttonColors(
            PrimaryPinkBlendedTwo,
            contentColor = PurpleLight
        ),
            //forma del botón
        shape = RoundedCornerShape(14.dp)
    ) {
        Text(stringResource(R.string.backButtonText),
        fontSize = 16.sp,
        fontFamily = FontFamily(Font(R.font.hack)),
        fontWeight = FontWeight.Bold
        )
    }
}
