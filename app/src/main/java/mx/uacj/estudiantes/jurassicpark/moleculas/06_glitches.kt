package mx.uacj.estudiantes.jurassicpark.moleculas

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Preview
@Composable
fun GlitchesList() {
    Column {
        Row(
            modifier = androidx.compose.ui.Modifier
                .fillMaxWidth()
                .padding(4.dp)
                .background(Color.DarkGray),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Text("GLITCHES", color = Color.White)
            Text("MAPS", color = Color.White)
            Text("SYSTEM", color = Color.White)
            Text("EMERG", color = Color.White)
        }
        Row(
            modifier = androidx.compose.ui.Modifier
                .fillMaxWidth()
                .padding(4.dp)
                .background(Color.White),
        )  {
            Column(
                modifier = androidx.compose.ui.Modifier
                    .padding(4.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Text("CHECK", color = Color.White, modifier = Modifier .background(Color.Red
                ))
                Text("CLEAR", color = Color.White, modifier = Modifier .background(Color.Green
                ))
                Text("CLEAR", color = Color.White, modifier = Modifier .background(Color.Green
                ))
                Text("CLEAR", color = Color.White, modifier = Modifier .background(Color.Green
                ))
                Text("CLEAR", color = Color.White, modifier = Modifier .background(Color.Green
                ))
                Text("CHECK", color = Color.White, modifier = Modifier .background(Color.Red
                ))
            }
            Column(
                modifier = androidx.compose.ui.Modifier
                    .padding(4.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Text("- Security Shutdown", color = Color.Black)
                Text("- Lock Failure", color = Color.Black)
                Text("- Check System Override = 0980", color = Color.Black)
                Text("- Backes Application = 0NOp8", color = Color.Black)
                Text("- Prepare Backup Up System", color = Color.Black)
                Text("- Problem Location = 8999.1k", color = Color.Black)
            }
        }
    }
}
