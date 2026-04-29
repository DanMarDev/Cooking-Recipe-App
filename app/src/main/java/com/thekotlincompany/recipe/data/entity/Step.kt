package com.thekotlincompany.recipe.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "step")
data class Step(
    @PrimaryKey(autoGenerate = true)
    val stepId: Int = 0,
    val recipeId: Int, // Logical foreign key to Recipe.recipeId (not declared)
    val stepNumber: Int,
    val description: String
)