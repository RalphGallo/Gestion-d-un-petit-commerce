package com.example.controlecontinu.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.controlecontinu.model.SaleItem
import com.example.controlecontinu.ui.Components.CommonComponents.Bouton
import com.example.controlecontinu.ui.Components.CommonComponents.Entete
import com.example.controlecontinu.ui.theme.*
import com.example.controlecontinu.viewmodel.CommerceViewModel
import java.text.NumberFormat
import java.util.Locale

@Composable
fun VenteScreen(
    viewModel: CommerceViewModel,
    modifier: Modifier = Modifier
) {
    val numberFormat = NumberFormat.getNumberInstance(Locale.FRANCE)
    val quantitiesStr = remember { mutableStateMapOf<String, String>() }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(couleurFond)
    ) {
        Entete(
            titre = "Nouvelle vente"
        )

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
        ) {
            Text(
                text = "Choisir les produits",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = couleurTextePrincipal
            )
            Spacer(modifier = Modifier.height(12.dp))
        }

        LazyColumn(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
            contentPadding = PaddingValues(bottom = 16.dp)
        ) {
            items(viewModel.products) { product ->
                val qtyStr = quantitiesStr[product.id] ?: "0"
                val qty = qtyStr.toIntOrNull() ?: 0

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(10.dp))
                        .background(couleurFond)
                        .border(1.dp, couleurBordureChamps, RoundedCornerShape(10.dp))
                        .padding(14.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = product.name,
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Bold,
                            color = couleurTextePrincipal
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = "${numberFormat.format(product.sellPrice)} F",
                            fontSize = 13.sp,
                            color = couleurPrincipale,
                            fontWeight = FontWeight.SemiBold
                        )
                    }

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        IconButton(
                            onClick = {
                                val current = qty
                                if (current > 0) {
                                    quantitiesStr[product.id] = (current - 1).toString()
                                }
                            },
                            modifier = Modifier
                                .size(36.dp)
                                .background(couleurBordureChamps.copy(alpha = 0.25f), RoundedCornerShape(8.dp))
                        ) {
                            Icon(
                                imageVector = Icons.Default.Remove,
                                contentDescription = "Diminuer",
                                modifier = Modifier.size(18.dp),
                                tint = couleurTextePrincipal
                            )
                        }

                        OutlinedTextField(
                            value = if (qty == 0 && quantitiesStr[product.id] == null) "0" else qtyStr,
                            onValueChange = { newStr ->
                                val filtered = newStr.filter { it.isDigit() }
                                val parsed = filtered.toIntOrNull() ?: 0
                                if (parsed <= product.stockQuantity) {
                                    quantitiesStr[product.id] = filtered
                                } else {
                                    quantitiesStr[product.id] = product.stockQuantity.toString()
                                }
                            },
                            modifier = Modifier
                                .width(60.dp)
                                .height(50.dp),
                            shape = RoundedCornerShape(8.dp),
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                            singleLine = true,
                            textStyle = LocalTextStyle.current.copy(
                                textAlign = TextAlign.Center,
                                fontWeight = FontWeight.Bold,
                                fontSize = 15.sp,
                                color = couleurTextePrincipal
                            ),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = couleurPrincipale,
                                unfocusedBorderColor = couleurBordureChamps,
                                focusedContainerColor = couleurFond,
                                unfocusedContainerColor = couleurFond,
                                focusedTextColor = couleurTextePrincipal,
                                unfocusedTextColor = couleurTextePrincipal
                            )
                        )

                        IconButton(
                            onClick = {
                                val current = qty
                                if (current < product.stockQuantity) {
                                    quantitiesStr[product.id] = (current + 1).toString()
                                }
                            },
                            modifier = Modifier
                                .size(36.dp)
                                .background(couleurPrincipale.copy(alpha = 0.15f), RoundedCornerShape(8.dp))
                        ) {
                            Icon(
                                imageVector = Icons.Default.Add,
                                contentDescription = "Augmenter",
                                modifier = Modifier.size(18.dp),
                                tint = couleurPrincipale
                            )
                        }
                    }
                }
            }
        }

        val totalProductsCount = viewModel.products.sumOf { prod ->
            (quantitiesStr[prod.id] ?: "0").toIntOrNull() ?: 0
        }
        val totalAmount = viewModel.products.sumOf { prod ->
            val q = (quantitiesStr[prod.id] ?: "0").toIntOrNull() ?: 0
            q * prod.sellPrice
        }

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(couleurFond)
                .border(1.dp, couleurBordureChamps, RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp))
                .padding(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Total ($totalProductsCount produits)",
                    fontSize = 16.sp,
                    color = couleurTextePrincipal.copy(alpha = 0.8f)
                )
                Text(
                    text = "${numberFormat.format(totalAmount)} F",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = couleurPrincipale
                )
            }
            Spacer(modifier = Modifier.height(12.dp))
            Bouton(
                text = "Enregistrer la facture",
                enabled = totalProductsCount > 0,
                onClick = {
                    val saleItems = viewModel.products.mapNotNull { prod ->
                        val q = (quantitiesStr[prod.id] ?: "0").toIntOrNull() ?: 0
                        if (q > 0) {
                            SaleItem(
                                productId = prod.id,
                                productName = prod.name,
                                quantity = q,
                                unitPrice = prod.sellPrice
                            )
                        } else null
                    }
                    viewModel.addSale(saleItems)
                }
            )
        }
    }
}
