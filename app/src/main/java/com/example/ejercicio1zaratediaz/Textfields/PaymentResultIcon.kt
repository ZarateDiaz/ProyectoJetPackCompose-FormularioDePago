package com.example.ejercicio1zaratediaz.Textfields


import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ejercicio1zaratediaz.R

//----------Funcion de mensaje de pago exitoso o fallido con icono
//recibe el tipo de icono, color verde o rojo y texto exitoso o fallido
@Composable
fun PaymentResultIcon(icon: ImageVector, color: Color, text: String, subText: String) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        //separacion entre cada elemento
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Icon(
            imageVector = icon,
            contentDescription = stringResource(R.string.payment_icon,icon),
            tint = color,
            modifier = Modifier.size(90.dp)
        )
        Text(
            text=text,
            modifier=Modifier.fillMaxWidth(),
            textAlign = TextAlign.Center,
            color = color,
            fontSize = 25.sp,
            fontWeight = FontWeight.Bold,
            fontFamily = FontFamily(Font(R.font.hack))
        )
        Text(
            text=subText,
            modifier=Modifier.fillMaxWidth(),
            textAlign = TextAlign.Center,
            color = color,
            fontSize = 20.sp,
            fontWeight = FontWeight.Medium,
            fontFamily = FontFamily(Font(R.font.hack))
        )


    }
}
