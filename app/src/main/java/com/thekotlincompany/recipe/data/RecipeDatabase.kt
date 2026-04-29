package com.thekotlincompany.recipe.data

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.Room
import android.content.Context
import com.thekotlincompany.recipe.data.entity.Recipe
import com.thekotlincompany.recipe.data.entity.Step
import com.thekotlincompany.recipe.data.entity.Ingredient
import com.thekotlincompany.recipe.data.dao.RecipeDao
import com.thekotlincompany.recipe.data.dao.IngredientDao
import com.thekotlincompany.recipe.data.dao.StepDao
import kotlinx.coroutines.DelicateCoroutinesApi

@Database(
    entities = [Recipe::class, Ingredient::class, Step::class],
    version = 1,
    exportSchema = false
)
abstract class RecipeDatabase : RoomDatabase() {

    abstract fun recipeDao(): RecipeDao
    abstract fun ingredientDao(): IngredientDao
    abstract fun stepDao(): StepDao

    companion object {
        @Volatile
        private var Instance: RecipeDatabase? = null

        @OptIn(DelicateCoroutinesApi::class)
        fun getDatabase(context: Context): RecipeDatabase {
            return Instance ?: synchronized(this) {
                Room.databaseBuilder(
                    context,
                    RecipeDatabase::class.java,
                    "recipe_database"
                ).fallbackToDestructiveMigration(true)
                    .build()
                    .also { Instance = it }
            }
        }
    }
}