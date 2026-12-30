package com.example.controlecontinu.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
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

private fun formatMontant(amount: Int): String {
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
fun ActivitesRecentesScreen(
    viewModel: CommerceViewModel,
    modifier: Modifier = Modifier
) {
    val transactionsVisibles = remember(viewModel.transactions) {
        viewModel.transactions.filterNot { it.isHiddenFromRecent }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(couleurFond)
    ) {
        Entete(
            titre = "Activités récentes",
            onBackClick = { viewModel.navigateToTab(0) },
            texteRetour = "Accueil"
        )

        if (transactionsVisibles.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .padding(24.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "Aucune activité récente",
                    fontSize = 15.sp,
                    color = couleurTextePrincipal.copy(alpha = 0.6f)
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
                items(
                    items = transactionsVisibles,
                    key = { it.id }
                ) { tx ->
                    val isVente = tx.type == TransactionType.VENTE
                    val couleurMontant = if (isVente) couleurPrincipale else couleurRouge
                    val signe = if (isVente) "+" else "−"
                    val montantFormate = remember(tx.amount) { formatMontant(tx.amount) }
                    val typeText = if (isVente) "Vente" else "Dépense"

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(10.dp))
                            .background(couleurFond)
                            .border(1.dp, couleurBordureChamps, RoundedCornerShape(10.dp))
                            .clickable { viewModel.navigateTo(Screen.DetailTransaction(tx.id)) }
                            .padding(16.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = tx.reference,
                                fontSize = 15.sp,
                                fontWeight = FontWeight.Bold,
                                color = couleurTextePrincipal,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(
                                text = "$typeText · ${tx.date} ${tx.time}",
                                fontSize = 13.sp,
                                color = couleurTextePrincipal.copy(alpha = 0.6f),
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }

                        Spacer(modifier = Modifier.width(8.dp))

                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Text(
                                text = "$signe $montantFormate",
                                fontSize = 15.sp,
                                fontWeight = FontWeight.Bold,
                                color = couleurMontant,
                                maxLines = 1,
                                softWrap = false
                            )
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                                contentDescription = "Détail",
                                tint = couleurTextePrincipal.copy(alpha = 0.5f)
                            )
                        }
                    }
                }
            }
        }
    }
}