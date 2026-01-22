package com.example.ejercicio1zaratediaz.Validations

import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import com.example.ejercicio1zaratediaz.R

// Validar CVV según el tipo de tarjeta
@Composable
fun isValidCVV(cardType: String, cvv: String): Boolean {

        return when (cardType) {
            stringResource(R.string.American_Express) -> cvv.length == 4 && cvv.all { it.isDigit() }
            stringResource(R.string.Visa), stringResource(R.string.MasterCard) -> cvv.length == 3 && cvv.all { it.isDigit() }
            else -> false
        }


}