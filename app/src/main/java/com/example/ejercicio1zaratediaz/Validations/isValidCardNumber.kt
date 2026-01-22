package com.example.ejercicio1zaratediaz.Validations

import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import com.example.ejercicio1zaratediaz.R

// Validar número de tarjeta según el tipo seleccionado
@Composable
fun isValidCardNumber(cardType: String, cardNumber: String): Boolean {
    return when (cardType) {
        stringResource(R.string.Visa) -> cardNumber.startsWith(stringResource(R.string.prefixVisa)) && cardNumber.length == 16
        stringResource(R.string.MasterCard) -> (cardNumber.startsWith(stringResource(R.string.FirstPrefixMasterCard)) || cardNumber.startsWith(stringResource(R.string.secondprefixMastercard))) && cardNumber.length == 16
        stringResource(R.string.American_Express) -> (cardNumber.startsWith(stringResource(R.string.firstPrefixAmex)) || cardNumber.startsWith(stringResource(R.string.secondPrefixAmex))) && cardNumber.length == 15
        else -> false
    }
}