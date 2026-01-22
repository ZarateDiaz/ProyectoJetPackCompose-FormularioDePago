package com.example.ejercicio1zaratediaz.Textfields

import androidx.compose.foundation.BorderStroke

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AttachMoney
import androidx.compose.material.icons.filled.CalendarToday
import androidx.compose.material.icons.filled.CreditCard
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ejercicio1zaratediaz.R

import com.example.ejercicio1zaratediaz.ui.theme.DarkPink
import com.example.ejercicio1zaratediaz.ui.theme.DarkTextColor

import com.example.ejercicio1zaratediaz.ui.theme.GrayC2
import com.example.ejercicio1zaratediaz.ui.theme.GrayPinkTwo


@Composable
fun PaymentInfoCard(
    email: String,
    amount: Double,
    creditcard: String,
    lastDigits: String,
    dateTime: String
) {
    Spacer(modifier = Modifier.height(24.dp))
    Card(
        modifier = Modifier.fillMaxWidth()
                         .padding(16.dp),

        colors = CardDefaults.cardColors(
            containerColor = GrayC2,
        ),
        shape = RoundedCornerShape(12.dp),
        border= BorderStroke(1.dp,Color.Black),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 4.dp //sombra
        )
    ) {
        Column(modifier = Modifier.padding(16.dp),
              //espacio entre elementos
            verticalArrangement = Arrangement.spacedBy(8.dp)) {
            //Texto email
           PaymentInfoRow(
               label=stringResource(R.string.emailText),

               value=email,
               icon= Icons.Default.Email ,

           )
            //texto total
            PaymentInfoRow(
                label=stringResource(R.string.paid_amount ),
                value=stringResource(R.string.amount_simbol,amount),
                icon=Icons.Default.AttachMoney
                )
            //Tipo de tarjeta
            PaymentInfoRow(
                label=stringResource(R.string.amountText),
                value=creditcard,
                icon = Icons.Default.CreditCard
                )
            //Ultimos digitos de la tarjeta
            PaymentInfoRow(
                label=stringResource(R.string.lastDigitsCard),
                value=stringResource(R.string.masked_card_number, lastDigits),
                icon = Icons.Default.Visibility
                )
            //fecha y hora de la transaccion
            PaymentInfoRow(
                label=stringResource(R.string.dateTimeText),
                value=dateTime,
                icon = Icons.Default.CalendarToday,
                )
        }


    }
}

 @Composable
private fun PaymentInfoRow(label: String, value: String, icon: ImageVector) {

     Column(
         modifier = Modifier
             .fillMaxWidth()
             .padding(vertical = 4.dp),
         horizontalAlignment = Alignment.CenterHorizontally
     ) {
         Row(
             verticalAlignment = Alignment.CenterVertically

         ) {
             Icon(
                 imageVector = icon,
                 contentDescription = null,
                 tint = GrayPinkTwo,
                 modifier = Modifier.size(12.dp),

             )
             Spacer(modifier = Modifier.width(12.dp))
             Text(
                 text = label,
                 color = DarkPink,
                 fontFamily = FontFamily(Font(R.font.garet_book)),
                 fontSize = 16.sp,
                 fontWeight = FontWeight.ExtraBold,



             )
             Text(
                 text = value,
                 color = DarkTextColor,
                 fontWeight = FontWeight.ExtraBold,
                 fontFamily = FontFamily(Font(R.font.garet_book)),
                 fontSize = 16.sp,
                 textAlign = TextAlign.Center,
                 modifier = Modifier.padding(top = 4.dp)
                // modifier = Modifier.weight(1f),

                 )
         }
     }
 }