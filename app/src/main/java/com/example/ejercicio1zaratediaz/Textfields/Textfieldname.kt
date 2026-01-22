package com.example.ejercicio1zaratediaz.Textfields


import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Person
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
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.input.KeyboardType

import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ejercicio1zaratediaz.R
import com.example.ejercicio1zaratediaz.Validations.isValidName
import com.example.ejercicio1zaratediaz.ui.theme.BlueLight
import com.example.ejercicio1zaratediaz.ui.theme.ColorLight

import com.example.ejercicio1zaratediaz.ui.theme.MyPink
import com.example.ejercicio1zaratediaz.ui.theme.MyRed
import com.example.ejercicio1zaratediaz.ui.theme.Purple80
//cantidad maxima de espacios
private const val Max_Spaces=2
//cantidad maxima de caracteres
private const val Max_Letters=13
//filtro de acentos y dieresis
private val Filter_Accents ="[ÀÈÌÒÙÁÉÍÓÚÄËÏÖÜÑ]".toRegex()
//filtro de no usar doble espacio despues de una letra
private val Double_Space_filter="\\s{2,}".toRegex()

@Composable
//-------------------------------------------CAMPO DEL NOMBRE---------------------------------------------------------------
fun Textfieldname(firstname:String, lastname: String, onFirstNameChange:(String)-> Unit, onLastNameChange:(String)-> Unit,creditcard:String) {
    var errorName by rememberSaveable { mutableStateOf(false) }

    // variables si el usuario escribió en el campo
    var firstNameInput by rememberSaveable { mutableStateOf(false) }
    var lastNameInput by rememberSaveable { mutableStateOf(false) }
    //se llama a la funcion de validacion del nombre
    val isFirstNameValid = isValidName(firstname)
    val isLastNameValid = isValidName(lastname)
    //revisa que el tipo de tarjeta no este vacio para habilitarse
    val isCreditCardenabled=creditcard.isNotEmpty()
    var deleteSpace by rememberSaveable { mutableStateOf("") }
    var nameCorrected by rememberSaveable { mutableStateOf("") }
    var letter by rememberSaveable { mutableStateOf(0) }
    var space by rememberSaveable { mutableStateOf(0) }


    Column(modifier = Modifier.fillMaxWidth()) {

        OutlinedTextField(
            value = firstname,
            onValueChange = { input ->
                if(!firstNameInput){
                    firstNameInput=true
                }
                // Elimina espacios al principio
               deleteSpace = input.trimStart()
                //el nombre ingresado se pone en mayusculas
                 nameCorrected = deleteSpace
                    .uppercase()
                    .replace(Filter_Accents, "") // elimina acentos y diéresis
                    .filter { it.isLetter() || it.isWhitespace() } // solo letras o espacio
                    .replace(Double_Space_filter, "") //el espacio multiple lo reemplaza por uno solo


                // cuenta letras sin espacio
                letter = nameCorrected.count { it.isLetter() }
                //cuenta los espacios
               space = nameCorrected.count { it.isWhitespace() }
                //es error en caso de que sobrepase el espacio o el maximo de letras
                errorName = space > Max_Spaces || letter > Max_Letters
                //si no hay error se actualiza el nombre
                if (!errorName) onFirstNameChange(nameCorrected)

            },

            textStyle = MaterialTheme.typography.bodyLarge.copy(
                fontSize = 17.sp,
                fontWeight = FontWeight.Medium,

                ) ,
            label = {
                Text(
                    text=stringResource(R.string.name),
                    fontFamily = FontFamily(Font(R.font.garet_book)),
                    fontSize = 17.sp,

                ) },
            leadingIcon = {
                Box(
                    modifier = Modifier
                        .size(32.dp) // tamaño del círculo
                        .background(
                            color = Purple80, // fondo claro
                            shape = CircleShape
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        Icons.Rounded.Person,
                        contentDescription = null,
                        tint= ColorLight
                    )
                }
            },
            placeholder = { Text(stringResource(R.string.exampleName)) },
            shape = RoundedCornerShape(8.dp),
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
            singleLine = true,
            isError = firstNameInput && !isFirstNameValid,
            enabled=isCreditCardenabled,


            keyboardOptions = KeyboardOptions(
                capitalization = KeyboardCapitalization.Characters,
                keyboardType = KeyboardType.Text,
                imeAction = ImeAction.Done
            ),
        )
        //en caso de que el campo está vacio y el usuario escribio se manda mensaje al usuario
        if (!isFirstNameValid && firstNameInput) {
            Text(
                text = stringResource(R.string.errorName),
                color = MaterialTheme.colorScheme.error,
                style = MaterialTheme.typography.bodySmall,
                modifier = Modifier.padding(start=16.dp,top = 4.dp)
            )
        }

        Spacer(modifier = Modifier.height(10.dp))
        OutlinedTextField(
            value = lastname,
            onValueChange = { input ->
                if(!lastNameInput){
                    lastNameInput=true
                }
                // Elimina espacios al principio
               deleteSpace = input.trimStart()
                //el nombre ingresado se pone en mayusculas
                nameCorrected = deleteSpace.uppercase()
                    .replace("[ÀÈÌÒÙÁÉÍÓÚÄËÏÖÜÑ]".toRegex(), "") // elimina acentos y diéresis
                    .filter { it.isLetter() || it.isWhitespace() }
                    .replace("\\s{2,}".toRegex(), "") //quita espacios dobles
                // cuenta letras sin espacio
                space = nameCorrected.count { it.isWhitespace() }
                //cuenta los espacios
               letter = nameCorrected.count(){it.isLetter()}
                //es error en caso de que sobrepase el espacio o el maximo de letras
                errorName = space > Max_Spaces || letter > Max_Letters
                //se actualiza el nombre sin error
                if (!errorName) onLastNameChange(nameCorrected)
            },
            textStyle = MaterialTheme.typography.bodyLarge.copy(
                fontSize = 17.sp,
                fontWeight = FontWeight.Medium,

                ),

            label = {
                Text(
                    stringResource(R.string.surname),
                    fontSize = 17.sp,
                    fontFamily = FontFamily(Font(R.font.garet_book))

                ) },
            placeholder = { Text(stringResource(R.string.surnameExample)) },
            shape = RoundedCornerShape(8.dp),
            leadingIcon = {
                Box(
                    modifier = Modifier
                        .size(32.dp) // tamaño del círculo
                        .background(
                            color = BlueLight, // fondo claro
                            shape = CircleShape
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        Icons.Rounded.Person,
                        contentDescription = null,
                        tint= ColorLight
                    )
                }
            },
            //en caso de que el usuario haya escrito y el campo este vacio
            isError = lastNameInput && !isLastNameValid,
            enabled=isCreditCardenabled,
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
            singleLine = true,

            keyboardOptions = KeyboardOptions(
                capitalization = KeyboardCapitalization.Characters,
                keyboardType = KeyboardType.Text,
                imeAction = ImeAction.Done
            ),
        )

        //en caso de que el campo está vacio se manda mensaje al usuario
        if (!isLastNameValid && lastNameInput) {
            Text(
                text = stringResource(R.string.errorSurname),
                color = MaterialTheme.colorScheme.error,
                style = MaterialTheme.typography.bodySmall,
                modifier = Modifier.padding(start=16.dp,top = 4.dp)
            )
        }
    }
}