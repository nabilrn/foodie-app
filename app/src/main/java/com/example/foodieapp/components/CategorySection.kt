package com.example.foodieapp.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.foodieapp.model.Category
import com.example.foodieapp.ui.theme.FoodieAppTheme
import com.example.foodieapp.R

@Composable
fun CategorySection(categories: List<Category>) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 16.dp)
    ) {
        Text(
            text = "Category",
            style = MaterialTheme.typography.titleMedium,
            modifier = Modifier.padding(horizontal = 16.dp)
        )
        Spacer(Modifier.height(8.dp))
        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            contentPadding = PaddingValues(horizontal = 16.dp)
        ) {
            items(categories) { cat -> CategoryItem(cat) }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun CategorySectionPreview() {
    val categories = remember {
        listOf(
            Category("Pizza", R.drawable.margheritapizza),
            Category("Burger", R.drawable.americanburger),
            Category("Sushi", R.drawable.sushi)
        )
    }
    FoodieAppTheme {
        CategorySection(categories)
    }
}
