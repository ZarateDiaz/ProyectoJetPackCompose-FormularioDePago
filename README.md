# Simulación de Inicio de Sesión y Pago con Tarjeta

## Descripción
Este proyecto es una aplicación Android desarrollada en Kotlin utilizando Jetpack Compose.
Fue realizado como proyecto escolar con el objetivo de practicar la creación de interfaces modernas,
validación de formularios y navegación entre pantallas.

La aplicación simula un flujo básico de autenticación y un proceso de pago con tarjeta de crédito.

## Funcionalidades
- Pantalla de inicio de sesión con usuario y contraseña
- Simulación de autenticación de usuario
- Formulario de pago con tarjeta de crédito
- Validación de datos ingresados por el usuario
- Generación de monto aleatorio de pago
- Resultado de pago exitoso o fallido de forma aleatoria
- Pantalla de resumen de la operación

## Datos solicitados en el formulario de pago
- Nombre del tarjetahabiente
- Número de tarjeta (16 dígitos)
- Tipo de tarjeta (Visa, MasterCard, American Express)
- Fecha de expiración (mes y año)
- CVV (3 o 4 dígitos)
- Correo electrónico (con validación de formato)

## Comportamiento de la aplicación
- El monto del pago se genera de forma aleatoria entre $100 y $5000 MXN
- Al presionar el botón de pagar, la aplicación muestra de manera aleatoria:
    - Pago exitoso
    - Pago no exitoso
- Se muestra un resumen de la operación que incluye:
    - Monto del pago
    - Últimos dígitos de la tarjeta
    - Fecha en que se realizó el pago

## Tecnologías utilizadas
- Kotlin
- Jetpack Compose
- Android Studio

## Propósito del proyecto
Proyecto académico enfocado en el aprendizaje de:
- Desarrollo de interfaces con Jetpack Compose
- Manejo de formularios
- Validación de datos
- Navegación entre pantallas
## Capturas de pantalla 
![Inicio de sesión](screenshots/login_screen.png)
![Formulario de pago](screenshots/payment_form.jpeg)
![Resumen del pago](screenshots/payment_summary.jpeg)

## Autor
Sofía Zárate
