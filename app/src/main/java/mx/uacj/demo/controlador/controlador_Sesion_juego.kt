package mx.uacj.demo.controlador

import androidx.compose.runtime.MutableState
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import kotlin.random.Random

class ControladorSesionJuego: ViewModel(){
    private var _numero_de_intentos: MutableState<Int> = mutableStateOf(0)
    private var _numero_secreto: MutableState<Int> = mutableStateOf(0)

    var nombre_del_jugador: MutableState<String> = mutableStateOf("")

    val numero_de_intentos: State<Int> = _numero_de_intentos

    fun reiniciar_juego(){
        _numero_secreto.value = Random.nextInt(100)
        _numero_de_intentos.value = 0

        nombre_del_jugador.value = ""
    }

    fun realizar_intento(intento: String): String{
        val numero_convertido_intento: Int? = intento.toIntOrNull()

        if(numero_convertido_intento != null){
            _numero_de_intentos.value += 1
            if(numero_convertido_intento == _numero_secreto.value){
                return  "El jugador ha ganado"
            }else if(numero_convertido_intento!! > _numero_secreto.value){
                return  "El numero es mayor al pensado"
            }else{
                return  "El numero es menor al pensado"
            }
        }else{
            return  "Numero no valido"
        }
    }


}