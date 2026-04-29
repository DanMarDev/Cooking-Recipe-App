package com.thekotlincompany.recipe.ui.screens

import android.app.Application
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.thekotlincompany.recipe.ui.viewmodel.RecipeDetailViewModel
import com.thekotlincompany.recipe.ui.viewmodel.RecipeViewModelFactory


// Shows a detail screen for recipes with ingredients and steps
@Composable
fun RecipeDetailScreen(
    recipeId: Int,
    onBackClick: () -> Unit = {}
) {
    val application = LocalContext.current.applicationContext as Application
    val viewModel: RecipeDetailViewModel = viewModel(
        factory = RecipeViewModelFactory(application)
    )

    val recipeDetails by viewModel
        .getRecipeWithDetails(recipeId)
        .collectAsState(initial = null)

    val details = recipeDetails

    if (details == null) {
        Text("Loading...")
        return
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(details.recipe.name, style = MaterialTheme.typography.headlineMedium)
        Text(details.recipe.description)

        Spacer(modifier = Modifier.height(12.dp))

        Button(
            onClick = { viewModel.toggleFavorite(details.recipe.recipeId) }
        ) {
            Text(if (details.recipe.isFavorite) "Remove Favorite" else "Add Favorite")
        }

        Spacer(modifier = Modifier.height(24.dp))

        Text("Ingredients", style = MaterialTheme.typography.titleLarge)

        details.ingredients.forEach { ingredient ->
            Text("${ingredient.quantity} ${ingredient.unit} ${ingredient.name}")
        }

        Spacer(modifier = Modifier.height(24.dp))

        Text("Steps", style = MaterialTheme.typography.titleLarge)

        details.steps.sortedBy { it.stepNumber }.forEach { step ->
            Text("${step.stepNumber}. ${step.description}")
        }

        Spacer(modifier = Modifier.height(24.dp))

        OutlinedButton(onClick = onBackClick) {
            Text("Back")
        }
    }
}