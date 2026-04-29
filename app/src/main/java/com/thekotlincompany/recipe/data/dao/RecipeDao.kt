package com.thekotlincompany.recipe.data.dao

import androidx.room.*
import com.thekotlincompany.recipe.data.entity.Recipe
import com.thekotlincompany.recipe.data.relation.RecipeWithIngredientsAndSteps
import kotlinx.coroutines.flow.Flow

@Dao
interface RecipeDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(recipe: Recipe): Long

    @Update
    suspend fun update(recipe: Recipe)

    @Delete
    suspend fun delete(recipe: Recipe)

    @Query("SELECT * FROM recipe ORDER BY name ASC")
    fun getAll(): Flow<List<Recipe>>

    @Query("SELECT * FROM recipe WHERE isFavorite = 1 ORDER BY name ASC")
    fun getAllFavorite(): Flow<List<Recipe>>

    @Transaction
    @Query("SELECT * FROM recipe WHERE recipeId = :recipeId")
    fun getRecipeWithDetails(recipeId: Int): Flow<RecipeWithIngredientsAndSteps>

    @Query("UPDATE recipe SET isFavorite = NOT isFavorite WHERE recipeId = :recipeId")
    suspend fun toggleFavorite(recipeId: Int)
}