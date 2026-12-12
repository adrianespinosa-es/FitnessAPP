package com.adrian.fitnessapp.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.adrian.fitnessapp.R
import com.adrian.fitnessapp.model.Exercise

@Composable
fun ExerciseItem(
    exercise: Exercise,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Imatge amb Coil: carrega imatge o mostra la imatge de recurs per defecte en cas d'error/null
            Box(
                modifier = Modifier
                    .size(80.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(Color(0xFFECFDF5)),
                contentAlignment = Alignment.Center
            ) {
                AsyncImage(
                    model = exercise.imageUrl,
                    contentDescription = exercise.nom,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.matchParentSize(),
                    placeholder = painterResource(id = R.drawable.ic_exercise_placeholder),
                    error = painterResource(id = R.drawable.ic_exercise_placeholder),
                    fallback = painterResource(id = R.drawable.ic_exercise_placeholder)
                )
            }

            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(
                    text = exercise.nom,
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp,
                    color = Color(0xFF111827)
                )

                Text(
                    text = exercise.grupMuscular,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Medium,
                    color = Color(0xFF10B981)
                )

                Text(
                    text = exercise.descripcio,
                    fontSize = 12.sp,
                    color = Color(0xFF6B7280),
                    maxLines = 2
                )

                Spacer(modifier = Modifier.height(2.dp))

                // Badge de nivell
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(6.dp))
                        .background(
                            when (exercise.nivell) {
                                "Avançat" -> Color(0xFFFEF2F2)
                                "Intermedi" -> Color(0xFFFFF7ED)
                                else -> Color(0xFFECFDF5)
                            }
                        )
                        .padding(horizontal = 8.dp, vertical = 2.dp)
                ) {
                    Text(
                        text = exercise.nivell,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = when (exercise.nivell) {
                            "Avançat" -> Color(0xFFEF4444)
                            "Intermedi" -> Color(0xFFF97316)
                            else -> Color(0xFF10B981)
                        }
                    )
                }
            }
        }
    }
}
