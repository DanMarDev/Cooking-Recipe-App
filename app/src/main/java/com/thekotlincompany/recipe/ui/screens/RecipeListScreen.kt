package com.thekotlincompany.recipe.ui.screens

import android.app.Application
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.thekotlincompany.recipe.ui.viewmodel.RecipeListViewModel
import com.thekotlincompany.recipe.ui.viewmodel.RecipeViewModelFactory


// Main Screen
@Composable
fun RecipeListScreen(
    onRecipeClick: (Int) -> Unit = {},
    onCreateClick: () -> Unit = {},
    onFavoritesClick: () -> Unit = {}
) {
    val application = LocalContext.current.applicationContext as Application
    val viewModel: RecipeListViewModel = viewModel(
        factory = RecipeViewModelFactory(application)
    )

    val recipes by viewModel.allRecipes.collectAsState(initial = emptyList())

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text("Recipes", style = MaterialTheme.typography.headlineMedium)

        Spacer(modifier = Modifier.height(12.dp))

        Row {
            Button(onClick = onCreateClick) {
                Text("Add Recipe")
            }

            Spacer(modifier = Modifier.width(8.dp))

            OutlinedButton(onClick = onFavoritesClick) {
                Text("Favorites")
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn {
            items(recipes) { recipe ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 8.dp)
                        .clickable { onRecipeClick(recipe.recipeId) }
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(12.dp),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column {
                            Text(recipe.name, style = MaterialTheme.typography.titleMedium)
                            Text(recipe.description)
                        }

                        TextButton(
                            onClick = { viewModel.toggleFavorite(recipe.recipeId) }
                        ) {
                            Text(if (recipe.isFavorite) "★" else "☆")
                        }
                    }
                }
            }
        }
    }
}