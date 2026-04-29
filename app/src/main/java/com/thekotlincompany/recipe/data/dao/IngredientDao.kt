package com.thekotlincompany.recipe.data.dao

import androidx.room.*
import com.thekotlincompany.recipe.data.entity.Ingredient
import kotlinx.coroutines.flow.Flow

@Dao
interface IngredientDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(ingredient: Ingredient): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(ingredients: List<Ingredient>)

    @Update
    suspend fun update(ingredient: Ingredient)

    @Delete
    suspend fun delete(ingredient: Ingredient)

    @Query("SELECT * FROM ingredient WHERE recipeId = :recipeId")
    fun getAll(recipeId: Int): Flow<List<Ingredient>>

    @Query("DELETE FROM ingredient WHERE recipeId = :recipeId")
    suspend fun deleteAllForRecipe(recipeId: Int)
}