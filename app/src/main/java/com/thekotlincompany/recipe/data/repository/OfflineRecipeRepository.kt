package com.thekotlincompany.recipe.data.repository

import androidx.room.withTransaction
import com.thekotlincompany.recipe.data.RecipeDatabase
import com.thekotlincompany.recipe.data.entity.Ingredient
import com.thekotlincompany.recipe.data.entity.Recipe
import com.thekotlincompany.recipe.data.entity.Step
import com.thekotlincompany.recipe.data.relation.RecipeWithIngredientsAndSteps
import kotlinx.coroutines.flow.Flow

// Implements the repository
class OfflineRecipeRepository(
    private val database: RecipeDatabase
) : RecipeRepository {

    private val recipeDao = database.recipeDao()
    private val ingredientDao = database.ingredientDao()
    private val stepDao = database.stepDao()

    override fun getAllRecipes(): Flow<List<Recipe>> {
        return recipeDao.getAll()
    }

    override fun getFavoriteRecipes(): Flow<List<Recipe>> {
        return recipeDao.getAllFavorite()
    }

    override fun getRecipeWithDetails(recipeId: Int): Flow<RecipeWithIngredientsAndSteps> {
        return recipeDao.getRecipeWithDetails(recipeId)
    }

    override suspend fun insertRecipe(recipe: Recipe): Long {
        return recipeDao.insert(recipe)
    }

    override suspend fun updateRecipe(recipe: Recipe) {
        recipeDao.update(recipe)
    }

    override suspend fun deleteRecipe(recipe: Recipe) {
        recipeDao.delete(recipe)
    }

    override suspend fun toggleFavorite(recipeId: Int) {
        recipeDao.toggleFavorite(recipeId)
    }

    override suspend fun saveRecipeWithDetails(
        recipe: Recipe,
        ingredients: List<Ingredient>,
        steps: List<Step>
    ): Long {
        return database.withTransaction {
            val recipeId = recipeDao.insert(recipe)

            val ingredientsWithRecipeId = ingredients.map {
                it.copy(recipeId = recipeId.toInt())
            }

            val stepsWithRecipeId = steps.map {
                it.copy(recipeId = recipeId.toInt())
            }

            ingredientDao.insertAll(ingredientsWithRecipeId)
            stepDao.insertAll(stepsWithRecipeId)

            recipeId
        }
    }

    override fun getIngredientsForRecipe(recipeId: Int): Flow<List<Ingredient>> {
        return ingredientDao.getAll(recipeId)
    }

    override fun getStepsForRecipe(recipeId: Int): Flow<List<Step>> {
        return stepDao.getStepsForRecipe(recipeId)
    }
}