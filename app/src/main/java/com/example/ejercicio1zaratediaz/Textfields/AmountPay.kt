package com.example.ejercicio1zaratediaz.Textfields

import androidx.compose.foundation.layout.Arrangement

import androidx.compose.foundation.layout.Row

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight

import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

import com.example.ejercicio1zaratediaz.R

import com.example.ejercicio1zaratediaz.ui.theme.PrimaryPinkDark



//---------------FUNCION CANTIDAD DE PAGO-------------------------
@Composable
fun AmountPay(amount: Int) {


//-----FILA PARA EL PRECIO Y EL TOTAL----
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(start = 16.dp, top = 8.dp, end = 4.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = stringResource(R.string.amount),
            fontFamily = FontFamily(Font(R.font.hack)),
            fontWeight = FontWeight.Bold,
            fontSize = 25.sp,
            color = PrimaryPinkDark
        )

        Text(


            text=stringResource(R.string.amount_simbol,amount.toDouble()),
            fontFamily = FontFamily(Font(R.font.hack)),
            fontWeight = FontWeight.Bold,
            fontSize = 23.sp,
            color = PrimaryPinkDark
        )
    }
}

