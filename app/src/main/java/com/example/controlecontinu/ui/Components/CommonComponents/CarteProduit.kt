package com.example.controlecontinu.ui.Components.CommonComponents

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.controlecontinu.model.Product
import com.example.controlecontinu.ui.theme.couleurBordureChamps
import com.example.controlecontinu.ui.theme.couleurFond
import com.example.controlecontinu.ui.theme.couleurPrincipale
import com.example.controlecontinu.ui.theme.couleurRouge
import com.example.controlecontinu.ui.theme.couleurTextePrincipal

@Composable
fun CarteProduitStock(
    product: Product,
    onRechargerClick: () -> Unit,
    onEditClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(10.dp))
            .background(couleurFond)
            .border(1.dp, couleurBordureChamps, RoundedCornerShape(10.dp))
            .clickable { onEditClick() }
            .padding(16.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(
            modifier = Modifier.weight(1f)
        ) {
            Text(
                text = product.name,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = couleurTextePrincipal,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Spacer(modifier = Modifier.height(6.dp))
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "${product.stockQuantity} en stock",
                    fontSize = 13.sp,
                    color = couleurTextePrincipal.copy(alpha = 0.7f),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                if (product.isStockLow) {
                    Spacer(modifier = Modifier.width(8.dp))
                    Surface(
                        color = couleurRouge.copy(alpha = 0.12f),
                        shape = RoundedCornerShape(6.dp)
                    ) {
                        Text(
                            text = "stock bas",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = couleurRouge,
                            maxLines = 1,
                            softWrap = false,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.width(12.dp))

        OutlinedButton(
            onClick = onRechargerClick,
            shape = RoundedCornerShape(8.dp),
            colors = ButtonDefaults.outlinedButtonColors(
                contentColor = couleurPrincipale
            ),
            border = BorderStroke(1.dp, couleurPrincipale)
        ) {
            Text(
                text = "Recharger",
                fontWeight = FontWeight.SemiBold,
                maxLines = 1,
                softWrap = false
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun CarteProduitStockPreview() {
    CarteProduitStock(
        product = Product(
            id = "1",
            name = "Huile (litre)",
            buyPrice = 1200,
            sellPrice = 1500,
            stockQuantity = 3,
            minStockThreshold = 3
        ),
        onRechargerClick = {},
        onEditClick = {}
    )
}
