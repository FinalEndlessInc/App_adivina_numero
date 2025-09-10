package mx.uacj.demo.ui.pantallas

import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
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
import mx.uacj.demo.modelos.Jugador
import mx.uacj.demo.ui.moleculas.FormularioTextoConBoton
import mx.uacj.demo.ui.moleculas.RenglonUsuario
import kotlin.random.Random

@Composable
fun PantallaJuego(modificador: Modifier = Modifier){
    var jugadores by remember { mutableStateOf(mutableListOf<Jugador>(
                    Jugador("Matias", 15),
                    Jugador("Lucas", 95),
                    Jugador("Brallan", 99)
    ))

    }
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

        FormularioTextoConBoton(
            etiqueta = "subir puntuacion",
            texto = "Nombre de usuario",
            al_cambiar_el_texto = { },
            al_pulsar_boton = { }
        )

        Column(modifier = Modifier.fillMaxSize()){
            RenglonUsuario(
                columna_1 = "Nombre de usuario",
                columna_2 = "Puntuacion"
            )
            for(jugador in jugadores){
                val color_renglon = when(jugador.puntuacion){
                    in 0..15 ->{
                        Color.Green
                    }

                    in 16..30 ->{
                        Color.Yellow
                    }

                    in 31..50 ->{
                        Color.Red
                    }

                    else ->{
                        Color.Black
                        continue
                    }
                }
                RenglonUsuario(
                    columna_1 = jugador.nombre,
                    columna_2 = "${jugador.puntuacion}",
                    fondo = color_renglon
                )

            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PrevistaDelJuego(){
    PantallaJuego()
}