package mx.uacj.demo.ui.pantallas

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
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
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import mx.uacj.demo.controlador.ControladorSesionJuego
import mx.uacj.demo.controlador.viewModelJuegoAdivinaNumero
import mx.uacj.demo.modelos.Jugador
import mx.uacj.demo.ui.moleculas.FormularioTextoConBoton
import mx.uacj.demo.ui.moleculas.RenglonUsuario
import kotlin.random.Random

enum class Estados_juego{
    esta_jugando,
    ha_ganado
}

@Composable
fun PantallaJuego(modificador: Modifier = Modifier){
    var fuente_jugadores = viewModelJuegoAdivinaNumero()
    var juego = ControladorSesionJuego()
    var intento_del_usuario by remember { mutableStateOf("") }
    var nombre_del_usuario by remember { mutableStateOf("") }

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
            text = "Has tenido ${juego.numero_de_intentos.value} intentos",
            modifier = modificador.background(Color.Yellow)
        )
        FormularioTextoConBoton(
            etiqueta = "Realizar intento",
            texto = intento_del_usuario,
            al_cambiar_el_texto = { texto ->
                intento_del_usuario = texto

            },
            al_pulsar_boton = { ->
                leyenda_advertencia = juego.realizar_intento(intento_del_usuario)


            },
            modificador =  Modifier
                .padding(15.dp)
                .background(Color.Gray)
        )

        Text(leyenda_advertencia)

        FormularioTextoConBoton(
            etiqueta = "subir puntuacion",
            texto = nombre_del_usuario,
            al_cambiar_el_texto = { texto ->
                if(!(texto.length > 5)){
                    nombre_del_usuario = texto
                }
            },
            al_pulsar_boton = {
                fuente_jugadores.agregar_jugador_a_lista(nombre_del_usuario, juego.numero_de_intentos.value)
                juego.reiniciar_juego()
            }
        )

        Column(modifier = Modifier.fillMaxSize()){
            RenglonUsuario(
                columna_1 = "Nombre de usuario",
                columna_2 = "Puntuacion"
            )
            for(jugador in fuente_jugadores.lista_jugadores.value){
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