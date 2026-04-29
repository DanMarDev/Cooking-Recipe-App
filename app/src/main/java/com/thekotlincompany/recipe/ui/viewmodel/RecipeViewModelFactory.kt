package com.thekotlincompany.recipe.ui.viewmodel

import android.app.Application
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.thekotlincompany.recipe.data.RecipeDatabase
import com.thekotlincompany.recipe.data.repository.OfflineRecipeRepository

// Creates the viewmodels
class RecipeViewModelFactory(
    private val application: Application
) : ViewModelProvider.Factory {

    private val repository by lazy {
        OfflineRecipeRepository(
            RecipeDatabase.getDatabase(application)
        )
    }

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return when {
            modelClass.isAssignableFrom(RecipeListViewModel::class.java) -> {
                RecipeListViewModel(repository) as T
            }

            modelClass.isAssignableFrom(RecipeDetailViewModel::class.java) -> {
                RecipeDetailViewModel(repository) as T
            }

            modelClass.isAssignableFrom(RecipeEntryViewModel::class.java) -> {
                RecipeEntryViewModel(repository) as T
            }

            else -> throw IllegalArgumentException("Unknown ViewModel class")
        }
    }
}