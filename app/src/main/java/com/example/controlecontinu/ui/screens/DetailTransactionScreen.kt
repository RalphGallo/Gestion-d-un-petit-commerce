package com.example.controlecontinu.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.controlecontinu.model.TransactionType
import com.example.controlecontinu.ui.Components.CommonComponents.Entete
import com.example.controlecontinu.ui.theme.*
import com.example.controlecontinu.viewmodel.CommerceViewModel
import com.example.controlecontinu.viewmodel.Screen
import java.text.DecimalFormat
import java.text.DecimalFormatSymbols
import java.text.NumberFormat
import java.util.Locale

private fun formatMontantDetail(amount: Int): String {
    val formatter = NumberFormat.getNumberInstance(Locale.FRANCE).apply {
        isGroupingUsed = true
        if (this is DecimalFormat) {
            decimalFormatSymbols = DecimalFormatSymbols(Locale.FRANCE).apply {
                groupingSeparator = '\u00A0'
            }
        }
    }
    return "${formatter.format(amount)}\u00A0F"
}

@Composable
fun DetailTransactionScreen(
    transactionId: String,
    viewModel: CommerceViewModel,
    modifier: Modifier = Modifier
) {
    val transaction = viewModel.transactions.find { it.id == transactionId }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(couleurFond)
    ) {
        Entete(
            titre = transaction?.reference ?: "Détail",
            onBackClick = { viewModel.navigateTo(Screen.ActivitesRecentes) },
            texteRetour = "Retour"
        )

        if (transaction == null) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(24.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(text = "Transaction introuvable", color = couleurTextePrincipal)
            }
            return
        }

        val isVente = transaction.type == TransactionType.VENTE
        val nombreProduits = transaction.items.size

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
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text(text = "Type", color = couleurTextePrincipal.copy(alpha = 0.7f))
                    Text(
                        text = if (isVente) "Vente" else "Dépense",
                        fontWeight = FontWeight.Bold,
                        color = if (isVente) couleurPrincipale else couleurRouge
                    )
                }
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text(text = "Date", color = couleurTextePrincipal.copy(alpha = 0.7f))
                    Text(text = transaction.date, fontWeight = FontWeight.SemiBold, color = couleurTextePrincipal)
                }
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text(text = "Heure", color = couleurTextePrincipal.copy(alpha = 0.7f))
                    Text(text = transaction.time, fontWeight = FontWeight.SemiBold, color = couleurTextePrincipal)
                }

                if (isVente) {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text(text = "Nombre de produits", color = couleurTextePrincipal.copy(alpha = 0.7f))
                        Text(
                            text = nombreProduits.toString(),
                            fontWeight = FontWeight.Bold,
                            color = couleurTextePrincipal
                        )
                    }
                } else {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text(text = "Motif", color = couleurTextePrincipal.copy(alpha = 0.7f))
                        Text(
                            text = transaction.motif,
                            fontWeight = FontWeight.Bold,
                            color = couleurTextePrincipal,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
            }

            if (isVente && transaction.items.isNotEmpty()) {
                Text(
                    text = "Détail des articles",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = couleurTextePrincipal
                )

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(12.dp))
                        .background(couleurFond)
                        .border(1.dp, couleurBordureChamps, RoundedCornerShape(12.dp))
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    transaction.items.forEach { item ->
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = item.productName,
                                    fontWeight = FontWeight.Bold,
                                    color = couleurTextePrincipal,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                                Text(
                                    text = "${item.quantity} × ${formatMontantDetail(item.unitPrice)}",
                                    fontSize = 13.sp,
                                    color = couleurTextePrincipal.copy(alpha = 0.6f)
                                )
                            }
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = formatMontantDetail(item.totalPrice),
                                fontWeight = FontWeight.Bold,
                                color = couleurPrincipale,
                                maxLines = 1,
                                softWrap = false
                            )
                        }
                    }
                    HorizontalDivider(color = couleurBordureChamps.copy(alpha = 0.5f))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(text = "Total", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = couleurTextePrincipal)
                        Text(
                            text = formatMontantDetail(transaction.amount),
                            fontWeight = FontWeight.Bold,
                            fontSize = 18.sp,
                            color = couleurPrincipale,
                            maxLines = 1,
                            softWrap = false
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.weight(1f))

            OutlinedButton(
                onClick = {
                    viewModel.deleteTransaction(transaction.id)
                    viewModel.navigateTo(Screen.ActivitesRecentes)
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp),
                colors = ButtonDefaults.outlinedButtonColors(contentColor = couleurRouge),
                border = BorderStroke(1.dp, couleurRouge),
                shape = RoundedCornerShape(10.dp)
            ) {
                Text(
                    text = "Supprimer",
                    fontWeight = FontWeight.Bold
                )
            }
            Text(
                text = "Retirée des activités récentes seulement",
                fontSize = 12.sp,
                color = couleurTextePrincipal.copy(alpha = 0.5f),
                modifier = Modifier.align(Alignment.CenterHorizontally)
            )
        }
    }
}