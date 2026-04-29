package com.thekotlincompany.recipe.data.relation

import androidx.room.Embedded
import androidx.room.Relation
import com.thekotlincompany.recipe.data.entity.Recipe
import com.thekotlincompany.recipe.data.entity.Ingredient
import com.thekotlincompany.recipe.data.entity.Step

data class RecipeWithIngredientsAndSteps(
    @Embedded val recipe: Recipe,
    @Relation(
        parentColumn = "recipeId",
        entityColumn = "recipeId"
    )
    val ingredients: List<Ingredient>,
    @Relation(
        parentColumn = "recipeId",
        entityColumn = "recipeId"
    )
    val steps: List<Step>
)