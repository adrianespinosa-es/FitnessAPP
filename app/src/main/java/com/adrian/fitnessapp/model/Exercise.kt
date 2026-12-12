package com.adrian.fitnessapp.model

data class Exercise(
    val id: String,
    val nom: String,
    val grupMuscular: String,
    val nivell: String,
    val descripcio: String,
    val imageUrl: String? = null
)
