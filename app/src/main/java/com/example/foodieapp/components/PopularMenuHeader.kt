package com.example.foodieapp.components

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.foodieapp.ui.theme.FoodieAppTheme

@Composable
fun PopularMenuHeader() {
    Text(
        text = "Popular Menu",
        style = MaterialTheme.typography.titleMedium,
        modifier = Modifier.padding(start = 16.dp, top = 20.dp, bottom = 4.dp)
    )
}

@Preview(showBackground = true)
@Composable
fun PopularMenuHeaderPreview() {
    FoodieAppTheme {
        PopularMenuHeader()
    }
}
