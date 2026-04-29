package com.thekotlincompany.recipe.data.dao

import androidx.room.*
import com.thekotlincompany.recipe.data.entity.Step
import kotlinx.coroutines.flow.Flow


@Dao
interface StepDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(step: Step): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(steps: List<Step>)

    @Update
    suspend fun update(step: Step)

    @Delete
    suspend fun delete(step: Step)

    @Query("SELECT * FROM step WHERE recipeId = :recipeId")
    fun getStepsForRecipe(recipeId: Int): Flow<List<Step>>

    @Query("DELETE FROM step WHERE recipeId = :recipeId")
    suspend fun deleteAllForRecipe(recipeId: Int)
}