package com.example.controlecontinu.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowLeft
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.controlecontinu.model.ReportPeriod
import com.example.controlecontinu.model.TransactionType
import com.example.controlecontinu.ui.Components.CommonComponents.Entete
import com.example.controlecontinu.ui.theme.*
import com.example.controlecontinu.viewmodel.CommerceViewModel
import java.text.NumberFormat
import java.util.Locale

@Composable
fun RapportScreen(
    viewModel: CommerceViewModel,
    modifier: Modifier = Modifier
) {
    val numberFormat = NumberFormat.getNumberInstance(Locale.FRANCE)

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(couleurFond)
    ) {
        Entete(
            titre = "Rapport financier"
        )

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
        ) {
            // Period filter tabs: Jour / Semaine / Mois
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(10.dp))
                    .background(couleurBordureChamps.copy(alpha = 0.2f))
                    .padding(4.dp),
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                ReportPeriod.entries.forEach { period ->
                    val isSelected = viewModel.reportPeriod == period
                    val bg = if (isSelected) couleurPrincipale else Color.Transparent
                    val fg = if (isSelected) Color.White else couleurTextePrincipal

                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .clip(RoundedCornerShape(8.dp))
                            .background(bg)
                            .clickable { viewModel.reportPeriod = period }
                            .padding(vertical = 10.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = when (period) {
                                ReportPeriod.JOUR -> "Jour"
                                ReportPeriod.SEMAINE -> "Semaine"
                                ReportPeriod.MOIS -> "Mois"
                            },
                            color = fg,
                            fontWeight = FontWeight.Bold,
                            fontSize = 14.sp
                        )
                    }
                }
            }

            // If JOUR is selected, show custom date selector to choose any day
            if (viewModel.reportPeriod == ReportPeriod.JOUR) {
                Spacer(modifier = Modifier.height(12.dp))
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(10.dp))
                        .background(couleurFond)
                        .border(1.dp, couleurBordureChamps, RoundedCornerShape(10.dp))
                        .padding(horizontal = 12.dp, vertical = 8.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(
                        onClick = { viewModel.changeReportDate(-1) },
                        modifier = Modifier.size(36.dp)
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.KeyboardArrowLeft,
                            contentDescription = "Jour précédent",
                            tint = couleurPrincipale
                        )
                    }

                    Text(
                        text = viewModel.selectedReportDate,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = couleurTextePrincipal
                    )

                    IconButton(
                        onClick = { viewModel.changeReportDate(1) },
                        modifier = Modifier.size(36.dp)
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                            contentDescription = "Jour suivant",
                            tint = couleurPrincipale
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Summary financial card
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(12.dp))
                    .background(couleurFond)
                    .border(1.dp, couleurBordureChamps, RoundedCornerShape(12.dp))
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(text = "Ventes", color = couleurTextePrincipal.copy(alpha = 0.7f), fontSize = 15.sp)
                    Text(text = "${numberFormat.format(viewModel.totalVentesPeriod)} F", color = couleurPrincipale, fontWeight = FontWeight.Bold, fontSize = 15.sp)
                }
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(text = "Dépenses", color = couleurTextePrincipal.copy(alpha = 0.7f), fontSize = 15.sp)
                    Text(text = "${numberFormat.format(viewModel.totalDepensesPeriod)} F", color = couleurRouge, fontWeight = FontWeight.Bold, fontSize = 15.sp)
                }
                HorizontalDivider(color = couleurBordureChamps.copy(alpha = 0.5f))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(text = "Bénéfice", color = couleurTextePrincipal, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                    Text(text = "${numberFormat.format(viewModel.beneficePeriod)} F", color = couleurPrincipale, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                }
            }
            Spacer(modifier = Modifier.height(16.dp))
        }

        val periodTransactions = viewModel.filteredTransactionsForPeriod

        LazyColumn(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
            contentPadding = PaddingValues(bottom = 24.dp)
        ) {
            item {
                Text(
                    text = "Factures (aperçu)",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = couleurTextePrincipal,
                    modifier = Modifier.padding(vertical = 4.dp)
                )
            }

            val factures = periodTransactions.filter { it.type == TransactionType.VENTE }
            if (factures.isEmpty()) {
                item {
                    Text(
                        text = "Aucune facture pour cette période",
                        fontSize = 13.sp,
                        color = couleurTextePrincipal.copy(alpha = 0.5f),
                        modifier = Modifier.padding(vertical = 8.dp)
                    )
                }
            } else {
                items(factures) { tx ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(8.dp))
                            .background(couleurFond)
                            .border(1.dp, couleurBordureChamps.copy(alpha = 0.6f), RoundedCornerShape(8.dp))
                            .padding(12.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(text = tx.reference, fontWeight = FontWeight.SemiBold, color = couleurTextePrincipal)
                        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                            Text(text = tx.date, color = couleurTextePrincipal.copy(alpha = 0.6f), fontSize = 13.sp)
                            Text(text = "${numberFormat.format(tx.amount)} F", fontWeight = FontWeight.Bold, color = couleurPrincipale)
                        }
                    }
                }
            }

            item {
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "Dépenses (aperçu)",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = couleurTextePrincipal,
                    modifier = Modifier.padding(vertical = 4.dp)
                )
            }

            val depenses = periodTransactions.filter { it.type == TransactionType.DEPENSE }
            if (depenses.isEmpty()) {
                item {
                    Text(
                        text = "Aucune dépense pour cette période",
                        fontSize = 13.sp,
                        color = couleurTextePrincipal.copy(alpha = 0.5f),
                        modifier = Modifier.padding(vertical = 8.dp)
                    )
                }
            } else {
                items(depenses) { tx ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(8.dp))
                            .background(couleurFond)
                            .border(1.dp, couleurBordureChamps.copy(alpha = 0.6f), RoundedCornerShape(8.dp))
                            .padding(12.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(text = tx.reference, fontWeight = FontWeight.SemiBold, color = couleurTextePrincipal)
                        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                            Text(text = tx.date, color = couleurTextePrincipal.copy(alpha = 0.6f), fontSize = 13.sp)
                            Text(text = "${numberFormat.format(tx.amount)} F", fontWeight = FontWeight.Bold, color = couleurRouge)
                        }
                    }
                }
            }
        }
    }
}
