package com.example.controlecontinu.ui.Components.CommonComponents

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.controlecontinu.ui.theme.couleurBordureChamps
import com.example.controlecontinu.ui.theme.couleurFond
import com.example.controlecontinu.ui.theme.couleurPrincipale
import com.example.controlecontinu.ui.theme.couleurRouge
import com.example.controlecontinu.ui.theme.couleurTextePrincipal
import java.text.DecimalFormat
import java.text.DecimalFormatSymbols
import java.text.NumberFormat
import java.util.Locale

private fun formatMontantFrancs(total: Int): String {
    val formatter = NumberFormat.getNumberInstance(Locale.FRANCE).apply {
        isGroupingUsed = true
        if (this is DecimalFormat) {
            decimalFormatSymbols = DecimalFormatSymbols(Locale.FRANCE).apply {
                groupingSeparator = '\u00A0'
            }
        }
    }
    return "${formatter.format(total)}\u00A0F"
}

@Composable
fun CarteTotal(
    total: Int,
    titre: String,
    bgCouleur: Color = MaterialTheme.colorScheme.primary,
    couleurTitre: Color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.85f),
    couleurChiffre: Color = MaterialTheme.colorScheme.onPrimary,
    modifier: Modifier = Modifier
) {
    val montantFormate = remember(total) { formatMontantFrancs(total) }

    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(22.dp),
        color = bgCouleur,
        shadowElevation = 0.dp,
        tonalElevation = 0.dp
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 22.dp)
        ) {
            Text(
                text = titre,
                color = couleurTitre,
                fontSize = 15.sp,
                fontWeight = FontWeight.Normal,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = montantFormate,
                color = couleurChiffre,
                fontSize = 36.sp,
                fontWeight = FontWeight.Bold,
                maxLines = 1,
                softWrap = false,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@Composable
fun CarteTotalCompact(
    total: Int,
    titre: String,
    bgCouleur: Color = couleurFond,
    couleurTitre: Color = couleurTextePrincipal.copy(alpha = 0.7f),
    couleurChiffre: Color = couleurPrincipale,
    modifier: Modifier = Modifier
) {
    val montantFormate = remember(total) { formatMontantFrancs(total) }

    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        color = bgCouleur,
        border = BorderStroke(1.dp, couleurBordureChamps),
        shadowElevation = 1.dp,
        tonalElevation = 0.dp
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 14.dp)
        ) {
            Text(
                text = titre,
                color = couleurTitre,
                fontSize = 13.sp,
                fontWeight = FontWeight.Normal,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = montantFormate,
                color = couleurChiffre,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                maxLines = 1,
                softWrap = false,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@Preview(showBackground = true, backgroundColor = 0xFFF7F9F8)
@Composable
fun CarteTotalPreview() {
    CarteTotal(
        total = 14000,
        titre = "Bénéfice du jour",
        bgCouleur = couleurPrincipale,
        couleurTitre = couleurFond.copy(alpha = 0.85f),
        couleurChiffre = couleurFond,
        modifier = Modifier.padding(16.dp)
    )
}

@Preview(showBackground = true, backgroundColor = 0xFFF7F9F8)
@Composable
fun CarteTotalCompactPreview() {
    CarteTotalCompact(
        total = 23500,
        titre = "Total ventes",
        bgCouleur = couleurFond,
        couleurTitre = couleurTextePrincipal.copy(alpha = 0.7f),
        couleurChiffre = couleurPrincipale,
        modifier = Modifier.padding(16.dp)
    )
}

@Preview(showBackground = true, backgroundColor = 0xFFF7F9F8)
@Composable
fun CarteTotalDepensesPreview() {
    CarteTotalCompact(
        total = 9500,
        titre = "Total dépenses",
        bgCouleur = couleurFond,
        couleurTitre = couleurTextePrincipal.copy(alpha = 0.7f),
        couleurChiffre = couleurRouge,
        modifier = Modifier.padding(16.dp)
    )
}