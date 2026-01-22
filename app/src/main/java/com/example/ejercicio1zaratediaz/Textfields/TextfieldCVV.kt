package com.example.ejercicio1zaratediaz.Textfields


import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CreditCard

import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf

import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color

import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ejercicio1zaratediaz.R
import com.example.ejercicio1zaratediaz.Validations.isValidCVV
import com.example.ejercicio1zaratediaz.ui.theme.ColorLight

import com.example.ejercicio1zaratediaz.ui.theme.MyPink
import com.example.ejercicio1zaratediaz.ui.theme.MyRed

import com.example.ejercicio1zaratediaz.ui.theme.Purple



//-------------------------------------------CAMPO NUMERO DE CVV ---------------------------------------------------------------
@Composable
fun TextfieldCVV (
    creditcard:String,cvv:String,
    onCVVChange:(String)-> Unit,

){
    // variable si el usuario interactuo
    var userInput by rememberSaveable { mutableStateOf(false) }
    //longitud requerida de digitos  segun el tipo de tarjeta
    val numberLength= when (creditcard){
       stringResource(R.string.American_Express) ->4
        else-> 3 //Visa o Mastercard
    }
    // Determina si debe estar deshabilitado
    val enabledCVV = creditcard.isNotEmpty()

    //es error  si no cumple con la validacion o esta vacio
    val errorCVV= if(userInput){
       cvv.isBlank()|| cvv.isNotBlank() && !isValidCVV(creditcard, cvv)
    } else{
        //si no ha escrito no muestra error
        false
    }

    val errorMessage = when {
        cvv.isBlank() -> stringResource(R.string.enterCVV)
        cvv.length < numberLength -> stringResource(R.string.messageMissingDigits,numberLength - cvv.length)
        cvv.length > numberLength -> stringResource(R.string.cvvMaxDigits)
        else -> null
    }

    OutlinedTextField(
        value=cvv, onValueChange = {input ->
            if(!userInput){
                userInput=true
            }
            //filtrar digitos a solo digitos del 0-9 y limitar longitud hasta 4
            val numberfilter=input.filter {it.isDigit()  }

            if(numberfilter.length<=numberLength){
                onCVVChange(numberfilter)
            }


        },
        textStyle = MaterialTheme.typography.bodyLarge.copy(
            fontSize = 17.sp,
            fontWeight = FontWeight.Medium,

            ),
        label = {
            Text(
            stringResource(R.string.textCVV),
                fontSize = 17.sp,
                fontFamily = FontFamily(Font(R.font.garet_book))
        )},
        singleLine = true,
        shape = RoundedCornerShape(8.dp),
        leadingIcon = {
            Box(
                modifier = Modifier
                    .size(32.dp) // tamaño del círculo
                    .background(
                        color = Purple, // fondo claro
                        shape = CircleShape
                    ),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    Icons.Rounded.CreditCard,
                    contentDescription = null,
                    modifier = Modifier.size(24.dp),
                    tint= ColorLight
                )
            }
        },
        modifier = Modifier.fillMaxWidth().padding(vertical=4.dp, horizontal = 20.dp),
        colors = OutlinedTextFieldDefaults.colors(
            focusedContainerColor = Color.White, //fondo
            unfocusedContainerColor = Color.White,
            //borde
            focusedBorderColor = Color.LightGray, //esta escribiento
            unfocusedBorderColor = MyPink, //no escribe
           //error
            errorBorderColor = MyRed,  // Rojo error
           //deshabilitado borde
            disabledBorderColor = Color.Gray // deshabilitado

        ),

        isError = errorCVV,
        enabled = enabledCVV,
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.NumberPassword, imeAction = ImeAction.Done),
        visualTransformation = VisualTransformation.None)
    //MUESTRA MENSAJES DE ERROR
    if (  errorCVV && errorMessage != null
        ) {
        Text(
            text = errorMessage,
            color = MaterialTheme.colorScheme.error,
            style = MaterialTheme.typography.bodySmall,
            modifier = Modifier.padding(top = 4.dp)
        )
    }

}