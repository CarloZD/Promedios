package com.example.promedio_final

import android.R
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.promedio_final.ui.theme.Promedio_finalTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Promedio_final()
        }
    }
}
@Composable
fun Promedio_final(){

    var Teonota1 by rememberSaveable { mutableStateOf("") }
    var Teonota2 by rememberSaveable { mutableStateOf("") }
    var Teonota3 by rememberSaveable { mutableStateOf("") }
    var Teonota4 by rememberSaveable { mutableStateOf("") }

    var Labnota1 by rememberSaveable { mutableStateOf("") }
    var Labnota2 by rememberSaveable { mutableStateOf("") }
    var Labnota3 by rememberSaveable { mutableStateOf("") }
    var Labnota4 by rememberSaveable { mutableStateOf("") }
    var Labnota5 by rememberSaveable { mutableStateOf("") }
    var Labnota6 by rememberSaveable { mutableStateOf("") }
    var Labnota7 by rememberSaveable { mutableStateOf("") }
    var Labnota8 by rememberSaveable { mutableStateOf("") }

    // Variables de resultado
    var promedioTeo by remember { mutableStateOf("0.0") }
    var promedioLab by remember { mutableStateOf("0.0") }
    var promedioFinal by remember { mutableStateOf("0.0") }
    var mensaje by rememberSaveable { mutableStateOf("") }


    Column (
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally

    ){
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(80.dp)
                .background(Color.Cyan),
            contentAlignment =Alignment.Center

        ){
            Text(
                text = "Registro de Notas",
                color = (Color.Black),
                fontSize = (30.sp),
                fontWeight = FontWeight.Bold
            )
        }
        Spacer(modifier = Modifier.height(20.dp))

        //NOTAS AULA
        Text(
            text = "Notas de Aula:",
            fontSize = (20.sp),
            fontWeight = FontWeight.Bold,
            modifier = Modifier.fillMaxWidth(),
            textAlign = TextAlign.Start
        )
        Spacer(modifier = Modifier.height(20.dp))

        Row (
            horizontalArrangement =Arrangement.spacedBy(12.dp),
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 8.dp)
        ){
            OutlinedTextField(
                value = Teonota1,
                onValueChange = { Teonota1 = it },
                placeholder = { Text("Nota 1") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.weight(1f)
            )
            OutlinedTextField(
                value = Teonota2,
                onValueChange = { Teonota2 = it },
                placeholder = { Text("Nota 2") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.weight(1f)

            )

        }
        Row (
            horizontalArrangement =Arrangement.spacedBy(12.dp),
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 8.dp)
        ){
            OutlinedTextField(
                value = Teonota3,
                onValueChange = { Teonota3 = it },
                placeholder = { Text("Nota 3") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.weight(1f)
            )
            OutlinedTextField(
                value = Teonota4,
                onValueChange = { Teonota4 = it },
                placeholder = { Text("Nota 4") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.weight(1f)

            )

        }
        Spacer(modifier = Modifier.height(20.dp))
        //NOTAS LAB
        Text(
            text = "Notas de Laboratorio:",
            fontSize = (20.sp),
            fontWeight = FontWeight.Bold,
            modifier = Modifier.fillMaxWidth(),
            textAlign = TextAlign.Start
        )
        Spacer(modifier = Modifier.height(20.dp))

        Row (
            horizontalArrangement =Arrangement.spacedBy(12.dp),
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 8.dp)
        ){
            OutlinedTextField(
                value = Labnota1,
                onValueChange = { Labnota1 = it },
                placeholder = { Text("Nota 1") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.weight(1f)
            )
            OutlinedTextField(
                value = Labnota2,
                onValueChange = { Labnota2 = it },
                placeholder = { Text("Nota 2") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.weight(1f)

            )

        }
        Row (
            horizontalArrangement =Arrangement.spacedBy(12.dp),
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 8.dp)
        ){
            OutlinedTextField(
                value = Labnota3,
                onValueChange = { Labnota3 = it },
                placeholder = { Text("Nota 3") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.weight(1f)
            )
            OutlinedTextField(
                value = Labnota4,
                onValueChange = { Labnota4 = it },
                placeholder = { Text("Nota 4") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.weight(1f)

            )

        }
        Row (
            horizontalArrangement =Arrangement.spacedBy(12.dp),
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 8.dp)
        ){
            OutlinedTextField(
                value = Labnota5,
                onValueChange = { Labnota5 = it },
                placeholder = { Text("Nota 5") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.weight(1f)
            )
            OutlinedTextField(
                value = Labnota6,
                onValueChange = { Labnota6 = it },
                placeholder = { Text("Nota 6") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.weight(1f)

            )

        }
        Row (
            horizontalArrangement =Arrangement.spacedBy(12.dp),
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 8.dp)
        ){
            OutlinedTextField(
                value = Labnota7,
                onValueChange = { Labnota7 = it },
                placeholder = { Text("Nota 7") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.weight(1f)
            )
            OutlinedTextField(
                value = Labnota8,
                onValueChange = { Labnota8 = it },
                placeholder = { Text("Nota 8") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.weight(1f)

            )

        }
        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = {
                // Teoría
                val notasTeo = listOf(
                    Teonota1.toDoubleOrNull() ?: 0.0,
                    Teonota2.toDoubleOrNull() ?: 0.0,
                    Teonota3.toDoubleOrNull() ?: 0.0,
                    Teonota4.toDoubleOrNull() ?: 0.0
                )
                val totalTeo = (notasTeo.sum() - notasTeo.minOrNull()!!) / 3

                // Laboratorio
                val notasLab = listOf(
                    Labnota1.toDoubleOrNull() ?: 0.0,
                    Labnota2.toDoubleOrNull() ?: 0.0,
                    Labnota3.toDoubleOrNull() ?: 0.0,
                    Labnota4.toDoubleOrNull() ?: 0.0,
                    Labnota5.toDoubleOrNull() ?: 0.0,
                    Labnota6.toDoubleOrNull() ?: 0.0,
                    Labnota7.toDoubleOrNull() ?: 0.0,
                    Labnota8.toDoubleOrNull() ?: 0.0
                )
                val totalLab = notasLab.average()

                promedioTeo = String.format("%.2f", totalTeo)
                promedioLab = String.format("%.2f", totalLab)
                promedioFinal = String.format("%.2f", (totalTeo * 0.3 + totalLab * 0.7))

                val notaF = (totalTeo*0.30)+(totalLab*0.70)

                mensaje = if (notaF >= 12.5) "APROBADO" else "DESAPROBADO"

            }
        ) {
            Text("Calcular Promedios")
        }

        Spacer(modifier = Modifier.height(20.dp))

        //Resultados
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp),
            shape = RoundedCornerShape(8.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color.Cyan
            )
        ) {
            Column(modifier = Modifier.padding(12.dp)) {
                Text(text = "RESULTADOS", fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(8.dp))
                Text("Nota de Aula: $promedioTeo")
                Text("Nota de Laboratorio: $promedioLab")
                Text("Nota Final: $promedioFinal")
                Text("Resiltado: $mensaje")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    Promedio_final()
}