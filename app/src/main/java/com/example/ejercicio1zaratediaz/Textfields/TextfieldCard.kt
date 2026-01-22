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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ejercicio1zaratediaz.R
import com.example.ejercicio1zaratediaz.Validations.isValidCardNumber
import com.example.ejercicio1zaratediaz.ui.theme.ColorLight

import com.example.ejercicio1zaratediaz.ui.theme.MyPink
import com.example.ejercicio1zaratediaz.ui.theme.MyRed
import com.example.ejercicio1zaratediaz.ui.theme.PrimaryPinkBlendedDark



@Composable
//-------------------------------------------CAMPO NUMERO DE TARJETA ---------------------------------------------------------------
fun TextfieldCard(creditcard:String,cardNumber:String, onCardChange:(String)-> Unit)
{
    var userType by rememberSaveable { mutableStateOf(false) }
    //var errorMessage by remember {mutableStateOf(null)}
    //longitud requerida de digitos  segun el tipo de tarjeta
    val numberLength= when (creditcard){
        stringResource(R.string.American_Express) ->15
        else-> 16 //Visa o Mastercard
    }
    // en caso de ingresar tipo de tarjeta se habilita
    val isEnabled = creditcard.isNotBlank()
    //validacion del primer numero
    val firstNumber = when (creditcard){
        stringResource(R.string.Visa)->cardNumber.startsWith(stringResource(R.string.prefixVisa))
        stringResource(R.string.MasterCard)->cardNumber.startsWith(stringResource(R.string.FirstPrefixMasterCard)) || cardNumber.startsWith(stringResource(R.string.secondprefixMastercard))
        stringResource(R.string.American_Express) -> cardNumber.startsWith(stringResource(R.string.firstPrefixAmex)) || cardNumber.startsWith(stringResource(R.string.secondPrefixAmex))
        else -> true // si no hay tipo, no valida todavía
    }

    // error si la longitud no coincide segun la tarjeta
   val errorNumber= userType && !isValidCardNumber(creditcard,cardNumber)

    //val isErrorCardNumber=!isValidCardNumber(creditcard,cardNumber)
    OutlinedTextField(
        value=cardNumber,

        onValueChange={ input->
            if (!userType){
                userType=true
            }
            if(isEnabled) {
                //solo acepta numeros y reciba la longitud de acuerdo con el tipo de tarjeta
                val cardNumberFilter = input.filter { it.isDigit() }
                if (cardNumberFilter.length <= numberLength ) {
                    onCardChange(cardNumberFilter)
                }

            }
        },
        shape = RoundedCornerShape(8.dp),
        leadingIcon = {
            Box(
                modifier = Modifier
                    .size(32.dp) // tamaño del círculo
                    .background(
                        color = PrimaryPinkBlendedDark, // fondo claro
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
            unfocusedBorderColor = MyPink,//no escribe
            //error
            errorBorderColor = MyRed,  // Rojo error
            //deshabilitado borde
            disabledBorderColor = Color.Gray // deshabilitado

        ),
        textStyle = MaterialTheme.typography.bodyLarge.copy(
            fontSize = 17.sp,
            fontWeight = FontWeight.Medium,

            ),
        label={Text(
            stringResource(R.string.textNumberCard),
            fontSize = 17.sp,
            fontFamily = FontFamily(Font(R.font.garet_book))


        )},
        isError = errorNumber,
        enabled = isEnabled,
        singleLine = true,
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number, imeAction = ImeAction.Done),

        )
    // Mensaje de error  debajo del campo en caso de que el prefijo no sea correcto
    if (errorNumber) {
        when {
            // si el campo esta vacio
            cardNumber.isEmpty() -> {
                Text(
                    text = stringResource(R.string.enterNumberCard),
                    color = MaterialTheme.colorScheme.error,
                    style = MaterialTheme.typography.bodySmall
                )
        }
            //si el primer numero no coicide con la tarjeta
        !firstNumber -> {
            Text(
                text = when (creditcard) {
                    stringResource(R.string.Visa) -> stringResource(R.string.messageVisa)
                    stringResource(R.string.MasterCard) -> stringResource(R.string.messageMastercard)
                    stringResource(R.string.American_Express) -> stringResource(R.string.messageAmex)
                    else -> ""
                },
                color = MaterialTheme.colorScheme.error,
                style = MaterialTheme.typography.bodySmall
            )
        }
            // caso en que la longitud de la tarjeta sea menor que los digitos requieridos
            cardNumber.length < numberLength -> {
                Text(
                    text = stringResource(R.string.messageMissingDigits,numberLength - cardNumber.length),
                    color = MaterialTheme.colorScheme.error,
                    style = MaterialTheme.typography.bodySmall,
                    modifier = Modifier.padding(top = 4.dp)
                )

            }
            //caso de que sean más digitos que los requeridos dependiendo del tipo de tarjeta
            cardNumber.length > numberLength -> {
                Text(
                    text=stringResource(R.string.messageDigits),
                    color = MaterialTheme.colorScheme.error,
                    style = MaterialTheme.typography.bodySmall,
                    modifier = Modifier.padding(top = 4.dp)
                )
            }
        }

    }


}