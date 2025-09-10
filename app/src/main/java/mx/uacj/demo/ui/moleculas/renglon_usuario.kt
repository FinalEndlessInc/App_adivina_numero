package mx.uacj.demo.ui.moleculas

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun RenglonUsuario(columna_1: String, columna_2: String, fondo: Color = Color.White){
    Row(modifier = Modifier
        .fillMaxWidth()
        .padding(25.dp)
        .background(fondo)
    ){
        Text(
            columna_1,
            modifier = Modifier
                .padding(horizontal = 25.dp)
                .width(150.dp)
                ,color = Color.Blue
        )
        Text(columna_2)

    }
}