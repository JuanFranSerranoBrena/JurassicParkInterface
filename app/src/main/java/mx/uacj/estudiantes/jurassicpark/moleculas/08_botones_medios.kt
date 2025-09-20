package mx.uacj.estudiantes.jurassicpark.moleculas

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Preview
@Composable
fun BotonesDelMedio() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        // Primera fila: Hold, Quit, Next
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            PlantillaBotones("HOLD")
            PlantillaBotones("QUIT")
            PlantillaBotones("NEXT")
        }

        // Segunda fila: Start, controles
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            PlantillaBotones("START")
            PlantillaBotones("<<")
            PlantillaBotones(">>")
            PlantillaBotones("▶")
            PlantillaBotones("■")
        }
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
        modifier = Modifier
            .width(70.dp)
            .height(50.dp)
            .background(Color.DarkGray),
        shape = RoundedCornerShape(1.dp),
        contentPadding = PaddingValues(0.dp)
    ) {
        Text(text)
    }
}
