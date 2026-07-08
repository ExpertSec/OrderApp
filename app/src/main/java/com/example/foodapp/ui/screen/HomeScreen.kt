package com.example.foodapp.ui.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.foodapp.R
import com.example.foodapp.ui.component.CategoryChip
import com.example.foodapp.ui.component.RestaurantCard

@Composable
fun HomeScreen(onRestaurantClick : () -> Unit){
    val categories = listOf("All", "Burgers", "Pizza", "Sushi", "Deserts", "Healthy")
    Column(modifier = Modifier
        .fillMaxSize()
        .statusBarsPadding()
        .padding(horizontal = 16.dp)
    ) {
        Surface(modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 16.dp),
            color = Color(0xfff7f7f7),
            shape = RoundedCornerShape(30.dp)
        ) {
            Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
         Icon(imageVector = Icons.Default.Search, contentDescription = "Search")
                Spacer(modifier = Modifier.width(8.dp))
                Text("Search Food, restaurant", color = Color.Gray)
            }
        }
        LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            item {
                Text(
                    text = "Categories",
                    style = MaterialTheme.typography.bodyLarge,
                    modifier = Modifier.padding(bottom = 12.dp)
                )

                LazyRow(modifier = Modifier.padding(bottom = 24.dp)) {
                    items(categories) { cat ->
                        CategoryChip(label = cat, isSelected = cat == "All", onClick = {})
                    }
                }
            }
            item{
                Text(text = "Featured Restaurants", style = MaterialTheme.typography.bodyLarge, modifier = Modifier.padding(bottom = 16.dp))

            }
            item{
                RestaurantCard(
                    name = "Burger King",
                    rating = "4.5",
                    time = "20-30",
                    priceRange = "$",
                    imageRes = R.drawable.img,
                    onClick = onRestaurantClick
                )
            }
            item{
                RestaurantCard(
                    name = "Pizza Hut",
                    rating = "4.5",
                    time = "20-30",
                    priceRange = "$",
                    imageRes = R.drawable.img,
                    onClick = onRestaurantClick
                )
            }
            item{
                RestaurantCard(
                    name = "Sushi House",
                    rating = "4.5",
                    time = "20-30",
                    priceRange = "$",
                    imageRes = R.drawable.img,
                    onClick = onRestaurantClick
                )
            }
            item{
                RestaurantCard(
                    name = "Healthy Food",
                    rating = "4.5",
                    time = "20-30",
                    priceRange = "$",
                    imageRes = R.drawable.img,
                    onClick = onRestaurantClick
                )
            }
            item{
                Spacer(modifier = Modifier.height(16.dp)
                )
            }
        }
    }
}