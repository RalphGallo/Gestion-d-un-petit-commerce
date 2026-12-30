package com.example.controlecontinu.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.controlecontinu.ui.Components.CommonComponents.Bouton
import com.example.controlecontinu.ui.Components.CommonComponents.ChampSaisie
import com.example.controlecontinu.ui.Components.CommonComponents.Entete
import com.example.controlecontinu.ui.theme.couleurFond
import com.example.controlecontinu.viewmodel.CommerceViewModel

@Composable
fun AjouterProduitScreen(
    viewModel: CommerceViewModel,
    modifier: Modifier = Modifier
) {
    var nom by remember { mutableStateOf("") }
    var prixAchat by remember { mutableStateOf("") }
    var prixVente by remember { mutableStateOf("") }
    var quantiteInitiale by remember { mutableStateOf("") }
    var tentativeEnvoi by remember { mutableStateOf(false) }

    val pAchat = prixAchat.toIntOrNull()
    val pVente = prixVente.toIntOrNull()
    val qInit = quantiteInitiale.toIntOrNull()

    val nomValide = nom.isNotBlank()
    val achatValide = pAchat != null && pAchat >= 0
    val venteValide = pVente != null && pVente > 0
    val quantiteValide = qInit != null && qInit >= 0
    val formulaireValide = nomValide && achatValide && venteValide && quantiteValide

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(couleurFond)
    ) {
        Entete(
            titre = "Ajouter un produit",
            onBackClick = { viewModel.navigateToTab(3) },
            texteRetour = "Stock"
        )

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            ChampSaisie(
                value = nom,
                onValueChange = { nom = it },
                label = "Nom du produit",
                placeholder = "Ex: Lait en poudre",
                isError = tentativeEnvoi && !nomValide,
                supportingText = if (tentativeEnvoi && !nomValide) "Nom requis" else null
            )

            ChampSaisie(
                value = prixAchat,
                onValueChange = { prixAchat = it.filter { ch -> ch.isDigit() } },
                label = "Prix d’achat (F)",
                placeholder = "Ex: 2000",
                isError = tentativeEnvoi && !achatValide,
                supportingText = if (tentativeEnvoi && !achatValide) "Montant invalide" else null,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
            )

            ChampSaisie(
                value = prixVente,
                onValueChange = { prixVente = it.filter { ch -> ch.isDigit() } },
                label = "Prix de vente (F)",
                placeholder = "Ex: 2500",
                isError = tentativeEnvoi && !venteValide,
                supportingText = if (tentativeEnvoi && !venteValide) "Doit être supérieur à 0" else null,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
            )

            ChampSaisie(
                value = quantiteInitiale,
                onValueChange = { quantiteInitiale = it.filter { ch -> ch.isDigit() } },
                label = "Quantité initiale",
                placeholder = "Ex: 10",
                isError = tentativeEnvoi && !quantiteValide,
                supportingText = if (tentativeEnvoi && !quantiteValide) "Quantité invalide" else null,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
            )

            Spacer(modifier = Modifier.height(8.dp))

            Bouton(
                text = "Ajouter au stock",
                enabled = formulaireValide,
                onClick = {
                    tentativeEnvoi = true
                    if (formulaireValide) {
                        viewModel.addProduct(
                            nom.trim(),
                            pAchat!!,
                            pVente!!,
                            qInit!!
                        )
                        viewModel.navigateToTab(3)
                    }
                }
            )
        }
    }
}