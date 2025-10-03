package com.example.espotify.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.espotify.presentation.home.ReproductorMusic

@Composable
fun AppNavGraph(){

        val navController = rememberNavController()
        NavHost(navController = navController,
            startDestination = "ReproductorMusic"){

            composable("ReproductorMusic") { ReproductorMusic() }


        }
}