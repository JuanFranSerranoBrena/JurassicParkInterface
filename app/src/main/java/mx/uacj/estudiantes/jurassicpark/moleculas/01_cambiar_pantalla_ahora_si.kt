package mx.uacj.estudiantes.jurassicpark.moleculas
/*

///////////////////////////
NO SUPE HACER ESTO DE CAMBIAR PANTALLA DISCULPE PROFE
///////////////////////////


import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import mx.uacj.estudiantes.jurassicpark.VehicleScreen
import mx.uacj.estudiantes.jurassicpark.pantallas.PowerScreen
import mx.uacj.estudiantes.jurassicpark.pantallas.TimeScreen
import mx.uacj.estudiantes.jurassicpark.pantallas.TourScreen

enum class Pantallas {
    Vehicle,
    Tour,
    Power,
    Time
}

@Composable
fun PantallaNavegacion(modificador: Modifier = Modifier) {
    var mostrarPantalla by remember { mutableStateOf(Pantallas.Vehicle) }

    Column {
        // Botones del encabezado
        Row {
            Button(onClick = { mostrarPantalla = Pantallas.Vehicle }) {
                Text("Vehicle")
            }
            Button(onClick = { mostrarPantalla = Pantallas.Tour }) {
                Text("Tour")
            }
            Button(onClick = { mostrarPantalla = Pantallas.Power }) {
                Text("Power")
            }
            Button(onClick = { mostrarPantalla = Pantallas.Time }) {
                Text("Time")
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Mostrar la pantalla según el estado
        when (mostrarPantalla) {
            Pantallas.Vehicle -> VehicleScreen(modificador)
            Pantallas.Tour -> TourScreen(modificador)
            Pantallas.Power -> PowerScreen(modificador)
            Pantallas.Time -> TimeScreen(modificador)
        }
    }
}
*/