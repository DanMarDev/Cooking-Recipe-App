package com.thekotlincompany.recipe.ui.viewmodel

import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.thekotlincompany.recipe.data.entity.Ingredient
import com.thekotlincompany.recipe.data.entity.Recipe
import com.thekotlincompany.recipe.data.entity.Step
import com.thekotlincompany.recipe.data.repository.RecipeRepository
import kotlinx.coroutines.launch

// Stores recipe data across screens
class RecipeEntryViewModel(
    private val repository: RecipeRepository
) : ViewModel() {

    var recipeName = mutableStateOf("")
        private set

    var recipeDescription = mutableStateOf("")
        private set

    private val _ingredients = mutableStateListOf<Ingredient>()
    val ingredients: List<Ingredient> = _ingredients

    private val _steps = mutableStateListOf<Step>()
    val steps: List<Step> = _steps

    fun updateRecipeName(name: String) {
        recipeName.value = name
    }

    fun updateRecipeDescription(description: String) {
        recipeDescription.value = description
    }

    fun addIngredient(name: String, quantity: Double, unit: String) {
        _ingredients.add(
            Ingredient(
                recipeId = 0,
                name = name,
                quantity = quantity,
                unit = unit
            )
        )
    }

    fun removeIngredient(ingredient: Ingredient) {
        _ingredients.remove(ingredient)
    }

    fun addStep(description: String) {
        _steps.add(
            Step(
                recipeId = 0,
                stepNumber = _steps.size + 1,
                description = description
            )
        )
    }

    fun removeStep(step: Step) {
        _steps.remove(step)
    }

    fun saveRecipe(onSaved: () -> Unit) {
        viewModelScope.launch {
            val recipe = Recipe(
                name = recipeName.value,
                description = recipeDescription.value,
                isFavorite = false
            )

            repository.saveRecipeWithDetails(
                recipe = recipe,
                ingredients = _ingredients,
                steps = _steps
            )

            onSaved()
        }
    }
}