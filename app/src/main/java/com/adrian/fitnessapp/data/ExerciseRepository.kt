package com.adrian.fitnessapp.data

import com.adrian.fitnessapp.model.Exercise
import kotlinx.coroutines.delay

class ExerciseRepository {

    private val baseExercises = listOf(
        Exercise(
            id = "1",
            nom = "Press de banca",
            grupMuscular = "Pit",
            nivell = "Intermedi",
            descripcio = "Exercici compost per al desenvolupament del pectoral i triceps.",
            imageUrl = "https://images.unsplash.com/photo-1517838277536-f5f99be501cd?w=400"
        ),
        Exercise(
            id = "2",
            nom = "Sentadetes amb barra",
            grupMuscular = "Cames",
            nivell = "Avançat",
            descripcio = "Exercici fonamental per a quàdriceps, glutis i zona core.",
            imageUrl = "https://images.unsplash.com/photo-1574680096145-d05b474e2155?w=400"
        ),
        Exercise(
            id = "3",
            nom = "Dominades",
            grupMuscular = "Esquena",
            nivell = "Intermedi",
            descripcio = "Exercici de pes corporal per enfortir el dorsal ample.",
            imageUrl = "https://images.unsplash.com/photo-1598971639058-fab3c3109a00?w=400"
        ),
        Exercise(
            id = "4",
            nom = "Pes mort",
            grupMuscular = "Esquena / Cames",
            nivell = "Avançat",
            descripcio = "Exercici multiarticular per a la cadena posterior.",
            imageUrl = "https://invalid-domain-test.com/error_image.jpg"
        ),
        Exercise(
            id = "5",
            nom = "Flexions de braços",
            grupMuscular = "Pit / Triceps",
            nivell = "Principiant",
            descripcio = "Exercici clàssic de pes corporal per a la part superior.",
            imageUrl = null
        ),
        Exercise(
            id = "6",
            nom = "Press militar amb mancuernes",
            grupMuscular = "Upatlles",
            nivell = "Intermedi",
            descripcio = "Desenvolupament de la musculatura de les umerals i deltoides.",
            imageUrl = "https://images.unsplash.com/photo-1581009146145-b5ef050c2e1e?w=400"
        ),
        Exercise(
            id = "7",
            nom = "Curl de bíceps amb barra",
            grupMuscular = "Braços",
            nivell = "Principiant",
            descripcio = "Aïllament del bíceps braquial.",
            imageUrl = "https://images.unsplash.com/photo-1583454110551-21f2fa2afe61?w=400"
        ),
        Exercise(
            id = "8",
            nom = "Zancades amb mancuernes",
            grupMuscular = "Cames",
            nivell = "Principiant",
            descripcio = "Treball unipolar de quàdriceps i gluti.",
            imageUrl = "https://invalid-image-url.org/notfound.png"
        ),
        Exercise(
            id = "9",
            nom = "Plancha abdominal",
            grupMuscular = "Core",
            nivell = "Principiant",
            descripcio = "Exercici isomètric per a la zona central.",
            imageUrl = null
        ),
        Exercise(
            id = "10",
            nom = "Fons a paral·leles",
            grupMuscular = "Triceps / Pit",
            nivell = "Intermedi",
            descripcio = "Exercici d'alta intensitat per a triceps i pectoral inferior.",
            imageUrl = "https://images.unsplash.com/photo-1534438327276-14e5300c3a48?w=400"
        )
    )

    suspend fun fetchExercises(page: Int, pageSize: Int = 10): List<Exercise> {
        delay(1000)
        val startIndex = (page - 1) * pageSize
        return (0 until pageSize).map { offset ->
            val index = (startIndex + offset) % baseExercises.size
            val base = baseExercises[index]
            base.copy(
                id = "${page}_${offset}_${base.id}",
                nom = if (page == 1) base.nom else "${base.nom} (Item ${startIndex + offset + 1})"
            )
        }
    }
}
