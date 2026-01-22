package com.example.ejercicio1zaratediaz.Textfields

import android.graphics.drawable.Icon
import androidx.annotation.DrawableRes
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Icon
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.SegmentedButtonDefaults.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource

import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType

import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ejercicio1zaratediaz.R
import com.example.ejercicio1zaratediaz.ui.theme.DarkTextColor

@Composable
//Función del textfield del usuario
fun UsuarioTextField(
    @DrawableRes leadingIconRes: Int,
    modifier: Modifier= Modifier,
    placeHolderText:String,
    user:String,
    onUserChange:(String)-> Unit,

){
    TextField(
        modifier = modifier.fillMaxWidth().height(62.dp),
        value = user,
        onValueChange = onUserChange,

        singleLine = true,
        shape = RoundedCornerShape(percent = 50),
        colors = TextFieldDefaults.colors(
            focusedIndicatorColor = Color.Transparent,
            disabledIndicatorColor = Color.Transparent,
            unfocusedIndicatorColor = Color.Transparent,
            focusedTextColor = DarkTextColor,
            unfocusedTextColor = DarkTextColor,
            unfocusedPlaceholderColor=DarkTextColor,
            focusedPlaceholderColor=DarkTextColor,
            focusedLeadingIconColor=DarkTextColor,
            unfocusedLeadingIconColor=DarkTextColor,
            focusedContainerColor=Color.White,
            unfocusedContainerColor = Color.White

        ),
        textStyle = MaterialTheme.typography.bodyLarge.copy(
            fontSize = 20.sp,
            fontWeight = FontWeight.Medium,

        ) ,
        placeholder={
            Text(
                text=placeHolderText,
                fontSize = 20.sp,
                fontFamily = FontFamily(Font(R.font.garet_book))
            )
        },
        leadingIcon = {
            Icon(
                painter = painterResource(leadingIconRes),
                contentDescription = stringResource(R.string.userImageDescription),
                modifier = modifier.size(24.dp)


            )
        },

        keyboardOptions = KeyboardOptions(
            keyboardType = KeyboardType.Text,
            imeAction = ImeAction.Next //aparece un botón de siguiente en el teclado
        )
    )
}