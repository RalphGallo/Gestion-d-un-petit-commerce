package com.example.controlecontinu.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.controlecontinu.ui.Components.CommonComponents.CarteProduitStock
import com.example.controlecontinu.ui.Components.CommonComponents.Entete
import com.example.controlecontinu.ui.theme.couleurFond
import com.example.controlecontinu.ui.theme.couleurPrincipale
import com.example.controlecontinu.viewmodel.CommerceViewModel
import com.example.controlecontinu.viewmodel.Screen

@Composable
fun StockScreen(
    viewModel: CommerceViewModel,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(couleurFond)
    ) {
        Entete(
            titre = "Stock",
            nombreNotifications = viewModel.lowStockProducts.size,
            onNotificationClick = {
                if (viewModel.lowStockProducts.isNotEmpty()) {
                    viewModel.navigateTo(Screen.StockBas)
                }
            }
        )

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
        ) {
            OutlinedButton(
                onClick = { viewModel.navigateTo(Screen.AjouterProduit) },
                modifier = Modifier.fillMaxWidth()
            ) {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = "Ajouter",
                    tint = couleurPrincipale
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "Ajouter un produit",
                    color = couleurPrincipale,
                    fontWeight = FontWeight.Bold
                )
            }
            Spacer(modifier = Modifier.height(16.dp))
        }

        LazyColumn(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
            contentPadding = PaddingValues(bottom = 24.dp)
        ) {
            items(viewModel.products) { product ->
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
