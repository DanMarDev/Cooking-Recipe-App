package com.thekotlincompany.recipe.ui.screens.create

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.thekotlincompany.recipe.ui.viewmodel.RecipeEntryViewModel


// Recipe create step one screen: name and description
@Composable
fun CreateRecipeInfoScreen(
    viewModel: RecipeEntryViewModel,
    onNextClick: () -> Unit = {}
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text("Create Recipe", style = MaterialTheme.typography.headlineMedium)

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = viewModel.recipeName.value,
            onValueChange = viewModel::updateRecipeName,
            label = { Text("Recipe Name") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = viewModel.recipeDescription.value,
            onValueChange = viewModel::updateRecipeDescription,
            label = { Text("Description") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(24.dp))

        Button(onClick = onNextClick) {
            Text("Next: Ingredients")
        }
    }
}