package com.example.controlecontinu.ui.Components.CommonComponents

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Inventory2
import androidx.compose.material.icons.filled.PieChart
import androidx.compose.material.icons.filled.RemoveCircle
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.controlecontinu.ui.theme.couleurFond
import com.example.controlecontinu.ui.theme.couleurPrincipale
import com.example.controlecontinu.ui.theme.couleurTextePrincipal

data class NavItem(
    val title: String,
    val icon: ImageVector
)

private val DefaultNavItems = listOf(
    NavItem("Accueil", Icons.Default.Home),
    NavItem("Vente", Icons.Default.ShoppingCart),
    NavItem("Dépense", Icons.Default.RemoveCircle),
    NavItem("Stock", Icons.Default.Inventory2),
    NavItem("Rapport", Icons.Default.PieChart)
)

@Composable
fun BarreNavigation(
    selectedTabIndex: Int,
    onTabSelected: (Int) -> Unit,
    modifier: Modifier = Modifier,
    items: List<NavItem> = DefaultNavItems
) {
    NavigationBar(
        modifier = modifier,
        containerColor = couleurFond,
        tonalElevation = 8.dp
    ) {
        items.forEachIndexed { index, item ->
            val isSelected = selectedTabIndex == index
            NavigationBarItem(
                selected = isSelected,
                onClick = { onTabSelected(index) },
                icon = {
                    Icon(
                        imageVector = item.icon,
                        contentDescription = item.title
                    )
                },
                label = {
                    Text(
                        text = item.title,
                        maxLines = 1,
                        softWrap = false,
                        overflow = TextOverflow.Ellipsis
                    )
                },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = couleurPrincipale,
                    selectedTextColor = couleurPrincipale,
                    unselectedIconColor = couleurTextePrincipal.copy(alpha = 0.6f),
                    unselectedTextColor = couleurTextePrincipal.copy(alpha = 0.6f),
                    indicatorColor = couleurPrincipale.copy(alpha = 0.15f)
                )
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun BarreNavigationPreview() {
    BarreNavigation(
        selectedTabIndex = 0,
        onTabSelected = {}
    )
}