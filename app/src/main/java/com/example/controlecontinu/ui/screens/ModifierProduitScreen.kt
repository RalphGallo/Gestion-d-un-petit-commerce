package com.example.controlecontinu.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.controlecontinu.ui.Components.CommonComponents.Bouton
import com.example.controlecontinu.ui.Components.CommonComponents.ChampSaisie
import com.example.controlecontinu.ui.Components.CommonComponents.Entete
import com.example.controlecontinu.ui.theme.*
import com.example.controlecontinu.viewmodel.CommerceViewModel

@Composable
fun ModifierProduitScreen(
    productId: String,
    viewModel: CommerceViewModel,
    modifier: Modifier = Modifier
) {
    val product = viewModel.products.find { it.id == productId }

    var nom by remember { mutableStateOf(product?.name ?: "") }
    var prixAchat by remember { mutableStateOf(product?.buyPrice?.toString() ?: "") }
    var prixVente by remember { mutableStateOf(product?.sellPrice?.toString() ?: "") }
    var quantite by remember { mutableStateOf(product?.stockQuantity?.toString() ?: "") }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(couleurFond)
    ) {
        Entete(
            titre = "Modifier le produit",
            onBackClick = { viewModel.navigateToTab(3) },
            texteRetour = "Stock"
        )

        if (product == null) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text(text = "Produit introuvable", color = couleurTextePrincipal)
            }
            return
        }

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            ChampSaisie(
                value = nom,
                onValueChange = { nom = it },
                label = "Nom du produit",
                placeholder = "Ex: Savon"
            )

            ChampSaisie(
                value = prixAchat,
                onValueChange = { prixAchat = it },
                label = "Prix d’achat (F)",
                placeholder = "Ex: 350",
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
            )

            ChampSaisie(
                value = prixVente,
                onValueChange = { prixVente = it },
                label = "Prix de vente (F)",
                placeholder = "Ex: 500",
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
            )

            ChampSaisie(
                value = quantite,
                onValueChange = { quantite = it },
                label = "Quantité en stock",
                placeholder = "Ex: 40",
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
            )

            Spacer(modifier = Modifier.height(16.dp))

            Bouton(
                text = "Enregistrer les modifications",
                onClick = {
                    val pAchat = prixAchat.toIntOrNull() ?: product.buyPrice
                    val pVente = prixVente.toIntOrNull() ?: product.sellPrice
                    val qStock = quantite.toIntOrNull() ?: product.stockQuantity
                    if (nom.isNotBlank()) {
                        viewModel.updateProduct(product.id, nom.trim(), pAchat, pVente, qStock)
                    }
                }
            )

            Spacer(modifier = Modifier.height(8.dp))

            OutlinedButton(
                onClick = { viewModel.deleteProduct(product.id) },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.outlinedButtonColors(contentColor = couleurRouge),
                border = BorderStroke(1.dp, couleurRouge),
                shape = RoundedCornerShape(10.dp)
            ) {
                Text(
                    text = "Supprimer le produit",
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}
