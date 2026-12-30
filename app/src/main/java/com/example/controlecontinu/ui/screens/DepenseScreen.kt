package com.example.controlecontinu.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.controlecontinu.ui.Components.CommonComponents.Bouton
import com.example.controlecontinu.ui.Components.CommonComponents.ChampSaisie
import com.example.controlecontinu.ui.Components.CommonComponents.Entete
import com.example.controlecontinu.ui.theme.couleurFond
import com.example.controlecontinu.viewmodel.CommerceViewModel
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun DepenseScreen(
    viewModel: CommerceViewModel,
    modifier: Modifier = Modifier
) {
    var montant by remember { mutableStateOf("") }
    var motif by remember { mutableStateOf("") }
    val dateFormat = SimpleDateFormat("dd/MM/yyyy", Locale.FRANCE)
    val currentDate = remember { dateFormat.format(Date()) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(couleurFond)
    ) {
        Entete(
            titre = "Nouvelle dépense"
        )

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            ChampSaisie(
                value = montant,
                onValueChange = { montant = it },
                label = "Montant (F)",
                placeholder = "Ex: 1500",
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
            )

            ChampSaisie(
                value = motif,
                onValueChange = { motif = it },
                label = "Motif",
                placeholder = "Ex: Transport, Achat fourniture..."
            )

            ChampSaisie(
                value = currentDate,
                onValueChange = {},
                label = "Date"
            )

            Spacer(modifier = Modifier.height(16.dp))

            val isFormValid = montant.isNotBlank() && motif.isNotBlank() && (montant.toIntOrNull() ?: 0) > 0

            Bouton(
                text = "Enregistrer la dépense",
                enabled = isFormValid,
                onClick = {
                    val amt = montant.toIntOrNull() ?: 0
                    if (amt > 0 && motif.isNotBlank()) {
                        viewModel.addExpense(motif.trim(), amt)
                    }
                }
            )
        }
    }
}
