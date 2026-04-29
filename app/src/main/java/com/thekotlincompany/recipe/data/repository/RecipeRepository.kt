package com.thekotlincompany.recipe.data.repository

import com.thekotlincompany.recipe.data.entity.Recipe
import com.thekotlincompany.recipe.data.entity.Step
import com.thekotlincompany.recipe.data.entity.Ingredient
import com.thekotlincompany.recipe.data.relation.RecipeWithIngredientsAndSteps
import kotlinx.coroutines.flow.Flow


interface RecipeRepository {
    // Recipe reads
    fun getAllRecipes(): Flow<List<Recipe>>
    fun getFavoriteRecipes(): Flow<List<Recipe>>
    fun getRecipeWithDetails(recipeId: Int): Flow<RecipeWithIngredientsAndSteps>

    // Recipe writes
    suspend fun insertRecipe(recipe: Recipe): Long
    suspend fun updateRecipe(recipe: Recipe)
    suspend fun deleteRecipe(recipe: Recipe)
    suspend fun toggleFavorite(recipeId: Int)

    // Full create recipe workflow
    suspend fun saveRecipeWithDetails(
        recipe: Recipe,
        ingredients: List<Ingredient>,
        steps: List<Step>
    ): Long

    fun getIngredientsForRecipe(recipeId: Int): Flow<List<Ingredient>>
    fun getStepsForRecipe(recipeId: Int): Flow<List<Step>>
}