package com.example.ejercicio1zaratediaz.Screens


import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth

import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.rememberScrollState

import androidx.compose.foundation.verticalScroll

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavController



import androidx.navigation.compose.rememberNavController
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color

import androidx.compose.material3.MaterialTheme

import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight

import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.PreviewScreenSizes
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.example.ejercicio1zaratediaz.Buttons.LoginButton
import com.example.ejercicio1zaratediaz.PaymentScreenDestination
import com.example.ejercicio1zaratediaz.R
import com.example.ejercicio1zaratediaz.Textfields.PasswordTextfield
import com.example.ejercicio1zaratediaz.Textfields.UsuarioTextField

import com.example.ejercicio1zaratediaz.ui.theme.PrimaryPinkBlendedDark
import com.example.ejercicio1zaratediaz.ui.theme.PrimaryPinkBlendedTwo


//---------Pantalla LOGIN-------
@Composable
fun LoginScreen(navController: NavController){
    var user by rememberSaveable{ mutableStateOf("") }
    var password by rememberSaveable { mutableStateOf("") }
    var errorMessage by rememberSaveable { mutableStateOf("") }
    var passwordvisible by rememberSaveable { mutableStateOf(false) }
    //variable que verifica que los campos esten llenos
    val userpassValid=user.isNotBlank() && password.isNotBlank()

    val errorcode=stringResource(R.string.errorcode)
    val uservalid=stringResource(R.string.uservalid)
    val passwordvalid=stringResource(R.string.passwordvalid)

    Column(
        modifier = Modifier.fillMaxSize()
            .verticalScroll(
            rememberScrollState()
        )
            .systemBarsPadding()
            .imePadding()
        .background(
            Brush.verticalGradient(
                0f to PrimaryPinkBlendedDark,
                1f to PrimaryPinkBlendedTwo
            )
        ),

        horizontalAlignment = Alignment.CenterHorizontally
    )

    {
        //imagen de tarjeta
        Image(painter = painterResource(R.drawable.credit_card),
            contentDescription = null,
            modifier = Modifier
                .size(380.dp)
                .padding(start = 38.dp)

        )
        //mensaje de bienvenida y de inicio de sesion
        messages(
            title=stringResource(R.string.welcome),
            subtitle = stringResource(R.string.enteraccount)
        )


        Spacer(modifier = Modifier.height(10.dp))

        //Se llama a la función del campo usuario
        UsuarioTextField(
            //imagen de icono de persona
            leadingIconRes=R.drawable.ic_person,
            modifier=Modifier.padding(horizontal = 24.dp),
            placeHolderText=stringResource(R.string.usuario),
            user=user,
            onUserChange={
                //Solo acepta 12 caracteres no acepta espacios en el nombre de usuario
                newValue ->
                val userfilter = newValue.filter { !it.isWhitespace() } //elimina espacios
                if (userfilter.length <= 12) { //verifica longitud maxima
                    user = userfilter //en caso de que se cumplen ambas condiciones se hace la asignacion
                }

            }
        )

        Spacer(modifier = Modifier.height(10.dp))
        //campo contraseña
        PasswordTextfield(
            //icono de imagen llave
            leadingIconRes=R.drawable.key,

            placeHolderText = stringResource(R.string.contraseña),

            password=password,
            passwordvisible,
            onPasswordChange = {
                newValue ->
                //solo acepta hasta 13 caracteres (permite espacios)
                if(newValue.length<=13){ password=newValue }
            },
            //se muestra el icono si el usuario lo habilita
            onToggleVisibility = {passwordvisible=!passwordvisible}
        )
        //En caso de error en los datos de inicio de sesion se manda un mensaje
        if(errorMessage.isNotEmpty()){
            Spacer(modifier=Modifier.height(8.dp))
            Text(text=errorMessage,color= MaterialTheme.colorScheme.error, fontSize = 20.sp)
        }

        Spacer(modifier = Modifier.height(10.dp))

        // Botón de login
        LoginButton(
            enabled = userpassValid,
            onClick ={

                //verifica los datos para entrar y seguir a la pantalla del pago
                if (user==uservalid && password==passwordvalid){
                    errorMessage=""

                    navController.navigate(PaymentScreenDestination)
                }
                //en caso de no coincidir las credenciales  manda un mensaje de error
                else{
                    errorMessage=errorcode

                }


            }
        )


    }

}

@Composable
private fun messages (
    modifier:Modifier=Modifier,
    title:String,
    subtitle: String
    ) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        Text(
            text=title,
            modifier=Modifier.fillMaxWidth(),
            textAlign = TextAlign.Center,
            color = Color.White,
            fontSize = 55.sp,
            fontWeight = FontWeight.Medium,
            fontFamily = FontFamily(Font(R.font.quesha))
        )
        Text(
            text=subtitle,
            modifier=Modifier.fillMaxWidth(),
            textAlign = TextAlign.Center,
            color = Color.White,
            fontSize = 65.sp,
            fontWeight = FontWeight.Bold,
            fontFamily = FontFamily(Font(R.font.quesha))
        )

    }

}


//preview
@PreviewScreenSizes
@Preview(showBackground = true)
@Composable
fun LoginScreenPreview() {
    val navController = rememberNavController()
    LoginScreen(navController)
}