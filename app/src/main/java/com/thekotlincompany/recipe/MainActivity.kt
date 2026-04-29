package com.thekotlincompany.recipe

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.thekotlincompany.recipe.ui.screens.RecipeListScreen
import com.thekotlincompany.recipe.ui.theme.Team3RecipeTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContent {
            Team3RecipeTheme {
                RecipeListScreen()
            }
        }
    }
}