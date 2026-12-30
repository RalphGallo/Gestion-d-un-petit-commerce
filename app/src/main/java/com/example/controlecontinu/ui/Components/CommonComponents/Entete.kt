package com.example.controlecontinu.ui.Components.CommonComponents

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.outlined.Notifications
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.controlecontinu.ui.theme.couleurFond
import com.example.controlecontinu.ui.theme.couleurPrincipale
import com.example.controlecontinu.ui.theme.couleurRouge
import com.example.controlecontinu.ui.theme.couleurTextePrincipal

@Composable
fun Entete(
    titre: String,
    modifier: Modifier = Modifier,
    onBackClick: (() -> Unit)? = null, // Facultatif : si null, pas de bouton retour
    texteRetour: String = "Retour", // "Accueil", "Retour", "Stock"
    nombreNotifications: Int = 0,
    onNotificationClick: (() -> Unit)? = null // Facultatif : si null, pas de cloche
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 16.dp)
    ) {
        val afficherRetour = onBackClick != null
        val afficherNotif = onNotificationClick != null

        if (afficherRetour) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Start,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    modifier = Modifier
                        .clip(RoundedCornerShape(10.dp))
                        .background(couleurFond)
                        .border(1.dp, couleurPrincipale, RoundedCornerShape(10.dp))
                        .clickable { onBackClick?.invoke() }
                        .padding(horizontal = 12.dp, vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Retour",
                        tint = couleurPrincipale,
                        modifier = Modifier.size(18.dp)
                    )
                    Text(
                        text = texteRetour,
                        color = couleurPrincipale,
                        fontWeight = FontWeight.Bold,
                        fontSize = 14.sp,
                        maxLines = 1,
                        softWrap = false
                    )
                }
            }
            Spacer(modifier = Modifier.height(14.dp))
            Text(
                text = titre,
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold,
                color = couleurTextePrincipal,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
        } else if (afficherNotif) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = titre,
                    fontSize = 26.sp,
                    fontWeight = FontWeight.Bold,
                    color = couleurTextePrincipal,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.weight(1f)
                )
                Spacer(modifier = Modifier.width(8.dp))
                IconeNotificationAvecBadge(
                    count = nombreNotifications,
                    onClick = { onNotificationClick?.invoke() }
                )
            }
        } else {
            Text(
                text = titre,
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold,
                color = couleurTextePrincipal,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@Composable
private fun IconeNotificationAvecBadge(
    count: Int,
    onClick: () -> Unit
) {
    Box(
        modifier = Modifier.size(48.dp),
        contentAlignment = Alignment.Center
    ) {
        Box(
            modifier = Modifier
                .size(44.dp)
                .clip(RoundedCornerShape(10.dp))
                .background(couleurFond)
                .border(1.dp, couleurPrincipale, RoundedCornerShape(10.dp))
                .clickable { onClick() },
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.Outlined.Notifications,
                contentDescription = if (count > 0) "Notifications, $count non lues" else "Notifications",
                tint = couleurPrincipale,
                modifier = Modifier.size(24.dp)
            )
        }

        if (count > 0) {
            val texteBadge = if (count > 99) "99+" else count.toString()
            Box(
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .offset(x = 2.dp, y = (-2).dp)
                    .background(couleurRouge, CircleShape)
                    .border(1.5.dp, couleurFond, CircleShape)
                    .padding(horizontal = 5.dp, vertical = 1.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = texteBadge,
                    color = Color.White,
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Bold,
                    maxLines = 1,
                    softWrap = false
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun EnteteAccueilPreview() {
    Entete(
        titre = "Mon cahier",
        nombreNotifications = 2,
        onNotificationClick = {}
    )
}

@Preview(showBackground = true)
@Composable
fun EnteteRetourPreview() {
    Entete(
        titre = "Nouvelle vente",
        onBackClick = {},
        texteRetour = "Accueil"
    )
}