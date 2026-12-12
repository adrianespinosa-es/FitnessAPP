package com.adrian.fitnessapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.FitnessCenter
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import com.adrian.fitnessapp.data.UserProfile
import com.adrian.fitnessapp.screens.EditProfileScreen
import com.adrian.fitnessapp.screens.ProfileScreen
import com.adrian.fitnessapp.ui.screen.ExerciseListScreen
import com.adrian.fitnessapp.ui.theme.FitnessAPPTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            FitnessAPPTheme {
                FitnessApp()
            }
        }
    }
}

@Composable
fun FitnessApp() {
    var userProfile by remember { mutableStateOf(UserProfile()) }
    var isEditingProfile by remember { mutableStateOf(false) }
    var selectedTab by remember { mutableIntStateOf(0) }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        bottomBar = {
            if (!isEditingProfile) {
                NavigationBar(
                    containerColor = Color.White
                ) {
                    NavigationBarItem(
                        selected = selectedTab == 0,
                        onClick = { selectedTab = 0 },
                        icon = { Icon(Icons.Default.Person, contentDescription = "Perfil") },
                        label = { Text("Perfil") },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = Color(0xFF7655D9),
                            selectedTextColor = Color(0xFF7655D9),
                            indicatorColor = Color(0xFFF7F6FA)
                        )
                    )
                    NavigationBarItem(
                        selected = selectedTab == 1,
                        onClick = { selectedTab = 1 },
                        icon = { Icon(Icons.Default.FitnessCenter, contentDescription = "Exercicis") },
                        label = { Text("Exercicis") },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = Color(0xFF7655D9),
                            selectedTextColor = Color(0xFF7655D9),
                            indicatorColor = Color(0xFFF7F6FA)
                        )
                    )
                }
            }
        }
    ) { innerPadding ->
        if (isEditingProfile) {
            EditProfileScreen(
                perfil = userProfile,
                onGuardar = { updatedProfile ->
                    userProfile = updatedProfile
                    isEditingProfile = false
                },
                onCancelar = {
                    isEditingProfile = false
                }
            )
        } else {
            when (selectedTab) {
                0 -> ProfileScreen(
                    perfil = userProfile,
                    onEditarClick = {
                        isEditingProfile = true
                    },
                    onSeguimentPesClick = { }
                )
                1 -> ExerciseListScreen(
                    modifier = Modifier.padding(innerPadding)
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun FitnessAppPreview() {
    FitnessAPPTheme {
        FitnessApp()
    }
}
