package com.example.ejercicio1zaratediaz.Validations


// validar email mediante una lista con letras antes que el arroba y al menos dos caracteres despues del punto

private val filterEmail="^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$".toRegex()
fun isValidEmail(email: String): Boolean {
    val strictRegex = filterEmail
    return strictRegex.matches(email)

}