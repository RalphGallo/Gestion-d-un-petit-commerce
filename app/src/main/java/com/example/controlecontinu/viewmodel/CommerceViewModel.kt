package com.example.controlecontinu.viewmodel

import android.app.Application
import android.content.Context
import android.content.SharedPreferences
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.controlecontinu.model.*
import org.json.JSONArray
import org.json.JSONObject
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

sealed class Screen {
    object Home : Screen()
    object Vente : Screen()
    object Depense : Screen()
    object Stock : Screen()
    object Rapport : Screen()
    object ActivitesRecentes : Screen()
    data class DetailTransaction(val transactionId: String) : Screen()
    data class RechargerStock(val productId: String) : Screen()
    object AjouterProduit : Screen()
    data class ModifierProduit(val productId: String) : Screen()
    object StockBas : Screen()
}

class CommerceViewModel : ViewModel {
    private val prefs: SharedPreferences?

    constructor(application: Application) : super() {
        this.prefs = try {
            application.getSharedPreferences("caisse_facile_storage", Context.MODE_PRIVATE)
        } catch (_: Exception) {
            null
        }
    }

    constructor() : super() {
        this.prefs = null
    }

    var currentTab by mutableStateOf(0)
        private set

    var currentScreen by mutableStateOf<Screen>(Screen.Home)
        private set

    var reportPeriod by mutableStateOf(ReportPeriod.JOUR)

    var selectedReportDate by mutableStateOf(SimpleDateFormat("dd/MM/yyyy", Locale.FRANCE).format(Date()))
        private set

    var products by mutableStateOf(loadProducts())
        private set

    var transactions by mutableStateOf(loadTransactions())
        private set

    var notifications by mutableStateOf(loadNotifications())
        private set

    fun changeReportDate(daysOffset: Int) {
        try {
            val sdf = SimpleDateFormat("dd/MM/yyyy", Locale.FRANCE)
            val date = sdf.parse(selectedReportDate) ?: Date()
            val cal = Calendar.getInstance()
            cal.time = date
            cal.add(Calendar.DAY_OF_MONTH, daysOffset)
            selectedReportDate = sdf.format(cal.time)
        } catch (_: Exception) {
            // fallback
        }
    }

    val filteredTransactionsForPeriod: List<Transaction>
        get() {
            return when (reportPeriod) {
                ReportPeriod.JOUR -> transactions.filter { it.date == selectedReportDate }
                ReportPeriod.SEMAINE -> transactions
                ReportPeriod.MOIS -> {
                    try {
                        val parts = selectedReportDate.split("/")
                        if (parts.size == 3) {
                            val targetMonth = parts[1]
                            val targetYear = parts[2]
                            transactions.filter { tx ->
                                val txParts = tx.date.split("/")
                                txParts.size == 3 && txParts[1] == targetMonth && txParts[2] == targetYear
                            }
                        } else transactions
                    } catch (_: Exception) {
                        transactions
                    }
                }
            }
        }

    val totalVentesPeriod: Int
        get() = filteredTransactionsForPeriod.filter { it.type == TransactionType.VENTE }.sumOf { it.amount }

    val totalDepensesPeriod: Int
        get() = filteredTransactionsForPeriod.filter { it.type == TransactionType.DEPENSE }.sumOf { it.amount }

    val beneficePeriod: Int
        get() = totalVentesPeriod - totalDepensesPeriod

    val todayDateStr: String
        get() = SimpleDateFormat("dd/MM/yyyy", Locale.FRANCE).format(Date())

    val totalVentesJour: Int
        get() {
            val txs = transactions.filter { it.type == TransactionType.VENTE && it.date == todayDateStr }
            return txs.sumOf { it.amount }
        }

    val totalDepensesJour: Int
        get() {
            val txs = transactions.filter { it.type == TransactionType.DEPENSE && it.date == todayDateStr }
            return txs.sumOf { it.amount }
        }

    val beneficeJour: Int
        get() = totalVentesJour - totalDepensesJour

    val lowStockProducts: List<Product>
        get() = products.filter { it.isStockLow }

    fun navigateToTab(tabIndex: Int) {
        currentTab = tabIndex
        currentScreen = when (tabIndex) {
            0 -> Screen.Home
            1 -> Screen.Vente
            2 -> Screen.Depense
            3 -> Screen.Stock
            4 -> Screen.Rapport
            else -> Screen.Home
        }
    }

    fun navigateTo(screen: Screen) {
        currentScreen = screen
    }

    fun addSale(cartItems: List<SaleItem>) {
        if (cartItems.isEmpty()) return
        val totalAmount = cartItems.sumOf { it.totalPrice }
        val newInvoiceNumber = "F-000" + (transactions.count { it.type == TransactionType.VENTE } + 1)
        val dateFormat = SimpleDateFormat("dd/MM/yyyy", Locale.FRANCE)
        val timeFormat = SimpleDateFormat("HH:mm", Locale.FRANCE)
        val now = Date()

        val newTransaction = Transaction(
            id = "t_" + System.currentTimeMillis(),
            reference = "Facture $newInvoiceNumber",
            type = TransactionType.VENTE,
            date = dateFormat.format(now),
            time = timeFormat.format(now),
            amount = totalAmount,
            items = cartItems
        )

        val updatedProducts = products.map { prod ->
            val cartItem = cartItems.find { it.productId == prod.id }
            if (cartItem != null) {
                prod.copy(stockQuantity = maxOf(0, prod.stockQuantity - cartItem.quantity))
            } else {
                prod
            }
        }
        products = updatedProducts
        transactions = listOf(newTransaction) + transactions

        notifications = listOf(
            NotificationItem(
                id = "n_" + System.currentTimeMillis(),
                title = "Nouvelle Vente",
                message = "Facture $newInvoiceNumber enregistrée pour $totalAmount F.",
                time = timeFormat.format(now)
            )
        ) + notifications

        saveData()
        currentScreen = Screen.Home
        currentTab = 0
    }

    fun addExpense(motif: String, amount: Int) {
        if (motif.isBlank() || amount <= 0) return
        val dateFormat = SimpleDateFormat("dd/MM/yyyy", Locale.FRANCE)
        val timeFormat = SimpleDateFormat("HH:mm", Locale.FRANCE)
        val now = Date()

        val newTransaction = Transaction(
            id = "t_dep_" + System.currentTimeMillis(),
            reference = motif,
            type = TransactionType.DEPENSE,
            date = dateFormat.format(now),
            time = timeFormat.format(now),
            amount = amount,
            motif = motif
        )

        transactions = listOf(newTransaction) + transactions
        saveData()
        currentScreen = Screen.Home
        currentTab = 0
    }

    fun addProduct(name: String, buyPrice: Int, sellPrice: Int, initialStock: Int) {
        if (name.isBlank()) return
        val newProduct = Product(
            id = "p_" + System.currentTimeMillis(),
            name = name,
            buyPrice = buyPrice,
            sellPrice = sellPrice,
            stockQuantity = initialStock,
            minStockThreshold = 3
        )
        products = products + newProduct
        saveData()
        currentScreen = Screen.Stock
        currentTab = 3
    }

    fun updateProduct(productId: String, name: String, buyPrice: Int, sellPrice: Int, stockQuantity: Int) {
        products = products.map { prod ->
            if (prod.id == productId) {
                prod.copy(name = name, buyPrice = buyPrice, sellPrice = sellPrice, stockQuantity = stockQuantity)
            } else {
                prod
            }
        }
        saveData()
        currentScreen = Screen.Stock
        currentTab = 3
    }

    fun deleteProduct(productId: String) {
        products = products.filter { it.id != productId }
        saveData()
        currentScreen = Screen.Stock
        currentTab = 3
    }

    fun restockProduct(productId: String, quantityToAdd: Int) {
        if (quantityToAdd <= 0) return
        products = products.map { prod ->
            if (prod.id == productId) {
                prod.copy(stockQuantity = prod.stockQuantity + quantityToAdd)
            } else {
                prod
            }
        }
        saveData()
        currentScreen = Screen.Stock
        currentTab = 3
    }

    fun deleteTransaction(transactionId: String) {
        transactions = transactions.filter { it.id != transactionId }
        saveData()
        currentScreen = Screen.Home
        currentTab = 0
    }

    // --- JSON Persistence implementation ---

    private fun saveData() {
        val pRef = prefs ?: return
        val prodArray = JSONArray()
        for (p in products) {
            val obj = JSONObject().apply {
                put("id", p.id)
                put("name", p.name)
                put("buyPrice", p.buyPrice)
                put("sellPrice", p.sellPrice)
                put("stockQuantity", p.stockQuantity)
                put("minStockThreshold", p.minStockThreshold)
            }
            prodArray.put(obj)
        }

        val txArray = JSONArray()
        for (t in transactions) {
            val obj = JSONObject().apply {
                put("id", t.id)
                put("reference", t.reference)
                put("type", t.type.name)
                put("date", t.date)
                put("time", t.time)
                put("amount", t.amount)
                put("motif", t.motif)
                val itemsArr = JSONArray()
                for (item in t.items) {
                    val itemObj = JSONObject().apply {
                        put("productId", item.productId)
                        put("productName", item.productName)
                        put("quantity", item.quantity)
                        put("unitPrice", item.unitPrice)
                    }
                    itemsArr.put(itemObj)
                }
                put("items", itemsArr)
            }
            txArray.put(obj)
        }

        val notifArray = JSONArray()
        for (n in notifications) {
            val obj = JSONObject().apply {
                put("id", n.id)
                put("title", n.title)
                put("message", n.message)
                put("time", n.time)
                put("isRead", n.isRead)
            }
            notifArray.put(obj)
        }

        pRef.edit().apply {
            putString("products_json", prodArray.toString())
            putString("transactions_json", txArray.toString())
            putString("notifications_json", notifArray.toString())
            apply()
        }
    }

    private fun loadProducts(): List<Product> {
        val pRef = prefs ?: return defaultProducts()
        val jsonStr = pRef.getString("products_json", null) ?: return defaultProducts()
        return try {
            val arr = JSONArray(jsonStr)
            val list = mutableListOf<Product>()
            for (i in 0 until arr.length()) {
                val obj = arr.getJSONObject(i)
                list.add(
                    Product(
                        id = obj.getString("id"),
                        name = obj.getString("name"),
                        buyPrice = obj.getInt("buyPrice"),
                        sellPrice = obj.getInt("sellPrice"),
                        stockQuantity = obj.getInt("stockQuantity"),
                        minStockThreshold = obj.optInt("minStockThreshold", 3)
                    )
                )
            }
            list
        } catch (_: Exception) {
            defaultProducts()
        }
    }

    private fun loadTransactions(): List<Transaction> {
        val pRef = prefs ?: return emptyList()
        val jsonStr = pRef.getString("transactions_json", null) ?: return emptyList()
        return try {
            val arr = JSONArray(jsonStr)
            val list = mutableListOf<Transaction>()
            for (i in 0 until arr.length()) {
                val obj = arr.getJSONObject(i)
                val itemsArr = obj.optJSONArray("items") ?: JSONArray()
                val itemsList = mutableListOf<SaleItem>()
                for (j in 0 until itemsArr.length()) {
                    val itemObj = itemsArr.getJSONObject(j)
                    itemsList.add(
                        SaleItem(
                            productId = itemObj.getString("productId"),
                            productName = itemObj.getString("productName"),
                            quantity = itemObj.getInt("quantity"),
                            unitPrice = itemObj.getInt("unitPrice")
                        )
                    )
                }
                list.add(
                    Transaction(
                        id = obj.getString("id"),
                        reference = obj.getString("reference"),
                        type = TransactionType.valueOf(obj.getString("type")),
                        date = obj.getString("date"),
                        time = obj.getString("time"),
                        amount = obj.getInt("amount"),
                        motif = obj.optString("motif", ""),
                        items = itemsList
                    )
                )
            }
            list
        } catch (_: Exception) {
            emptyList()
        }
    }

    private fun loadNotifications(): List<NotificationItem> {
        val pRef = prefs ?: return emptyList()
        val jsonStr = pRef.getString("notifications_json", null) ?: return emptyList()
        return try {
            val arr = JSONArray(jsonStr)
            val list = mutableListOf<NotificationItem>()
            for (i in 0 until arr.length()) {
                val obj = arr.getJSONObject(i)
                list.add(
                    NotificationItem(
                        id = obj.getString("id"),
                        title = obj.getString("title"),
                        message = obj.getString("message"),
                        time = obj.getString("time"),
                        isRead = obj.getBoolean("isRead")
                    )
                )
            }
            list
        } catch (_: Exception) {
            emptyList()
        }
    }

    private fun defaultProducts(): List<Product> {
        return listOf(
            Product(id = "p1", name = "Savon", buyPrice = 350, sellPrice = 500, stockQuantity = 40, minStockThreshold = 5),
            Product(id = "p2", name = "Sucre (kg)", buyPrice = 500, sellPrice = 750, stockQuantity = 2, minStockThreshold = 3),
            Product(id = "p3", name = "Huile (litre)", buyPrice = 1200, sellPrice = 1500, stockQuantity = 3, minStockThreshold = 3),
            Product(id = "p4", name = "Riz (sac)", buyPrice = 10000, sellPrice = 12000, stockQuantity = 12, minStockThreshold = 5),
            Product(id = "p5", name = "Lait (boîte)", buyPrice = 800, sellPrice = 1000, stockQuantity = 25, minStockThreshold = 5),
            Product(id = "p6", name = "Farine (kg)", buyPrice = 600, sellPrice = 800, stockQuantity = 18, minStockThreshold = 4),
            Product(id = "p7", name = "Tomates (kg)", buyPrice = 700, sellPrice = 1000, stockQuantity = 4, minStockThreshold = 5),
            Product(id = "p8", name = "Oignons (kg)", buyPrice = 600, sellPrice = 900, stockQuantity = 15, minStockThreshold = 5),
            Product(id = "p9", name = "Spaghetti (paquet)", buyPrice = 400, sellPrice = 600, stockQuantity = 30, minStockThreshold = 6),
            Product(id = "p10", name = "Boîte de sardine", buyPrice = 450, sellPrice = 600, stockQuantity = 2, minStockThreshold = 5),
            Product(id = "p11", name = "Thé (boîte)", buyPrice = 1200, sellPrice = 1500, stockQuantity = 10, minStockThreshold = 3),
            Product(id = "p12", name = "Café (sachet)", buyPrice = 1500, sellPrice = 1800, stockQuantity = 8, minStockThreshold = 3),
            Product(id = "p13", name = "Eau minérale (pack)", buyPrice = 1200, sellPrice = 1500, stockQuantity = 20, minStockThreshold = 5),
            Product(id = "p14", name = "Biscuits (paquet)", buyPrice = 200, sellPrice = 350, stockQuantity = 50, minStockThreshold = 10),
            Product(id = "p15", name = "Savon en poudre", buyPrice = 900, sellPrice = 1200, stockQuantity = 14, minStockThreshold = 4)
        )
    }
}
