package com.example.ejercicio1zaratediaz.Menus


import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width

import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf

import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color

import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

import androidx.compose.ui.unit.sp
import com.example.ejercicio1zaratediaz.R
import com.example.ejercicio1zaratediaz.ui.theme.ButtonColorGray

import java.time.Instant

import java.time.ZoneId
import java.util.Locale

//experimental de material 3 para date picker


@OptIn(ExperimentalMaterial3Api::class)
@Composable
//Campo para la fecha de expiracion
fun ExpirationDate(onDateSelected: (Long?) -> Unit, selectedDate: Long?, creditcard: String) {
    var showDialog by rememberSaveable { mutableStateOf(false) }
    var errorMessage by rememberSaveable { mutableStateOf<String?>(null) }
    var selectedMonth by rememberSaveable { mutableStateOf("") }
    var selectedYear by rememberSaveable { mutableStateOf("") }
    val stateDate = rememberDatePickerState(initialSelectedDateMillis = selectedDate)

    // Determina si debe estar deshabilitado
    val isEnabled = creditcard.isNotBlank()
    val utcZone = stringResource(R.string.utc)
    //año maximo permitido
    val maxYear = 2035
    val errorMessageOutofDate = stringResource(R.string.errorMessageOutofDate, maxYear)
    val errorMessageCardOutofDate = stringResource(R.string.errorMessageCardOutofDate)
    val dateErrorMessageEmpty=stringResource(R.string.dateErrorMessageEmpty)
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        //fila para el botón y los textfields mes y año
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
        ) {
            //boton muestra fecha
            Button(
                onClick = { showDialog = true },
                enabled = isEnabled,
                modifier = Modifier
                    .weight(1f)
                    .height(55.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = ButtonColorGray,
                    contentColor = Color.White,


                )
            ) {
                Text(
                    text = stringResource(R.string.messageOutOfDate),
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    fontFamily = FontFamily(Font(R.font.garet_book))
                )
            }
            Spacer(modifier = Modifier.width(12.dp))
            // Campo Mes, recibe el valor del mes
            OutlinedTextField(
                value = selectedMonth,
                onValueChange = {},
                label = {
                    Text(
                        stringResource(R.string.mes),
                        fontSize = 17.sp,
                        fontFamily = FontFamily(Font(R.font.garet_book))
                    )
                        },

                enabled = false,
                modifier = Modifier.width(90.dp),

            )
            Spacer(modifier = Modifier.width(8.dp))
            // Campo Año, recibe el valor del año
            OutlinedTextField(
                value = selectedYear,
                onValueChange = {},
                label = { Text(
                    stringResource(R.string.year),
                    fontSize = 17.sp,
                    fontFamily = FontFamily(Font(R.font.garet_book))
                ) },
                enabled = false,
                modifier = Modifier.width(90.dp)
            )
        }
        //mostrar un dialogo con botones de cancelar y confirmar

        if (showDialog) {
            DatePickerDialog(
                onDismissRequest = {
                    showDialog = false
                    // Limpiar error al cerrar sin seleccionar
                    if (selectedMonth.isEmpty() && selectedYear.isEmpty()) {
                        errorMessage = null
                    }
                                   },
                //si se aprieta confirmar boton
                confirmButton = {
                    Button(
                        onClick = {
                            //se selecciona la fecha
                        val selectedMillis = stateDate.selectedDateMillis
                        if (selectedMillis != null) {
                            val selectedLocalDate = Instant.ofEpochMilli(selectedMillis)
                                .atZone(ZoneId.of(utcZone))
                                .toLocalDate()
                            //valor de año y mes
                            val year = selectedLocalDate.year
                            val month = selectedLocalDate.monthValue

                            // se toman los valores del mes y año y se pasan a string , para los textfields

                            selectedMonth=String.format(Locale.getDefault(), "%02d", month)
                            selectedYear = year.toString()

                            // Fecha actual válida (octubre 2025)
                            val currentYear = 2025
                            val currentMonth = 10
                            //si el año es mayor a 2035
                            if (year > maxYear) {
                                // mensaje de error solo acepta hasta 2035
                                errorMessage = errorMessageOutofDate
                                onDateSelected(null)
                                //en caso de que el año es menor que 2025 o que el mes sea antes de octubre de 2025
                            } else if (year < currentYear ||
                                (year == currentYear && month < currentMonth)
                            ) {
                                // mensaje tarjeta vencida
                                errorMessage = errorMessageCardOutofDate
                                onDateSelected(null)
                            } else {
                                // mensaje fecha válida
                                errorMessage = null
                                onDateSelected(selectedMillis)
                            }

                        }else {
                            // mensaje en caso de que  no se seleccionó fecha
                            errorMessage =dateErrorMessageEmpty
                            onDateSelected(null)
                        }
                            //se cierra datepicker
                        showDialog = false
                    }) {
                        Text(text = stringResource(R.string.confirmMessage))
                    }
                },
                //boton de cancelar
                dismissButton = {
                    OutlinedButton(onClick =
                        { showDialog = false
                           errorMessage=null
                        }) {
                        Text(stringResource(R.string.cancelled))
                    }
                }
            ) {
                //entrada al date picker
                DatePicker(state = stateDate)
            }
        }



        // Mostrar mensaje de error si la tarjeta está vencida o el año es mayor a 2035 o la fecha esta vacia
        errorMessage?.let {
            Text(
                text = it,
                color = MaterialTheme.colorScheme.error,
                style = MaterialTheme.typography.bodySmall,
                modifier = Modifier.padding(top = 4.dp)
            )
        }
    }
}