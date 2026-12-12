package com.adrian.fitnessapp.ui.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.adrian.fitnessapp.data.ExerciseRepository
import com.adrian.fitnessapp.model.Exercise
import com.adrian.fitnessapp.ui.components.ExerciseItem
import com.adrian.fitnessapp.ui.theme.FitnessAPPTheme

@Composable
fun ExerciseListScreen(
    modifier: Modifier = Modifier,
    repository: ExerciseRepository = remember { ExerciseRepository() }
) {
    var exercises by remember { mutableStateOf<List<Exercise>>(emptyList()) }
    var page by remember { mutableIntStateOf(1) }
    var isLoading by remember { mutableStateOf(false) }

    val listState = rememberLazyListState()

    // Detecció de desplaçament infinit quan s'arriba al final del llistat
    val shouldLoadMore = remember {
        derivedStateOf {
            val layoutInfo = listState.layoutInfo
            val totalItemsNumber = layoutInfo.totalItemsCount
            val lastVisibleItemIndex = layoutInfo.visibleItemsInfo.lastOrNull()?.index ?: 0
            totalItemsNumber > 0 && exercises.isNotEmpty() && lastVisibleItemIndex >= totalItemsNumber - 2
        }
    }

    // Carregar la pàgina quan 'page' canvia
    LaunchedEffect(page) {
        if (isLoading) return@LaunchedEffect
        isLoading = true
        try {
            val newExercises = repository.fetchExercises(page = page, pageSize = 10)
            exercises = exercises + newExercises
        } catch (e: Exception) {
            e.printStackTrace()
        } finally {
            isLoading = false
        }
    }

    // Quan s'arriba al final de la llista, incrementem 'page'
    LaunchedEffect(shouldLoadMore.value) {
        if (shouldLoadMore.value && !isLoading) {
            page++
        }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xFFF7F6FA))
            .padding(horizontal = 16.dp)
    ) {
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = "Llistat d'Exercicis",
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold,
            color = Color.DarkGray
        )
        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn(
            state = listState,
            verticalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.fillMaxSize()
        ) {
            items(
                items = exercises,
                key = { exercise -> exercise.id }
            ) { exercise ->
                ExerciseItem(exercise = exercise)
            }

            if (isLoading) {
                item {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 16.dp),
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        CircularProgressIndicator(
                            modifier = Modifier.size(24.dp),
                            color = Color(0xFF7655D9),
                            strokeWidth = 2.dp
                        )
                        Spacer(modifier = Modifier.size(12.dp))
                        Text(
                            text = "Carregant exercicis...",
                            fontSize = 14.sp,
                            color = Color.Gray
                        )
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ExerciseListScreenPreview() {
    FitnessAPPTheme {
        ExerciseListScreen()
    }
}
