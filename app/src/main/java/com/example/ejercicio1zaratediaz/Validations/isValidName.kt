package com.example.ejercicio1zaratediaz.Validations

//Validar nombre o apellido: no vacío, solo letras, máximo 13
fun isValidName(name: String): Boolean {
    return name.isNotBlank() && name.count { it.isLetter() } <= 13
}