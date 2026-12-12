package com.adrian.fitnessapp.screens

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableDoubleStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.adrian.fitnessapp.data.PesRegistre
import com.adrian.fitnessapp.data.UserProfile
import com.adrian.fitnessapp.utils.CalculadoraIMC
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun WeightTrackingScreen(
    pesInicial: Double,
    pesObjectiu: Double,
    alcadaCm: Int,
    onTornar: () -> Unit = {}
) {
    var pesActual by remember { mutableDoubleStateOf(pesInicial) }
    var pesNou by remember { mutableStateOf("") }

    val historialPesos = remember {
        mutableStateListOf(PesRegistre(pesInicial))
    }

    val imc = CalculadoraIMC.calcularIMC(pesActual, alcadaCm)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "Seguiment del pes",
            style = MaterialTheme.typography.headlineMedium
        )
        OutlinedButton(
            onClick = onTornar,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Tornar al perfil")
        }

        // Informació principal
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Card(modifier = Modifier.weight(1f)) {
                Column(modifier = Modifier.padding(12.dp)) {
                    Text("Pes actual")
                    Text(
                        text = "%.1f kg".format(pesActual),
                        style = MaterialTheme.typography.titleLarge
                    )
                }
            }

            Card(modifier = Modifier.weight(1f)) {
                Column(modifier = Modifier.padding(12.dp)) {
                    Text("Pes objectiu")
                    Text(
                        text = "%.1f kg".format(pesObjectiu),
                        style = MaterialTheme.typography.titleLarge
                    )
                }
            }

            Card(modifier = Modifier.weight(1f)) {
                Column(modifier = Modifier.padding(12.dp)) {
                    Text("IMC")
                    Text(
                        text = "$imc ",
                        style = MaterialTheme.typography.titleLarge
                    )
                }
            }
        }

        // Registrar un nou pes
        Text(
            text = "Registrar un nou pes",
            style = MaterialTheme.typography.titleMedium
        )

        OutlinedTextField(
            value = pesNou,
            onValueChange = { pesNou = it },
            label = { Text("Nou pes (kg)") },
            modifier = Modifier.fillMaxWidth(),
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Decimal
            ),
            singleLine = true
        )

        Button(
            onClick = {
                val pesConvertit = pesNou
                    .replace(",", ".")
                    .toDoubleOrNull()

                if (pesConvertit != null && pesConvertit > 0) {
                    pesActual = pesConvertit
                    historialPesos.add(PesRegistre(pesConvertit))
                    pesNou = ""
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Guardar pes")
        }

        // Historial
        Text(
            text = "Últims registres",
            style = MaterialTheme.typography.titleMedium
        )
        Text(
            text = "Evolució del pes",
            style = MaterialTheme.typography.titleMedium
        )

        GraficaPes(
            historialPesos = historialPesos,
            pesObjectiu = pesObjectiu
        )

        historialPesos.reversed().forEach { registre ->
            Card(
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(mostrarData(registre.data))
                    Text("%.1f kg".format(registre.pes))
                }
            }
        }
    }
}

@Composable
fun WeightTrackingScreen(
    perfil: UserProfile,
    onTornar: () -> Unit
) {
    WeightTrackingScreen(
        pesInicial = perfil.pes,
        pesObjectiu = perfil.objectiuPes,
        alcadaCm = perfil.alcada,
        onTornar = onTornar
    )
}

private fun mostrarData(data: Long): String {
    val format = SimpleDateFormat(
        "dd/MM/yyyy",
        Locale.getDefault()
    )
    return format.format(Date(data))
}

@Composable
private fun GraficaPes(
    historialPesos: List<PesRegistre>,
    pesObjectiu: Double
) {
    val registres = historialPesos.sortedBy { it.data }
    val valors = registres.map { it.pes } + pesObjectiu

    val minim = (valors.minOrNull() ?: 0.0) - 2
    val maxim = (valors.maxOrNull() ?: 100.0) + 2

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(240.dp)
    ) {
        Canvas(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {
            val marge = 20f
            val amplada = size.width - marge * 2
            val alcada = size.height - marge * 2

            fun posicioY(pes: Double): Float {
                return size.height - marge -
                        (((pes - minim) / (maxim - minim)) * alcada).toFloat()
            }

            val yObjectiu = posicioY(pesObjectiu)

            drawLine(
                color = Color(0xFFFF9800),
                start = Offset(marge, yObjectiu),
                end = Offset(size.width - marge, yObjectiu),
                strokeWidth = 3f,
                pathEffect = PathEffect.dashPathEffect(
                    floatArrayOf(10f, 8f)
                )
            )

            if (registres.isNotEmpty()) {
                val linia = Path()

                registres.forEachIndexed { index, registre ->
                    val x = if (registres.size == 1) {
                        size.width / 2
                    } else {
                        marge + index * amplada / (registres.size - 1)
                    }

                    val y = posicioY(registre.pes)

                    if (index == 0) {
                        linia.moveTo(x, y)
                    } else {
                        linia.lineTo(x, y)
                    }
                }

                drawPath(
                    path = linia,
                    color = Color(0xFF16845D),
                    style = Stroke(width = 4f)
                )

                registres.forEachIndexed { index, registre ->
                    val x = if (registres.size == 1) {
                        size.width / 2
                    } else {
                        marge + index * amplada / (registres.size - 1)
                    }

                    drawCircle(
                        color = Color(0xFF16845D),
                        radius = 6f,
                        center = Offset(
                            x,
                            posicioY(registre.pes)
                        )
                    )
                }
            }
        }
    }

    Text(
        text = "Línia taronja: pes objectiu (${pesObjectiu} kg)",
        style = MaterialTheme.typography.bodySmall
    )
}
