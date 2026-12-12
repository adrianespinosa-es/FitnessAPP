
package com.adrian.fitnessapp.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.adrian.fitnessapp.data.UserProfile

@Composable
fun ProfileScreen(
    perfil: UserProfile,
    onEditarClick: () -> Unit,
    onSeguimentPesClick: () -> Unit
) {

    val morado = Color(0xFF7655D9)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF7F6FA))
            .verticalScroll(rememberScrollState())
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            text = "El meu perfil",
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold,
            color = Color.DarkGray
        )

        Spacer(modifier = Modifier.height(24.dp))

        Box(
            modifier = Modifier
                .size(110.dp)
                .clip(CircleShape)
                .background(morado),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "👩",
                fontSize = 55.sp
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = perfil.nom,
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold
        )

        Text(
            text = perfil.email,
            fontSize = 14.sp,
            color = Color.Gray
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Dades personals
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color.White
            )
        ) {
            Column(
                modifier = Modifier.padding(18.dp)
            ) {

                Text(
                    text = "Dades personals",
                    fontSize = 19.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(16.dp))

                FilaDato("Edat", "${perfil.edat} anys")
                FilaDato("Data de naixement", perfil.dataNaixement)
                FilaDato("Gènere", perfil.genere)
                FilaDato("Alçada", "${perfil.alcada} cm")
                FilaDato("Pes actual", "${perfil.pes} kg")
                FilaDato("Pes objectiu", "${perfil.objectiuPes} kg")
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Objectius
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color.White
            )
        ) {
            Column(
                modifier = Modifier.padding(18.dp)
            ) {

                Text(
                    text = "Els meus objectius",
                    fontSize = 19.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    text = "Objectiu principal",
                    fontWeight = FontWeight.Bold,
                    color = morado
                )

                Text(text = perfil.objectiuPrincipal)

                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    text = "Objectius secundaris",
                    fontWeight = FontWeight.Bold,
                    color = morado
                )

                perfil.objectiusSecundaris.forEach { objectiu ->
                    Text(text = "• $objectiu")
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Activitat i preferències
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color.White
            )
        ) {
            Column(
                modifier = Modifier.padding(18.dp)
            ) {

                Text(
                    text = "Estil de vida",
                    fontSize = 19.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(12.dp))

                FilaDato(
                    "Nivell d'activitat",
                    perfil.nivellActivitat
                )

                Text(
                    text = perfil.descripcioActivitat,
                    color = Color.Gray,
                    fontSize = 13.sp
                )

                Spacer(modifier = Modifier.height(12.dp))

                FilaDato(
                    "Alimentació",
                    perfil.preferenciesAlimentaries
                )

                FilaDato(
                    "Hores de son",
                    perfil.horesDeSon
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Botó editar perfil
        Button(
            onClick = onEditarClick,
            modifier = Modifier
                .fillMaxWidth()
                .height(55.dp),
            shape = RoundedCornerShape(14.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = morado
            )
        ) {
            Text(
                text = "Editar perfil",
                fontSize = 16.sp
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Botó seguiment del pes
        OutlinedButton(
            onClick = onSeguimentPesClick,
            modifier = Modifier
                .fillMaxWidth()
                .height(55.dp),
            shape = RoundedCornerShape(14.dp)
        ) {
            Text(
                text = "Seguiment del pes",
                fontSize = 16.sp
            )
        }

        Spacer(modifier = Modifier.height(20.dp))
    }
}

// Component reutilitzable per mostrar dades
@Composable
fun FilaDato(
    titulo: String,
    valor: String
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 7.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = titulo,
            color = Color.Gray,
            fontSize = 14.sp
        )

        Text(
            text = valor,
            fontWeight = FontWeight.Medium,
            fontSize = 14.sp
        )
    }
}
