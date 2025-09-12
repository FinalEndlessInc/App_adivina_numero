package mx.uacj.demo.controlador

import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.lifecycle.ViewModel
import mx.uacj.demo.modelos.Jugador

class viewModelJuegoAdivinaNumero(

): ViewModel(){
    private val _lista_jugadores: MutableState<MutableList<Jugador>> = mutableStateOf(mutableListOf<Jugador>(
        Jugador("Matias", 15),
        Jugador("Lucas", 95),
        Jugador("Brallan", 99),
        Jugador("Brallan", 32)
    ))

    val lista_jugadores: MutableState<MutableList<Jugador>> = _lista_jugadores

    fun agregar_jugador_a_lista(nombre: String, puntuacion: Int){
        val jugador_nuevo = Jugador(nombre, puntuacion)

        _lista_jugadores.value.add(jugador_nuevo)
    }
}