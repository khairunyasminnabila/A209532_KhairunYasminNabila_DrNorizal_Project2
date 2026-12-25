package com.example.a209532_khairunyasminnabila_drnorizal_project2.ui

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.a209532_khairunyasminnabila_drnorizal_project2.viewmodel.ThriftViewModel

object Routes {
    const val HOME = "home"
    const val DETAIL = "detail/{itemId}"
    const val SAVED = "saved"
    const val PROFILE = "profile"
    const val ADD_ITEM = "add_item"
    const val SCAN = "scan"
    const val COMMUNITY = "community"

    fun detailRoute(itemId: Int): String = "detail/$itemId"
}

@Composable
fun ThriftNavGraph(navController: NavHostController, viewModel: ThriftViewModel) {
    NavHost(navController = navController, startDestination = Routes.HOME) {
        composable(Routes.HOME) { HomeScreen(viewModel, navController) }
        composable(Routes.ADD_ITEM) { AddItemScreen(viewModel, navController) }
        composable(Routes.DETAIL) { backStackEntry ->
            val itemId = backStackEntry.arguments?.getString("itemId")?.toIntOrNull() ?: 0
            val item = viewModel.getItemById(itemId)
            if (item != null) {
                DetailScreen(
                    item = item,
                    onBackClick = { navController.popBackStack() },
                    isSaved = item.id in viewModel.savedItemIds,
                    onSaveClick = { viewModel.toggleSave(item.id) },
                    onDonateClick = { viewModel.donateItem(item) }
                )
            }
        }
        composable(Routes.SAVED) { SavedScreen(viewModel, navController) }
        composable(Routes.PROFILE) { ProfileScreen(navController) }
        composable(Routes.SCAN) { ScanScreen(viewModel, navController) }
        composable(Routes.COMMUNITY) { CommunityScreen(viewModel, navController) }
    }
}