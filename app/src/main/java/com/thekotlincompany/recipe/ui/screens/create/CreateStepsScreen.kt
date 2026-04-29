package com.thekotlincompany.recipe.ui.screens.create

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.thekotlincompany.recipe.ui.viewmodel.RecipeEntryViewModel


// Recipe create step three: steps and save
@Composable
fun CreateStepsScreen(
    viewModel: RecipeEntryViewModel,
    onBackClick: () -> Unit = {},
    onSaved: () -> Unit = {}
) {
    var stepDescription by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text("Recipe Steps", style = MaterialTheme.typography.headlineMedium)

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = stepDescription,
            onValueChange = { stepDescription = it },
            label = { Text("Step Instruction") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(12.dp))

        Button(
            onClick = {
                viewModel.addStep(stepDescription)
                stepDescription = ""
            }
        ) {
            Text("Add Step")
        }

        Spacer(modifier = Modifier.height(16.dp))

        viewModel.steps.forEach { step ->
            Text("${step.stepNumber}. ${step.description}")
        }

        Spacer(modifier = Modifier.height(24.dp))

        Row {
            OutlinedButton(onClick = onBackClick) {
                Text("Back")
            }

            Spacer(modifier = Modifier.width(8.dp))

            Button(
                onClick = {
                    viewModel.saveRecipe(onSaved)
                }
            ) {
                Text("Save Recipe")
            }
        }
    }
}