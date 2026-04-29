package com.thekotlincompany.recipe.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.thekotlincompany.recipe.data.repository.RecipeRepository
import kotlinx.coroutines.launch

// Controls recipes and favorites
class RecipeListViewModel(
    private val repository: RecipeRepository
) : ViewModel() {

    val allRecipes = repository.getAllRecipes()

    val favoriteRecipes = repository.getFavoriteRecipes()

    fun toggleFavorite(recipeId: Int) {
        viewModelScope.launch {
            repository.toggleFavorite(recipeId)
        }
    }
}