package mx.uacj.estudiantes.jurassicpark.moleculas

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Home
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.datastore.core.Storage

@Preview
@Composable
fun FooterIcons() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.White)
            .padding(8.dp),
        horizontalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        Column (
            modifier = Modifier
                .background(Color.Black)
                .padding(4.dp)
        ){
            Text("SYS ICONS",color = Color.White)
        }
        Row (horizontalArrangement = Arrangement.spacedBy(210.dp)) {
            Icon(Icons.Default.Home, contentDescription = "Macintosh")
            Icon(Icons.Default.Delete, contentDescription = "Trash")
        }
    }
}
