package mx.uacj.demo.ui.pantallas

import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import mx.uacj.demo.ui.moleculas.FormularioTextoConBoton
import kotlin.random.Random

@Composable
fun PantallaJuego(modificador: Modifier = Modifier){
    var texto_introducido_por_el_usuario by remember { mutableStateOf("") }
    var numero_de_intentos by remember { mutableStateOf(0) }

    var leyenda_advertencia by remember { mutableStateOf("") }

    //Elementos del juego
    var numero_aleatorio by remember { mutableStateOf(Random.nextInt(100)) }

    Column(modifier = modificador
                    .background(Color.Red)
                    .fillMaxWidth()
    ) {
        Text("Spoiler alert ${numero_aleatorio}")
        Text(
            text = "Place holder para las reglas",
            modifier = modificador.background(Color.Cyan)
        )

        Text(
            text = "Has tenido 0 intentos",
            modifier = modificador.background(Color.Yellow)
        )
        FormularioTextoConBoton(
            etiqueta = "Realizar intento",
            texto = texto_introducido_por_el_usuario,
            al_cambiar_el_texto = { texto ->
                texto_introducido_por_el_usuario = texto

            },
            al_pulsar_boton = {

                numero_de_intentos += 1
                val numero_convertido_intento: Int? = texto_introducido_por_el_usuario.toString().toIntOrNull()

                if(numero_convertido_intento != null){
                    numero_de_intentos += 1
                    if(numero_convertido_intento == numero_aleatorio){
                        leyenda_advertencia =  "El jugador ha ganado"
                    }else if(numero_convertido_intento!! > numero_aleatorio){
                        leyenda_advertencia =  "El numero es mayor al pensado"
                    }else{
                        leyenda_advertencia = "El numero es menor al pensado"
                    }
                }else{
                    leyenda_advertencia =  "Numero no valido"
                }
            },
            modificador =  Modifier
                .padding(15.dp)
                .background(Color.Gray)
        )

        Text(leyenda_advertencia)
    }
}

@Preview(showBackground = true)
@Composable
fun PrevistaDelJuego(){
    PantallaJuego()
}