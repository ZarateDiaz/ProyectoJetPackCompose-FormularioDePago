package com.example.ejercicio1zaratediaz.Textfields

import androidx.annotation.DrawableRes
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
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
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ejercicio1zaratediaz.R
import com.example.ejercicio1zaratediaz.ui.theme.DarkTextColor


//Función para el campo contraseña
@Composable
fun PasswordTextfield(
    @DrawableRes leadingIconRes: Int,
   // modifier: Modifier= Modifier,
    placeHolderText:String,
    password:String,
    passwordVisible: Boolean,
    onPasswordChange:(String)->Unit,
    onToggleVisibility: ()-> Unit
){
    TextField(
        modifier = Modifier.fillMaxWidth().height(62.dp).padding(horizontal = 24.dp),

        value = password,
        onValueChange = onPasswordChange,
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

            ),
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
                contentDescription = stringResource(R.string.iconPasswordDescription),
                modifier = Modifier.size(24.dp)


            )
        },
                visualTransformation = if (passwordVisible)
            VisualTransformation.None else PasswordVisualTransformation(),
        //icono para mostrar y ocultar el password
        trailingIcon = {
            val image = if (passwordVisible) Icons.Default.Visibility else Icons.Default.VisibilityOff
            IconButton(onClick = onToggleVisibility) {
                Icon(imageVector = image, contentDescription = null)
            }
        },
        keyboardOptions = KeyboardOptions(
            keyboardType = KeyboardType.Password,
            imeAction = ImeAction.Done //botón de listo
        )
    )
}