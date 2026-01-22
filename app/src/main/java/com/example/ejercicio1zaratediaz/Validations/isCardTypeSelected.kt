package com.example.ejercicio1zaratediaz.Validations


// Validar que el tipo de tarjeta esté seleccionado
fun isCardTypeSelected(cardType: String): Boolean {
    return cardType.isNotBlank()
}