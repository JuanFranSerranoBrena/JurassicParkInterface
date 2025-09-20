package mx.uacj.estudiantes.jurassicpark.moleculas

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import mx.uacj.estudiantes.jurassicpark.R

@Preview
@Composable
fun EstatusVehiculo(){
    Row(
        modifier = Modifier
            .padding(10.dp)
    ){
        Image(
            painter = painterResource(id = R.drawable.imagene_jurassic_01),
            contentDescription = "Foto estatus vehiculo",
            modifier =  Modifier
                .fillMaxWidth()
                .height(310.dp),
        )
    }
}
