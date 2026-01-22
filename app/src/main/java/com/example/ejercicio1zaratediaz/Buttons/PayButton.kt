package com.example.ejercicio1zaratediaz.Buttons


import androidx.compose.foundation.layout.fillMaxWidth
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

import com.example.ejercicio1zaratediaz.ui.theme.GrayPinkTwo



//--------------Funcion para el boton para el pago----------
@Composable
fun PayButton(enabled:Boolean,amount: Int,onClick:()->Unit, ){
    Button(
        onClick=onClick,
        enabled=enabled,
        colors = ButtonDefaults.buttonColors(
            //color de fondo del color
            containerColor = GrayPinkTwo
        ),
        modifier = Modifier.fillMaxWidth()
                            .padding(vertical=4.dp, horizontal = 10.dp),
        shape = RoundedCornerShape(8.dp)
    ){
        Text(
            //formato de USD o MXN
            text= stringResource(R.string.payText,amount.toDouble()),
            fontSize = 20.sp,
            fontFamily = FontFamily(Font(R.font.hack)),
            fontWeight = FontWeight.Bold

        )
    }
}
