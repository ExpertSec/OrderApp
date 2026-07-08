package com.example.foodapp.ui.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.ListItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SearchBar
import androidx.compose.material3.SuggestionChip
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.LineHeightStyle.Alignment
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SearchScreen(){
    var query by remember {mutableStateOf("")}
    var active by remember {mutableStateOf(false)}
    var recentSearches = listOf("Burger King", "Sushi", "Pizza near me", "Tacos")
    var popularCuines = listOf("Italian", "Chinese", "Mexican", "japanese", "Indian", "Thai")
    Column(modifier = Modifier.fillMaxSize().statusBarsPadding()) {
        SearchBar(modifier = Modifier.fillMaxWidth().padding(horizontal = if(active) 8.dp else 16.dp),
            query = query, onQueryChange = {query = it},
            onSearch ={active = false}, active = active, onActiveChange = {active = it},
            placeholder = {Text(text = "Cuisines, restaurants or dishes")}, leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
            trailingIcon = {if(active) {} }){
            recentSearches.forEach { text ->
                ListItem(
                    headlineContent = {Text(text)},
                    leadingContent = {Icon(Icons.Default.History, contentDescription = null)},
                    modifier = Modifier.padding(horizontal = 16.dp)

                )
            }
            if(!active){
                Column(modifier = Modifier.padding(horizontal = 16.dp)) {
                    Text("Popular Cuisines", style = MaterialTheme.typography.titleLarge,modifier = Modifier.padding(bottom = 16.dp))

                }
                Column{
                    val chunks = popularCuines.chunked(3)
                    chunks.forEach { rowItems ->
                        Row(modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)){
                            rowItems.forEach { cuisine ->
                                SuggestionChip(modifier = Modifier.weight(1f), onClick = {query = cuisine},label = {Box(
                                    modifier = Modifier.fillMaxWidth(), contentAlignment = androidx.compose.ui.Alignment.Center
                                ){
                                    Text(cuisine)
                                }})
                            }
                        }
                    }

                }
            }
        }
    }
}