package com.example.ejercicio1zaratediaz.Screens

import com.example.ejercicio1zaratediaz.R
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize

import androidx.compose.foundation.layout.height

import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.rememberScrollState

import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Cancel
import androidx.compose.material.icons.filled.CheckCircle

import androidx.compose.runtime.Composable

import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush

import androidx.compose.ui.res.stringResource

import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

import androidx.navigation.compose.rememberNavController
import com.example.ejercicio1zaratediaz.Buttons.BackButton




import com.example.ejercicio1zaratediaz.Textfields.PaymentInfoCard
import com.example.ejercicio1zaratediaz.Textfields.PaymentResultIcon

import com.example.ejercicio1zaratediaz.ui.theme.BlueSky
import com.example.ejercicio1zaratediaz.ui.theme.MyGreen
import com.example.ejercicio1zaratediaz.ui.theme.MyRed
import com.example.ejercicio1zaratediaz.ui.theme.PurpleLight
import kotlin.random.Random

@Composable
fun ResultScreen(
    email: String,
    amount: Double,
    creditcard: String,
    cardNumber: String,
    onBack: () -> Unit,

){
    //determina si el pago fue exitoso o no
    val isSuccess = rememberSaveable { Random.nextDouble(0.0,1.0) < 0.75  } //75% de exito
    //mostrar los ultimos 4 digitos de tarjeta
    val lastDigits=if(cardNumber.length>=4) {cardNumber.takeLast(4)} else cardNumber
    //formato de hora y fecha de la transaccion
    val dateAndTime=stringResource(R.string.dateAndTime)
    // Fecha y hora de la transacción
    val dateTime = rememberSaveable {
        val now = java.time.LocalDateTime.now()
        now.format(java.time.format.DateTimeFormatter.ofPattern(dateAndTime))
    }
    // Colores e ícono según el resultado
    val color = if (isSuccess) MyGreen else MyRed
    val icon = if (isSuccess) Icons.Default.CheckCircle else Icons.Default.Cancel
    //mensaje de pago exitoso o fallido
    val message = if (isSuccess) stringResource(R.string.payMessage) else stringResource(R.string.payFailMessage)
    val messageTwo=if (isSuccess) stringResource(R.string.sucessfullPayment) else stringResource(R.string.failPayment)
    Column(
        modifier = Modifier

            .systemBarsPadding()
            .fillMaxSize()
            .verticalScroll(
                rememberScrollState()
            )
            .background(
                Brush.verticalGradient(
                    0f to PurpleLight,
                    1f to BlueSky
                )
            )
        ,

        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally

    ){
        //icono de check o error y mensaje de error o exito
        PaymentResultIcon(icon=icon, color = color,message, subText = messageTwo)
        Spacer(modifier = Modifier.height(16.dp))

        //card para mostrar los datos ingresados
        PaymentInfoCard(email=email,amount=amount,creditcard=creditcard,lastDigits=lastDigits,dateTime=dateTime)
       //boton de regresar a la pantalla de pago

        Spacer(modifier = Modifier.height(16.dp))
        BackButton (onBack=onBack)

    }
}
@Preview(showBackground = true)
@Composable
fun ResultScreenPreview() {
    val navController = rememberNavController()
    ResultScreen(email="", amount = 0.0, creditcard = "", cardNumber = "", onBack = {})

}
