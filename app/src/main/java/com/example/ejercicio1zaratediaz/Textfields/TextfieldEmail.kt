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
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Email

import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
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
import com.example.ejercicio1zaratediaz.Validations.isValidEmail
import com.example.ejercicio1zaratediaz.ui.theme.ColorLight

import com.example.ejercicio1zaratediaz.ui.theme.GreenLight
import com.example.ejercicio1zaratediaz.ui.theme.MyPink
import com.example.ejercicio1zaratediaz.ui.theme.MyRed



//campo para el correo
@Composable
fun TextfieldEmail(email:String,onEmailChange:(String)->Unit){
    var userInput by rememberSaveable { mutableStateOf(false) }
    //se muestra error cuando el usuario escribe si el email esta vacio o el email no es valido
    val showError=rememberSaveable (email, userInput){
       userInput && (email.isBlank() || !isValidEmail(email))
    }
    //si el email no esta vacio y es invalido se muestra otro mensaje
    val emailError = rememberSaveable(email) {
        email.isNotEmpty() && !isValidEmail(email)
    }
    //mensajes de error
    val errorMessage = when {
        userInput && email.isBlank() -> stringResource(R.string.enterEmail)
        emailError -> stringResource(R.string.emailMessageError)
        else -> null
    }

    OutlinedTextField(
        value=email,{inputEmail ->
            if(!userInput){
                userInput=true
            }
            //limita longitud a 50  y evita espacios
            if (!inputEmail.contains(" ") && inputEmail.length <= 50) {
                onEmailChange(inputEmail)
            }

        },
        shape = RoundedCornerShape(8.dp),
        leadingIcon = {
            Box(
                modifier = Modifier
                    .size(32.dp) // tamaño del círculo
                    .background(
                        color = GreenLight, // fondo claro
                        shape = CircleShape
                    ),
                contentAlignment = Alignment.Center
            ) {

                Icon(
                    Icons.Default.Email,
                    contentDescription = "" ,
                    tint = ColorLight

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
        textStyle = MaterialTheme.typography.bodyLarge.copy(
            fontSize = 17.sp,
            fontWeight = FontWeight.Medium,

            ),
        label = {
            Text(
                stringResource(R.string.email),
                fontSize = 17.sp,
                fontFamily = FontFamily(Font(R.font.garet_book))
            )},
        placeholder = { Text(stringResource(R.string.emailExample)) },
        singleLine = true,
        isError = showError,
        trailingIcon = {
            // Icono de check si el correo está bien
            if (email.isNotEmpty()) {
                Icon(
                    imageVector = if (!emailError) Icons.Default.Check else Icons.Default.Close,
                    contentDescription = null,
                    tint = if (!emailError) Color.Green else MaterialTheme.colorScheme.error
                )
            }
        },
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email,
            imeAction = ImeAction.Done),

        )
    if (showError && errorMessage!=null){
        Text(
            text=errorMessage ,
            color = MaterialTheme.colorScheme.error,
            style = MaterialTheme.typography.bodySmall,
            modifier = Modifier.padding(start = 16.dp, top = 4.dp)

        )
    }


}
