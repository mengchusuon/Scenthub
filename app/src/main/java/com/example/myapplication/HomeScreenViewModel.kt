package com.example.myapplication

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

// Defines the state for the entire HomeScreen
data class HomeScreenUiState(
    val categories: List<String> = emptyList(),
    val selectedCategory: String = "",
    val popularProducts: List<Product> = emptyList(),
    val newArrivals: List<Product> = emptyList(),
    val allProducts: List<Product> = emptyList(),
)

class HomeScreenViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(HomeScreenUiState())
    val uiState: StateFlow<HomeScreenUiState> = _uiState.asStateFlow()

    init {
        // Load data as soon as the ViewModel is created
        loadData()
    }

    fun onCategorySelected(category: String) {
        _uiState.update { it.copy(selectedCategory = category) }
        // In a real app, you might want to reload products for the selected category here
    }

    private fun loadData() {
        // This replaces the `remember` block in your Composable.
        // In a real app, you'd fetch this from a server or database.
        viewModelScope.launch {
            val categories = listOf("Men Fragrance", "Women Fragrance", "Eau de Toilette (EDT)", "Eau de Parfum (EDP)")
            val products = listOf(
                Product(1, "Giorgio Armani", "Stronger With You", "100 ml", 99.99, R.drawable.stronger),
                Product(2, "Valentino", "Born in Roma", "100 ml", 99.99, R.drawable.valentino),
                Product(3, "Dior", "Sauvage", "100 ml", 99.99, R.drawable.dior),
                Product(4, "Chanel", "Bleu de Chanel", "100 ml", 99.99, R.drawable.chanel),
                Product(5, "Versace", "Eros", "100 ml", 99.99, R.drawable.versache),
                Product(6, "Yves Saint Laurent", "Libre's", "100 ml", 99.99, R.drawable.yves)
            )

            _uiState.value = HomeScreenUiState(
                categories = categories,
                selectedCategory = categories.first(),
                popularProducts = products.shuffled(),
                newArrivals = products.reversed(),
                allProducts = products
            )
        }
    }
}
    