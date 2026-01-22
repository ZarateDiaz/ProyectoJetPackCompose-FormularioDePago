package com.example.ejercicio1zaratediaz

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.toRoute
import com.example.ejercicio1zaratediaz.Screens.LoginScreen
import com.example.ejercicio1zaratediaz.Screens.PaymentScreen
import com.example.ejercicio1zaratediaz.Screens.ResultScreen
import kotlinx.serialization.Serializable

@Composable
fun NavGraph(navController: NavHostController){
    NavHost(
        navController=navController,
        startDestination = LoginScreenDestination

    ){
        composable<LoginScreenDestination> {
            LoginScreen(navController)

        }
        composable<PaymentScreenDestination>{

            PaymentScreen(navController)

        }
        composable<ResultScreenDestination>{ backStackEntry->


            val args = backStackEntry.toRoute< ResultScreenDestination>()
            //se pasan los valores

            ResultScreen(
                email=args.email,
                amount = args.amount,
                creditcard = args.creditcard,
                cardNumber = args.cardNumber,
                onBack = { navController.navigate(PaymentScreenDestination) },


            )

        }

    }

}



@Serializable
object LoginScreenDestination
@Serializable
object PaymentScreenDestination
@Serializable
data class ResultScreenDestination(
    var email: String,
    var amount: Double,
    var creditcard:String,
    var cardNumber: String,

)