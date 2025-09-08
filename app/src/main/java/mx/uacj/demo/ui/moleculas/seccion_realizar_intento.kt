package mx.uacj.demo.ui.moleculas

import android.util.Log
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview


@Composable
fun FormularioTextoConBoton(
        texto: String,
        al_cambiar_el_texto: (String) -> Unit,
        al_pulsar_boton: () -> Unit ,
        etiqueta: String = "PLACE HOLDER",
        modificador: Modifier = Modifier){
    var texto_introducido_por_el_usuario by remember { mutableStateOf("") }

    Row(modifier = modificador.fillMaxWidth()) {
        TextField(
            value = texto,
            onValueChange = al_cambiar_el_texto

        )

        Button(onClick = al_pulsar_boton )
        {
            Text(etiqueta)
        }
    }
}

@Preview(showBackground = true)
@Composable
    fun PrevistaFormularioTextoConBoton() {
        FormularioTextoConBoton(
            texto = "",
            al_cambiar_el_texto = {},
            al_pulsar_boton = {
                Log.v("Preview", "Código de la preview")
            }
        )
}