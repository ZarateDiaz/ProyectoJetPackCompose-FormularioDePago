package com.example.ejercicio1zaratediaz.Screens
import androidx.compose.foundation.Image
import com.example.ejercicio1zaratediaz.Textfields.Textfieldname
import com.example.ejercicio1zaratediaz.Textfields.TextfieldCard
import com.example.ejercicio1zaratediaz.Textfields.TextfieldCVV
import com.example.ejercicio1zaratediaz.Textfields.TextfieldEmail
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement

import androidx.compose.foundation.layout.Column

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth

import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll



import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush

import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign

import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewScreenSizes
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController

import com.example.ejercicio1zaratediaz.Buttons.PayButton
import com.example.ejercicio1zaratediaz.Menus.ExpirationDate
import com.example.ejercicio1zaratediaz.Menus.MenuCreditCard
import com.example.ejercicio1zaratediaz.R
import com.example.ejercicio1zaratediaz.ResultScreenDestination
import com.example.ejercicio1zaratediaz.Textfields.AmountPay

import com.example.ejercicio1zaratediaz.Validations.isCardTypeSelected
import com.example.ejercicio1zaratediaz.Validations.isValidCVV
import com.example.ejercicio1zaratediaz.Validations.isValidCardNumber
import com.example.ejercicio1zaratediaz.Validations.isValidEmail
import com.example.ejercicio1zaratediaz.Validations.isValidName
import com.example.ejercicio1zaratediaz.ui.theme.ColorLight
import com.example.ejercicio1zaratediaz.ui.theme.PrimaryPinkBlended


import kotlin.random.Random

//-------FUNCION DE PANTALLA DE PAGO ------
@Composable
fun PaymentScreen(navController: NavController) {
    var firstname by rememberSaveable { mutableStateOf("") }
    var lastname by rememberSaveable { mutableStateOf("") }
    var cardNumber by rememberSaveable { mutableStateOf("") }
    var cvv by rememberSaveable { mutableStateOf("") }
    var email by rememberSaveable { mutableStateOf("") }

    var creditcard by rememberSaveable { mutableStateOf("") }
    var expirationDate by rememberSaveable { mutableStateOf<Long?>(null) }



    val amount = rememberSaveable { Random.nextInt(100, 5001) }

    //validar nombre y apellido que cuente letras y que no esten vacios maximo 13 caracteres cada uno
    val firstNameValid = isValidName(firstname)
    val lastNameValid = isValidName(lastname)
    //validar que el tipo de tarjeta esté seleccionada
    val creditCardSelected = isCardTypeSelected(creditcard)
    //validar que sean 16 o 15 digitos ademas de el numero por el que debe de empezar cada tarjeta
    val cardValid = isValidCardNumber(creditcard, cardNumber)
    //validar que el CVV sea de  4 o 3 digitos dependiendo de la tarjeta seleccionada
    val cvvValid =isValidCVV(creditcard,cvv)
    //validar que el email tenga @dominio.
    val emailValid = isValidEmail(email)
    //validar que la tarjeta no este vencida
    val expirationValid = expirationDate != null

    // revisa todas las condiciones para que el boton de pago de habilite
    val formValid = firstNameValid && lastNameValid && creditCardSelected &&
            cardValid && cvvValid && emailValid && expirationValid



    Column(
        modifier = Modifier
            .fillMaxSize()
            .systemBarsPadding()
            .background(
                Brush.verticalGradient(
                    0f to ColorLight,
                    1f to PrimaryPinkBlended
                )
            )

            .imePadding()
            .verticalScroll(
                rememberScrollState()
            ),

        horizontalAlignment = Alignment.CenterHorizontally
    ) {


        introduceMessages(title = stringResource(R.string.messageCard) )
        Spacer(modifier = Modifier.height(26.dp))
        //monto a pagar
        AmountPay(amount)

        Spacer(modifier = Modifier.height(16.dp))
        //tipo de tarjeta

        MenuCreditCard(
            creditcard = creditcard,
            onCreditCardType = { selectedType ->
                creditcard = selectedType
            }
        )
        Spacer(modifier = Modifier.height(10.dp))
        //Funcion para el campo nombre
        Textfieldname(firstname,lastname, onFirstNameChange = {firstname=it}, onLastNameChange = {lastname=it}, creditcard=creditcard)
        Spacer(modifier = Modifier.height(10.dp))

        //Numero de tarjeta

        TextfieldCard(creditcard=creditcard,cardNumber=cardNumber, onCardChange = { cardNumber = it })
        Spacer(modifier = Modifier.height(10.dp))

        //Campo para el cvv
        TextfieldCVV(creditcard=creditcard,cvv=cvv, onCVVChange = { cvv = it })

        Spacer(modifier = Modifier.height(10.dp))

        //fecha de expiracion
        ExpirationDate(
            creditcard=creditcard,
            selectedDate = expirationDate,
            onDateSelected = { date ->
                expirationDate = date
            }
        )

        Spacer(modifier = Modifier.height(10.dp))


        //campo para email
        TextfieldEmail(email, onEmailChange = { email = it })
        Spacer(modifier = Modifier.height(10.dp))

        //Boton para pagar
        PayButton(enabled = formValid, amount=amount, onClick = {
            navController.navigate(ResultScreenDestination(
                email=email,
                amount=amount.toDouble(),
                creditcard=creditcard,
                cardNumber=cardNumber
            )
            )
        })


    }
}
@Composable
private fun introduceMessages (
    title:String

) {
    Row (
        modifier = Modifier .fillMaxWidth()
                            .padding(start = 25.dp, top = 8.dp, end = 16.dp),
        horizontalArrangement = Arrangement.Start,
        verticalAlignment = Alignment.CenterVertically
    ){
           Text(
               text = title,
               modifier = Modifier.weight(1f),

               textAlign = TextAlign.Start,
               fontFamily = FontFamily(Font(R.font.quesha)),
               fontSize = 45.sp,

               fontWeight = FontWeight.ExtraBold,

           )
        Spacer(modifier = Modifier.width(10.dp))
        Image(
            painter = painterResource(R.drawable.ic_cards),
            contentDescription = stringResource(R.string.descriptionIcons),
            modifier = Modifier
                .size(100.dp)



        )

    }
    Spacer(modifier = Modifier.height(22.dp))

}
@PreviewScreenSizes
@Preview(showBackground = true)
@Composable
fun PaymentScreenPreview() {
    val navController = rememberNavController()
    PaymentScreen(navController)
}










