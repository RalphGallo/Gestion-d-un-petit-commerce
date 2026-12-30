package com.example.controlecontinu

import androidx.test.platform.app.InstrumentationRegistry
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.controlecontinu.model.SaleItem
import com.example.controlecontinu.viewmodel.CommerceViewModel
import org.junit.Test
import org.junit.runner.RunWith
import org.junit.Assert.*

@RunWith(AndroidJUnit4::class)
class CommerceViewModelInstrumentedTest {

    @Test
    fun testViewModelInitializationAndSales() {
        val appContext = InstrumentationRegistry.getInstrumentation().targetContext
        val viewModel = CommerceViewModel(appContext.applicationContext as android.app.Application)

        assertNotNull(viewModel.products)
        assertEquals(15, viewModel.products.size)

        val prod = viewModel.products.first()
        val initialStock = prod.stockQuantity
        val saleItems = listOf(
            SaleItem(productId = prod.id, productName = prod.name, quantity = 2, unitPrice = prod.sellPrice)
        )

        viewModel.addSale(saleItems)

        assertEquals(1, viewModel.transactions.size)
        assertEquals(2 * prod.sellPrice, viewModel.totalVentesJour)
        assertEquals(initialStock - 2, viewModel.products.find { it.id == prod.id }?.stockQuantity)
    }

    @Test
    fun testAddExpenseAndProductUpdate() {
        val appContext = InstrumentationRegistry.getInstrumentation().targetContext
        val viewModel = CommerceViewModel(appContext.applicationContext as android.app.Application)

        viewModel.addExpense("Transport", 2000)
        assertEquals(2000, viewModel.totalDepensesJour)
        assertEquals(-2000, viewModel.beneficeJour)

        val prod = viewModel.products.first()
        viewModel.updateProduct(prod.id, "Nouveau Nom", prod.buyPrice, prod.sellPrice, 100)
        assertEquals("Nouveau Nom", viewModel.products.find { it.id == prod.id }?.name)
        assertEquals(100, viewModel.products.find { it.id == prod.id }?.stockQuantity)
    }
}
