package com.example.foodapp.ui.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHost
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.foodapp.ui.screen.DetailScreen
import com.example.foodapp.ui.screen.HomeScreen
import com.example.foodapp.ui.screen.OrderScreen
import com.example.foodapp.ui.screen.ProfileScreen
import com.example.foodapp.ui.screen.SearchScreen

@Composable
fun AppNavigation(){
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination
    Scaffold(bottomBar = {
        if(currentDestination?.route != "detail"){
            NavigationBar(containerColor = MaterialTheme.colorScheme.surface) {
                NavigationBarItem(selected = currentDestination?.hierarchy?.any {it.route == "home"} == true, onClick = {navController.navigate("home"){
                    popUpTo(navController.graph.findStartDestination().id){
                        saveState = true
                    }
                    launchSingleTop = true
                    restoreState = true
                }}, icon = {Icon(Icons.Default.Home, contentDescription = "Home")}, label = {Text("Home")})
                NavigationBarItem(selected = currentDestination?.hierarchy?.any {it.route == "search"} == true, onClick = {navController.navigate("search"){
                    popUpTo(navController.graph.findStartDestination().id){
                        saveState = true
                    }
                    launchSingleTop = true
                    restoreState = true
                }}, icon = {Icon(Icons.Default.Search, contentDescription = "Search")}, label = {Text("Search")})
                NavigationBarItem(selected = currentDestination?.hierarchy?.any {it.route == "orders"} == true, onClick = {navController.navigate("orders"){
                    popUpTo(navController.graph.findStartDestination().id){
                        saveState = true
                    }
                    launchSingleTop = true
                    restoreState = true
                }}, icon = {Icon(Icons.Default.History, contentDescription = "orders")}, label = {Text("Orders")})

NavigationBarItem(selected = currentDestination?.hierarchy?.any {it.route == "profile"} == true, onClick = {navController.navigate("profile"){
                    popUpTo(navController.graph.findStartDestination().id){
                        saveState = true
                    }
                    launchSingleTop = true
                    restoreState = true
                }}, icon = {Icon(Icons.Default.History, contentDescription = "profile")}, label = {Text("Account")})


            }
        }
    }) {paddingValues ->
        NavHost(navController = navController, startDestination = "home",Modifier.padding(paddingValues)){
            composable("home") {
                HomeScreen(onRestaurantClick = {navController.navigate("detail")})
            }
            composable("search"){
                SearchScreen()
            }
            composable("detail"){
                DetailScreen(onBack = {navController.popBackStack()})
            }
            composable("orders") {
                OrderScreen()
            }
            composable("profile") {
                ProfileScreen()
            }
        }
    }
}