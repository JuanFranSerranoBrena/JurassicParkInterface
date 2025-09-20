package mx.uacj.estudiantes.jurassicpark.cambiar_pantalla

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import java.lang.reflect.Modifier

@Preview
@Composable
fun MenuEncabezado() {
    Row(
        modifier = androidx.compose.ui.Modifier
            .fillMaxWidth()
            .padding(8.dp),
        horizontalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        PlantillaBotones("VEHICLE")
        PlantillaBotones("TOUR")
        PlantillaBotones("POWER")
        PlantillaBotones("TIME")
    }
}

@Composable
fun PlantillaBotones(text: String) {
    Button(
        onClick = { },
        colors = ButtonDefaults.buttonColors(
            containerColor = Color(0x879191),
            contentColor = Color.White
        ),
        modifier = androidx.compose.ui.Modifier
            .width(70.dp)
            .height(20.dp)
            .background(Color.DarkGray),
        shape = RoundedCornerShape(1.dp),
        contentPadding = PaddingValues(0.dp)
    ) {
        Text(text)
    }
}