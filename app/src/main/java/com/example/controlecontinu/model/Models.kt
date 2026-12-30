package com.example.controlecontinu.model

enum class TransactionType {
    VENTE,
    DEPENSE
}

enum class ReportPeriod {
    JOUR,
    SEMAINE,
    MOIS
}

data class Product(
    val id: String,
    val name: String,
    val buyPrice: Int,
    val sellPrice: Int,
    val stockQuantity: Int,
    val minStockThreshold: Int = 3
) {
    val isStockLow: Boolean
        get() = stockQuantity <= minStockThreshold
}

data class SaleItem(
    val productId: String,
    val productName: String,
    val quantity: Int,
    val unitPrice: Int
) {
    val totalPrice: Int
        get() = quantity * unitPrice
}

data class Transaction(
    val id: String,
    val reference: String, // ex: "F-0003" ou "Transport"
    val type: TransactionType,
    val date: String, // ex: "22/12/2026"
    val time: String, // ex: "15:20"
    val amount: Int,
    val items: List<SaleItem> = emptyList(), // Pour VENTE
    val motif: String = "", // Pour DEPENSE
    val isHiddenFromRecent: Boolean = false // Pour "Retirée des activités récentes seulement"
) {
    val productCount: Int
        get() = items.size
}

data class NotificationItem(
    val id: String,
    val title: String,
    val message: String,
    val time: String,
    val isRead: Boolean = false
)