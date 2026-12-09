package com.example.ternaku.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.*
import androidx.navigation.navArgument
import com.example.ternaku.apiservice.Session
import com.example.ternaku.view.*
import com.example.ternaku.viewmodel.*

@Composable
fun AppNavigation() {
    val nav = rememberNavController()
    val loginVm: LoginViewModel = viewModel()
    val katalogVm: KatalogViewModel = viewModel() // dipakai bersama list & form

    NavHost(nav, startDestination = "login") {
        composable("login") {
            LoginScreen(loginVm) {
                nav.navigate("list") { popUpTo("login") { inclusive = true } }
            }
        }
        composable("list") {
            ListScreen(
                katalogVm,
                onAdd = { nav.navigate("form/-1") },
                onEdit = { nav.navigate("form/$it") },
                onLogout = {
                    Session.token = ""
                    nav.navigate("login") { popUpTo("list") { inclusive = true } }
                }
            )
        }
        composable(
            "form/{id}",
            arguments = listOf(navArgument("id") { type = NavType.IntType })
        ) { entry ->
            val id = entry.arguments?.getInt("id")?.takeIf { it != -1 }
            FormScreen(katalogVm, id) { nav.popBackStack() }
        }
    }
}