package com.example.controlecontinu

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.controlecontinu.ui.Components.CommonComponents.BarreNavigation
import com.example.controlecontinu.ui.screens.*
import com.example.controlecontinu.ui.theme.ControleContinuTheme
import com.example.controlecontinu.ui.theme.couleurFond
import com.example.controlecontinu.viewmodel.CommerceViewModel
import com.example.controlecontinu.viewmodel.Screen

class MainActivity : ComponentActivity() {
    private val viewModel: CommerceViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ControleContinuTheme {
                val currentScreen = viewModel.currentScreen
                val showBottomNav = currentScreen is Screen.Home ||
                        currentScreen is Screen.Vente ||
                        currentScreen is Screen.Depense ||
                        currentScreen is Screen.Stock ||
                        currentScreen is Screen.Rapport

                if (!showBottomNav) {
                    BackHandler {
                        when (currentScreen) {
                            is Screen.StockBas -> viewModel.navigateToTab(0)
                            is Screen.ActivitesRecentes -> viewModel.navigateToTab(0)
                            is Screen.DetailTransaction -> viewModel.navigateTo(Screen.ActivitesRecentes)
                            is Screen.RechargerStock,
                            is Screen.ModifierProduit,
                            is Screen.AjouterProduit -> viewModel.navigateToTab(3)
                            else -> viewModel.navigateToTab(0)
                        }
                    }
                }

                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    containerColor = couleurFond,
                    bottomBar = {
                        if (showBottomNav) {
                            BarreNavigation(
                                selectedTabIndex = viewModel.currentTab,
                                onTabSelected = { index ->
                                    viewModel.navigateToTab(index)
                                }
                            )
                        }
                    }
                ) { innerPadding ->
                    val modifier = Modifier.padding(innerPadding)
                    when (val screen = currentScreen) {
                        is Screen.Home -> HomeScreen(viewModel, modifier)
                        is Screen.Vente -> VenteScreen(viewModel, modifier)
                        is Screen.Depense -> DepenseScreen(viewModel, modifier)
                        is Screen.Stock -> StockScreen(viewModel, modifier)
                        is Screen.Rapport -> RapportScreen(viewModel, modifier)
                        is Screen.ActivitesRecentes -> ActivitesRecentesScreen(viewModel, modifier)
                        is Screen.DetailTransaction -> DetailTransactionScreen(screen.transactionId, viewModel, modifier)
                        is Screen.RechargerStock -> RechargerStockScreen(screen.productId, viewModel, modifier)
                        is Screen.ModifierProduit -> ModifierProduitScreen(screen.productId, viewModel, modifier)
                        is Screen.AjouterProduit -> AjouterProduitScreen(viewModel, modifier)
                        is Screen.StockBas -> StockBasScreen(viewModel, modifier)
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun MainActivityPreview() {
    ControleContinuTheme {
        val vm = remember { CommerceViewModel() }
        val currentScreen = vm.currentScreen
        val showBottomNav = currentScreen is Screen.Home ||
                currentScreen is Screen.Vente ||
                currentScreen is Screen.Depense ||
                currentScreen is Screen.Stock ||
                currentScreen is Screen.Rapport

        Scaffold(
            modifier = Modifier.fillMaxSize(),
            containerColor = couleurFond,
            bottomBar = {
                if (showBottomNav) {
                    BarreNavigation(
                        selectedTabIndex = vm.currentTab,
                        onTabSelected = { index ->
                            vm.navigateToTab(index)
                        }
                    )
                }
            }
        ) { innerPadding ->
            val modifier = Modifier.padding(innerPadding)
            when (val screen = currentScreen) {
                is Screen.Home -> HomeScreen(vm, modifier)
                is Screen.Vente -> VenteScreen(vm, modifier)
                is Screen.Depense -> DepenseScreen(vm, modifier)
                is Screen.Stock -> StockScreen(vm, modifier)
                is Screen.Rapport -> RapportScreen(vm, modifier)
                is Screen.ActivitesRecentes -> ActivitesRecentesScreen(vm, modifier)
                is Screen.DetailTransaction -> DetailTransactionScreen(screen.transactionId, vm, modifier)
                is Screen.RechargerStock -> RechargerStockScreen(screen.productId, vm, modifier)
                is Screen.ModifierProduit -> ModifierProduitScreen(screen.productId, vm, modifier)
                is Screen.AjouterProduit -> AjouterProduitScreen(vm, modifier)
                is Screen.StockBas -> StockBasScreen(vm, modifier)
            }
        }
    }
}
