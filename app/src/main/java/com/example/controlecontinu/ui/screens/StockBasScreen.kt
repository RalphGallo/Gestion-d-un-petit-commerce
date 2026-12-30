package com.example.controlecontinu.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.controlecontinu.ui.Components.CommonComponents.CarteProduitStock
import com.example.controlecontinu.ui.Components.CommonComponents.Entete
import com.example.controlecontinu.ui.theme.couleurFond
import com.example.controlecontinu.ui.theme.couleurTextePrincipal
import com.example.controlecontinu.viewmodel.CommerceViewModel
import com.example.controlecontinu.viewmodel.Screen

@Composable
fun StockBasScreen(
    viewModel: CommerceViewModel,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(couleurFond)
    ) {
        Entete(
            titre = "Produits en stock bas",
            onBackClick = { viewModel.navigateToTab(0) },
            texteRetour = "Accueil"
        )

        val lowStockList = viewModel.lowStockProducts

        if (lowStockList.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "Aucun produit en stock bas",
                    color = couleurTextePrincipal.copy(alpha = 0.7f)
                )
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp),
                contentPadding = PaddingValues(bottom = 24.dp)
            ) {
                items(lowStockList) { product ->
                    CarteProduitStock(
                        product = product,
                        onRechargerClick = {
                            viewModel.navigateTo(Screen.RechargerStock(product.id))
                        },
                        onEditClick = {
                            viewModel.navigateTo(Screen.ModifierProduit(product.id))
                        }
                    )
                }
            }
        }
    }
}
