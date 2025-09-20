package mx.uacj.estudiantes.jurassicpark.pantallas

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import mx.uacj.estudiantes.jurassicpark.cambiar_pantalla.MenuEncabezado
import mx.uacj.estudiantes.jurassicpark.moleculas.BateriaVehiculo
import mx.uacj.estudiantes.jurassicpark.moleculas.BotonesDelMedio
import mx.uacj.estudiantes.jurassicpark.moleculas.EstatusVehiculo
import mx.uacj.estudiantes.jurassicpark.moleculas.GlitchesList
import mx.uacj.estudiantes.jurassicpark.moleculas.FooterIcons
import mx.uacj.estudiantes.jurassicpark.moleculas.MapaTour

@Preview(showBackground = true)
@Composable
fun PowerScreen(modificador: Modifier = Modifier) {
    Column(
        modifier = Modifier
            .fillMaxHeight()
            .background(Color.Gray)
        ,
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        MenuEncabezado()
        BateriaVehiculo()
        BotonesDelMedio()
        GlitchesList()
        FooterIcons()
    }
}