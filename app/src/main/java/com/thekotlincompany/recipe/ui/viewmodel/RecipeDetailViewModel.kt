package com.thekotlincompany.recipe.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.thekotlincompany.recipe.data.entity.Recipe
import com.thekotlincompany.recipe.data.repository.RecipeRepository
import kotlinx.coroutines.launch

// Controls selected recipe
class RecipeDetailViewModel(
    private val repository: RecipeRepository
) : ViewModel() {

    fun getRecipeWithDetails(recipeId: Int) =
        repository.getRecipeWithDetails(recipeId)

    fun deleteRecipe(recipe: Recipe) {
        viewModelScope.launch {
            repository.deleteRecipe(recipe)
        }
    }

    fun toggleFavorite(recipeId: Int) {
        viewModelScope.launch {
            repository.toggleFavorite(recipeId)
        }
    }
}