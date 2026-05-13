package com.example.utp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.*
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            FoodOrderingApp()
        }
    }
}

@Composable
fun FoodOrderingApp() {
    val navController = rememberNavController()
    val menuList = remember { mutableStateListOf<MenuItem>().apply { addAll(getDummyMenu()) } }

    NavHost(navController = navController, startDestination = "menu") {
        composable("menu") {
            MenuListScreen(
                menuList = menuList,
                onItemClick = { item -> navController.navigate("detail/${item.id}") }
            )
        }
        composable(
            route = "detail/{itemId}",
            arguments = listOf(navArgument("itemId") { type = NavType.IntType })
        ) { backStackEntry ->
            val itemId = backStackEntry.arguments?.getInt("itemId")
            val item = menuList.find { it.id == itemId }

            if (item != null) {
                MenuDetailScreen(
                    item = item,
                    onUpdateQuantity = { newQty ->
                        val index = menuList.indexOfFirst { it.id == item.id }
                        if (index != -1) {
                            menuList[index] = item.copy(quantity = newQty)
                        }
                    },
                    onBack = { navController.popBackStack() }
                )
            }
        }
    }
}