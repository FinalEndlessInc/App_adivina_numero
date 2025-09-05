package mx.uacj.demo

import android.os.Bundle
import android.util.Log
import android.view.ViewDebug.IntToString
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.tooling.preview.Preview
import mx.uacj.demo.ui.theme.AplicacionTheme
import kotlin.random.Random

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {

        }
    }
}

@Composable
fun Greeting(modifier: Modifier = Modifier) {

    var texto_introducido_por_el_usuario by remember { mutableStateOf(TextFieldValue("")) }
    var numero_de_intentos by remember { mutableStateOf(0) }

    //Elementos del juego
    var numero_aleatorio by remember { mutableStateOf(Random.nextInt(100)) }

    Column(modifier = modifier
                        .background(Color.Red)
                        .fillMaxWidth()
    ) {
        Text("Spoiler alert ${numero_aleatorio}")
        Text(
            text = "Place holder para las reglas",
            modifier = modifier.background(Color.Cyan)
        )

        Text(
            text = "Has tenido 0 intentos",
            modifier = modifier.background(Color.Yellow)
        )

        TextField(
            value = texto_introducido_por_el_usuario,
            onValueChange = { texto_nuevo ->
                texto_introducido_por_el_usuario = texto_nuevo
            }
        )

        Button(onClick = {
            numero_de_intentos += 1
            val numero_convertido_intento: Int? = texto_introducido_por_el_usuario.toString().toIntOrNull()

            if(numero_convertido_intento != null){
                numero_de_intentos += 1
                if(numero_convertido_intento == numero_aleatorio){
                    Log.v("Juego", "El jugador ha ganado")
                }else if(numero_convertido_intento!! > numero_aleatorio){
                    Log.v("Juego", "El numero es mayor al pensado")
                }else{
                    Log.v("Juego", "El numero es menor al pensado")
                }
            }else{
                Log.v("JUEGO", "Numero no valido")
            }
        } ) {
            Text("Realizar intento ${numero_de_intentos + 1}")
        }

        Text("Has ganado o el numero es <> que el numero pensado por la compu")
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    AplicacionTheme {
        Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
            Greeting(
                modifier = Modifier.padding(innerPadding)
            )
        }
    }
}