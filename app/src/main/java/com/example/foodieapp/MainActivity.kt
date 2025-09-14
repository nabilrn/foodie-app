package com.example.foodieapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.foodieapp.components.AppHeader
import com.example.foodieapp.components.CategorySection
import com.example.foodieapp.components.FoodListItem
import com.example.foodieapp.components.PopularMenuHeader
import com.example.foodieapp.model.Category
import com.example.foodieapp.model.FoodItem
import com.example.foodieapp.ui.theme.FoodieAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            FoodieAppTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                  MainScreen(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun MainScreen(modifier: Modifier = Modifier) {
    val categories = remember {
        listOf(
            Category("Appetizer", R.drawable.appetizer),
            Category("Main", R.drawable.main),
            Category("Drinks", R.drawable.drinks),
            Category("Signature", R.drawable.signature),
            Category("Dessert", R.drawable.dessert),
        )
    }
    val foods = remember {
        listOf(
            FoodItem(
                "Margherita Pizza",
                "Tomato, mozzarella, and fresh basil.",
                R.drawable.margheritapizza
            ),
            FoodItem("American Burger", "Beef patty with cheese, lettuce, and tomato.", R.drawable.americanburger),
            FoodItem("Sushi", "Fresh seafood with umami soy sauce.", R.drawable.sushi),
            FoodItem("Caesar Salad", "Romaine lettuce with creamy dressing.", R.drawable.caesarsalad),
            FoodItem("Lemonade", "Freshly squeezed, lightly sweet.", R.drawable.lemonade),
            FoodItem("American Burger", "Beef patty with cheese, lettuce, and tomato.", R.drawable.americanburger),
        )
    }
    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background), // Use theme background
        contentPadding = PaddingValues(bottom = 16.dp)
    ) {
        item { AppHeader() }
        item { CategorySection(categories) }
        item { PopularMenuHeader() }
        items(foods) { food -> FoodListItem(food) }
    }
}



@Preview(showBackground = true)
@Composable
fun MainScreenPreview() {
    FoodieAppTheme {MainScreen() }
}