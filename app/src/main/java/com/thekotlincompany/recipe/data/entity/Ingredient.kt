package com.thekotlincompany.recipe.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "ingredient")
data class Ingredient(
    @PrimaryKey(autoGenerate = true)
    val ingredientId: Int = 0,
    val recipeId: Int, // Logical foreign key to Recipe.recipeId (not declared)
    val name: String,
    val quantity: Double,
    val unit: String
)