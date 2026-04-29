package com.thekotlincompany.recipe.ui.screens.create

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.thekotlincompany.recipe.ui.viewmodel.RecipeEntryViewModel


// Recipe create step two: ingredients
@Composable
fun CreateIngredientsScreen(
    viewModel: RecipeEntryViewModel,
    onNextClick: () -> Unit = {},
    onBackClick: () -> Unit = {}
) {
    var name by remember { mutableStateOf("") }
    var quantity by remember { mutableStateOf("") }
    var unit by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text("Ingredients", style = MaterialTheme.typography.headlineMedium)

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = name,
            onValueChange = { name = it },
            label = { Text("Ingredient Name") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = quantity,
            onValueChange = { quantity = it },
            label = { Text("Quantity") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = unit,
            onValueChange = { unit = it },
            label = { Text("Unit") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(12.dp))

        Button(
            onClick = {
                val quantityValue = quantity.toDoubleOrNull() ?: 0.0
                viewModel.addIngredient(name, quantityValue, unit)
                name = ""
                quantity = ""
                unit = ""
            }
        ) {
            Text("Add Ingredient")
        }

        Spacer(modifier = Modifier.height(16.dp))

        viewModel.ingredients.forEach { ingredient ->
            Text("${ingredient.quantity} ${ingredient.unit} ${ingredient.name}")
        }

        Spacer(modifier = Modifier.height(24.dp))

        Row {
            OutlinedButton(onClick = onBackClick) {
                Text("Back")
            }

            Spacer(modifier = Modifier.width(8.dp))

            Button(onClick = onNextClick) {
                Text("Next: Steps")
            }
        }
    }
}