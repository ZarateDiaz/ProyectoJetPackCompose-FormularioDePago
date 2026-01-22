package com.example.ejercicio1zaratediaz.Buttons

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ejercicio1zaratediaz.R

import com.example.ejercicio1zaratediaz.ui.theme.GrayPinkTwo

import com.example.ejercicio1zaratediaz.ui.theme.PrimaryPinkDark



@Composable
//-------------Funcion para el boton de LOGIN-----------------
fun LoginButton(enabled:Boolean,onClick:()->Unit){
    Button(
        onClick=onClick,
        enabled=enabled,
        colors = ButtonDefaults.buttonColors(
            //color de fondo
            containerColor = PrimaryPinkDark,
            //color de letra
            contentColor = Color.White,
            //color cuando está deshabilitado
            disabledContentColor = GrayPinkTwo
        ),

        modifier= Modifier.fillMaxWidth().
                            height(70.dp).
                        padding(horizontal = 24.dp)
    ){
        Text(text=stringResource(R.string.entrar),
            fontSize = 48.sp,
            fontWeight = FontWeight.Medium,
            fontFamily = FontFamily(Font(R.font.elegant))
        )
    }
}