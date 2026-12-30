package com.example.controlecontinu.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.controlecontinu.ui.Components.CommonComponents.Bouton
import com.example.controlecontinu.ui.Components.CommonComponents.ChampSaisie
import com.example.controlecontinu.ui.Components.CommonComponents.Entete
import com.example.controlecontinu.ui.theme.*
import com.example.controlecontinu.viewmodel.CommerceViewModel

@Composable
fun RechargerStockScreen(
    productId: String,
    viewModel: CommerceViewModel,
    modifier: Modifier = Modifier
) {
    val product = viewModel.products.find { it.id == productId }
    var quantiteAjouter by remember { mutableStateOf("") }
    var tentativeEnvoi by remember { mutableStateOf(false) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(couleurFond)
    ) {
        Entete(
            titre = "Recharger",
            onBackClick = { viewModel.navigateToTab(3) },
            texteRetour = "Stock"
        )

        if (product == null) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(24.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(text = "Produit introuvable", color = couleurTextePrincipal)
            }
            return
        }

        val qtyToAdd = quantiteAjouter.toIntOrNull() ?: 0
        val isValidQty = qtyToAdd > 0
        val nouveauStock = product.stockQuantity + qtyToAdd

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(12.dp))
                    .background(couleurFond)
                    .border(1.dp, couleurBordureChamps, RoundedCornerShape(12.dp))
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Text(
                    text = product.name,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = couleurTextePrincipal
                )
                Text(
                    text = "${product.stockQuantity} en stock actuel",
                    fontSize = 14.sp,
                    color = couleurTextePrincipal.copy(alpha = 0.7f)
                )
            }

            ChampSaisie(
                value = quantiteAjouter,
                onValueChange = { quantiteAjouter = it.filter { ch -> ch.isDigit() } },
                label = "Quantité à ajouter",
                placeholder = "Ex: 20",
                isError = tentativeEnvoi && !isValidQty,
                supportingText = if (tentativeEnvoi && !isValidQty) "Entrez une quantité supérieure à 0" else null,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
            )

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(10.dp))
                    .background(couleurPrincipale.copy(alpha = 0.1f))
                    .padding(16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Nouveau stock",
                    fontWeight = FontWeight.Bold,
                    color = couleurTextePrincipal
                )
                Text(
                    text = "$nouveauStock en stock",
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp,
                    color = couleurPrincipale
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            Bouton(
                text = "Confirmer",
                enabled = isValidQty,
                onClick = {
                    tentativeEnvoi = true
                    if (isValidQty) {
                        viewModel.restockProduct(product.id, qtyToAdd)
                        viewModel.navigateToTab(3)
                    }
                }
            )
        }
    }
}