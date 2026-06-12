package upch.jamesss.gymtrack

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.compose.foundation.shape.RoundedCornerShape

@Composable
fun HomeScreen(navController: NavController) {

    var completada by remember {
        mutableStateOf(false)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),

        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = "Rutina del Lunes: Pecho y Tríceps",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(30.dp))

        Button(
            onClick = {
                completada = !completada
            },
            shape = if (completada)
                RoundedCornerShape(4.dp)
            else
                RoundedCornerShape(20.dp),

            colors = ButtonDefaults.buttonColors(
                containerColor =
                    if (completada)
                        MaterialTheme.colorScheme.tertiary
                    else
                        MaterialTheme.colorScheme.primary
            )
        ) {
            Text(
                if (completada)
                    "¡Rutina Completada!"
                else
                    "Marcar como Completada"
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = {
                navController.navigate("detalles")
            }
        ) {
            Text("Ver Ejercicios")
        }
    }
}