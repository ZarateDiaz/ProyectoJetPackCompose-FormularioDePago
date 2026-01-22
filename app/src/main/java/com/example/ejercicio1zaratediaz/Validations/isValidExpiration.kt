package com.example.ejercicio1zaratediaz.Validations

import java.time.LocalDate

//validar fecha valida que la fecha no sea de tarjeta expirada
fun isValidExpiration(month: Int, year: Int): Boolean {
    val currentDate = LocalDate.now()
    val currentYear = currentDate.year
    val currentMonth = currentDate.monthValue

    return when {
        year < currentYear -> false
        year == currentYear && month < currentMonth -> false
        else -> true
    }


}