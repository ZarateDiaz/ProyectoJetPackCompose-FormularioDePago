package com.example.ejercicio1zaratediaz.Menus

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ejercicio1zaratediaz.R

import com.example.ejercicio1zaratediaz.ui.theme.AmexColor
import com.example.ejercicio1zaratediaz.ui.theme.MasterCardColor
import com.example.ejercicio1zaratediaz.ui.theme.VisaBlue


//------FUNCION PARA EL MENU DESPLEGABLE  DE TIPO DE TARJETAS DE CREDITO---------
//Campo para el menu de tipo de tarjeta
@Composable
fun MenuCreditCard(creditcard: String, onCreditCardType: (String) -> Unit) {
    val visa = stringResource(R.string.Visa)
    val masterCard = stringResource(R.string.MasterCard)
    val american_Express = stringResource(R.string.American_Express)
    val visaColor = VisaBlue
    val masterColor = MasterCardColor
    val amexColor = AmexColor
    //lista de las tarjetas con nombre, icono y color de tarjeta
    val cards = listOf(
        Triple(visa, R.drawable.ic_visa, visaColor),
        Triple(masterCard, R.drawable.ic_mastercard, masterColor),
        Triple(american_Express, R.drawable.ic_amex, amexColor)
    )

    var expandedmenu by remember { mutableStateOf(false) }
    // coincidencia entre el tipo de tarjeta seleccionado y el nombre de la lista
    val selectedCard = cards.find { it.first == creditcard }

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp, horizontal = 20.dp)
    ) {

        Row(
            modifier = Modifier
                .align(Alignment.CenterEnd)
                .offset(x = (-50).dp)
                .width(80.dp),
            horizontalArrangement = Arrangement.End,
            verticalAlignment = Alignment.CenterVertically
        ) { //se muestra el iconos de la tarjeta
            cards.forEach { (cardType, iconRes, _) ->
                Icon(
                    painter = painterResource(id = iconRes),
                    contentDescription = stringResource(R.string.logo_description,cardType),
                    tint = Color.Unspecified,
                    modifier = Modifier
                        .size(20.dp)
                        .padding(horizontal = 1.dp)
                )
            }
        }

        OutlinedTextField(
            value = creditcard,
            onValueChange = { },
            label = {
                Text(
                    stringResource(R.string.cardType),
                    fontSize = 17.sp,
                    fontWeight = FontWeight.ExtraBold,
                    fontFamily = FontFamily(Font(R.font.garet_book))
                )
            },
            readOnly = true,
            shape = RoundedCornerShape(8.dp),
            modifier = Modifier.fillMaxWidth(),
            trailingIcon = {
                //icono de flecha para menu desplegable
                IconButton(
                    onClick = { expandedmenu = !expandedmenu },
                    modifier = Modifier.size(24.dp)
                ) {
                    Icon(
                        Icons.Default.ArrowDropDown,
                        contentDescription = stringResource(R.string.descrptionArrow)
                    )
                }
            },
            leadingIcon = {
                //icono de tarjeta seleccionada
                selectedCard?.let {
                    Icon(
                        painter = painterResource(id = it.second),
                        contentDescription = stringResource(R.string.selected_generic,it.first),
                        tint = Color.Unspecified,
                        modifier = Modifier.size(28.dp)
                    )
                }
            },
            colors = OutlinedTextFieldDefaults.colors(

                focusedBorderColor = selectedCard?.third ?: MaterialTheme.colorScheme.primary,
                unfocusedBorderColor = selectedCard?.third ?: MaterialTheme.colorScheme.outline
            )
        )

        DropdownMenu(
            expanded = expandedmenu,
            onDismissRequest = { expandedmenu = false }
        ) {
            cards.forEach { (type, iconRes, color) ->
                DropdownMenuItem(
                    text = {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            //iconos del menu
                            Icon(
                                painter = painterResource(id = iconRes),
                                contentDescription = null,
                                tint = Color.Unspecified,
                                modifier = Modifier.size(28.dp)
                            )
                            Text(
                                text = type,
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Bold,
                                fontFamily = FontFamily(Font(R.font.garet_book)),
                                modifier = Modifier.padding(start = 8.dp)
                            )
                        }
                    },
                    onClick = {
                        onCreditCardType(type)
                        expandedmenu = false
                    }
                )
            }
        }
    }
}