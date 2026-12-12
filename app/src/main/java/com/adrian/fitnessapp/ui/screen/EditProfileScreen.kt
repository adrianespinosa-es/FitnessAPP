
package com.adrian.fitnessapp.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.adrian.fitnessapp.data.UserProfile
import com.adrian.fitnessapp.ui.components.DropdownTextField
import com.adrian.fitnessapp.ui.components.OutlinedDatePickerField
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.TimeZone

@Composable
fun EditProfileScreen(
    perfil: UserProfile,
    onGuardar: (UserProfile) -> Unit,
    onCancelar: () -> Unit
) {

    var nom by remember { mutableStateOf(perfil.nom) }
    var email by remember { mutableStateOf(perfil.email) }
    var edat by remember { mutableStateOf(perfil.edat.toString()) }

    var dataNaixementMillis by remember {
        mutableStateOf(convertirDataAMillis(perfil.dataNaixement))
    }

    var genere by remember { mutableStateOf(perfil.genere) }
    var alcada by remember { mutableStateOf(perfil.alcada.toString()) }
    var pes by remember { mutableStateOf(perfil.pes.toString()) }
    var objectiuPes by remember { mutableStateOf(perfil.objectiuPes.toString()) }

    var objectiuPrincipal by remember {
        mutableStateOf(perfil.objectiuPrincipal)
    }

    var nivellActivitat by remember {
        mutableStateOf(perfil.nivellActivitat)
    }

    var descripcioActivitat by remember {
        mutableStateOf(perfil.descripcioActivitat)
    }

    var preferenciesAlimentaries by remember {
        mutableStateOf(perfil.preferenciesAlimentaries)
    }

    var horesDeSon by remember {
        mutableStateOf(perfil.horesDeSon)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {

        Text(
            text = "Editar perfil",
            style = MaterialTheme.typography.headlineMedium
        )

        Text(
            text = "Dades personals",
            style = MaterialTheme.typography.titleMedium
        )

        OutlinedTextField(
            value = nom,
            onValueChange = { nom = it },
            label = { Text("Nom") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            label = { Text("Correu electrònic") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = edat,
            onValueChange = { edat = it },
            label = { Text("Edat") },
            modifier = Modifier.fillMaxWidth()
        )

        // Selector de data de naixement
        OutlinedDatePickerField(
            label = "Data de naixement",
            selectedDateMillis = dataNaixementMillis,
            onDateSelected = {
                dataNaixementMillis = it
            },
            modifier = Modifier.fillMaxWidth()
        )

        DropdownTextField(
            label = "Gènere",
            opcions = listOf("Dona", "Home", "Altres"),
            valorSeleccionat = genere,
            onValorSeleccionat = { genere = it },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = alcada,
            onValueChange = { alcada = it },
            label = { Text("Alçada (cm)") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = pes,
            onValueChange = { pes = it },
            label = { Text("Pes actual (kg)") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = objectiuPes,
            onValueChange = { objectiuPes = it },
            label = { Text("Pes objectiu (kg)") },
            modifier = Modifier.fillMaxWidth()
        )

        HorizontalDivider()

        Text(
            text = "Objectius",
            style = MaterialTheme.typography.titleMedium
        )

        DropdownTextField(
            label = "Objectiu principal",
            opcions = listOf(
                "Perdre pes",
                "Guanyar massa muscular",
                "Manteniment"
            ),
            valorSeleccionat = objectiuPrincipal,
            onValorSeleccionat = { objectiuPrincipal = it },
            modifier = Modifier.fillMaxWidth()
        )

        HorizontalDivider()

        Text(
            text = "Estil de vida",
            style = MaterialTheme.typography.titleMedium
        )

        DropdownTextField(
            label = "Nivell d'activitat",
            opcions = listOf("Baix", "Moderat", "Alt"),
            valorSeleccionat = nivellActivitat,
            onValorSeleccionat = { nivellActivitat = it },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = descripcioActivitat,
            onValueChange = { descripcioActivitat = it },
            label = { Text("Descripció de l'activitat") },
            modifier = Modifier.fillMaxWidth()
        )

        DropdownTextField(
            label = "Preferències alimentàries",
            opcions = listOf(
                "Omnívor/a",
                "Vegetarià/ana",
                "Vegà/ana"
            ),
            valorSeleccionat = preferenciesAlimentaries,
            onValorSeleccionat = {
                preferenciesAlimentaries = it
            },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = horesDeSon,
            onValueChange = { horesDeSon = it },
            label = { Text("Hores de son") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        Button(
            onClick = {
                val perfilActualitzat = perfil.copy(
                    nom = nom,
                    email = email,
                    edat = edat.toIntOrNull() ?: perfil.edat,
                    dataNaixement = dataNaixementMillis?.let {
                        convertirMillisAData(it)
                    } ?: perfil.dataNaixement,
                    genere = genere,
                    alcada = alcada.toIntOrNull() ?: perfil.alcada,
                    pes = pes.toDoubleOrNull() ?: perfil.pes,
                    objectiuPes = objectiuPes.toDoubleOrNull()
                        ?: perfil.objectiuPes,
                    objectiuPrincipal = objectiuPrincipal,
                    nivellActivitat = nivellActivitat,
                    descripcioActivitat = descripcioActivitat,
                    preferenciesAlimentaries = preferenciesAlimentaries,
                    horesDeSon = horesDeSon
                )

                onGuardar(perfilActualitzat)
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Guardar")
        }

        OutlinedButton(
            onClick = onCancelar,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Cancel·lar")
        }
    }
}

// Convertir una data de text a mil·lisegons
private fun convertirDataAMillis(data: String): Long? {
    return try {
        val format = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
        format.timeZone = TimeZone.getTimeZone("UTC")
        format.isLenient = false
        format.parse(data)?.time
    } catch (e: Exception) {
        null
    }
}

// Convertir mil·lisegons a una data de text
private fun convertirMillisAData(millis: Long): String {
    val format = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
    format.timeZone = TimeZone.getTimeZone("UTC")
    return format.format(Date(millis))
}
