package com.raji.got.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.raji.got.presentation.CharacterListScreen

@Composable
fun AppNavHost(modifier: Modifier = Modifier) {
    val navController = rememberNavController()


    NavHost(navController = navController, startDestination = Routes.CharacterList) {

        composable<Routes.CharacterList> {
            CharacterListScreen()
        }
    }

}