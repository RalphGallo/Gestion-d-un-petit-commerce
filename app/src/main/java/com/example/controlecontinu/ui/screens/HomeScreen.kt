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
import com.example.controlecontinu.ui.Components.CommonComponents.CarteTotal
import com.example.controlecontinu.ui.Components.CommonComponents.CarteTotalCompact
import com.example.controlecontinu.ui.Components.CommonComponents.Entete
import com.example.controlecontinu.ui.Components.HomeComponents.LigneTitreVoirTout
import com.example.controlecontinu.ui.theme.*
import com.example.controlecontinu.viewmodel.CommerceViewModel
import com.example.controlecontinu.viewmodel.Screen
import java.text.DecimalFormat
import java.text.DecimalFormatSymbols
import java.text.NumberFormat
import java.util.Locale

private fun formatMontantHome(amount: Int): String {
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
fun HomeScreen(
    viewModel: CommerceViewModel,
    modifier: Modifier = Modifier
) {
    val lowStockCount = viewModel.lowStockProducts.size
    val recentTransactions = remember(viewModel.transactions) {
        viewModel.transactions
            .filterNot { it.isHiddenFromRecent }
            .take(4)
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(couleurFond)
    ) {
        Entete(
            titre = "CaisseFacile",
            nombreNotifications = lowStockCount,
            onNotificationClick = {
                if (lowStockCount > 0) {
                    viewModel.navigateTo(Screen.StockBas)
                }
            }
        )

        LazyColumn(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),
            contentPadding = PaddingValues(bottom = 24.dp)
        ) {
            // Bénéfice du jour
            item {
                Box(modifier = Modifier.padding(horizontal = 16.dp)) {
                    CarteTotal(
                        total = viewModel.beneficeJour,
                        titre = "Bénéfice du jour",
                        bgCouleur = couleurPrincipale,
                        couleurTitre = couleurFond.copy(alpha = 0.85f),
                        couleurChiffre = couleurFond
                    )
                }
                Spacer(modifier = Modifier.height(12.dp))
            }

            // Total ventes & Total dépenses
            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    CarteTotalCompact(
                        total = viewModel.totalVentesJour,
                        titre = "Total ventes",
                        bgCouleur = couleurFond,
                        couleurTitre = couleurTextePrincipal.copy(alpha = 0.7f),
                        couleurChiffre = couleurPrincipale,
                        modifier = Modifier.weight(1f)
                    )
                    CarteTotalCompact(
                        total = viewModel.totalDepensesJour,
                        titre = "Total dépenses",
                        bgCouleur = couleurFond,
                        couleurTitre = couleurTextePrincipal.copy(alpha = 0.7f),
                        couleurChiffre = couleurRouge,
                        modifier = Modifier.weight(1f)
                    )
                }
                Spacer(modifier = Modifier.height(20.dp))
            }

            // Opérations récentes
            item {
                LigneTitreVoirTout(
                    onVoirToutClick = { viewModel.navigateTo(Screen.ActivitesRecentes) }
                )
                Spacer(modifier = Modifier.height(8.dp))
            }

            items(
                items = recentTransactions,
                key = { it.id }
            ) { tx ->
                val isVente = tx.type == TransactionType.VENTE
                val couleurMontant = if (isVente) couleurPrincipale else couleurRouge
                val signe = if (isVente) "+" else "−"
                val montantFormate = remember(tx.amount) { formatMontantHome(tx.amount) }
                val typeText = if (isVente) "Vente" else "Dépense"

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 5.dp)
                        .clip(RoundedCornerShape(10.dp))
                        .background(couleurFond)
                        .border(1.dp, couleurBordureChamps, RoundedCornerShape(10.dp))
                        .clickable { viewModel.navigateTo(Screen.DetailTransaction(tx.id)) }
                        .padding(14.dp),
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
                            text = "$typeText ${tx.time}",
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