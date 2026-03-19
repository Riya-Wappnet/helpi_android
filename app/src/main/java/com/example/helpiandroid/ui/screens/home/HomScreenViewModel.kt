package com.example.helpiandroid.ui.screens.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class HomeUiState(
    val isLoading: Boolean = false,
    val bannersLoading: Boolean = false,
    val categoriesLoading: Boolean = false,
    val servicesLoading: Boolean = false,
    val banners: List<BannerItem> = emptyList(),
    val categories: List<CategoryItem> = emptyList(),
    val services: List<ServiceItem> = emptyList(),
    val error: String? = null
)

class HomeViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    init {
        loadHomeData()
    }

    private fun loadHomeData() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, error = null)
            try {
                delay(5000L) // TODO: remove when real API is ready

                // Each can be replaced with real API calls independently
                val banners = fetchBanners()
                val categories = fetchCategories()
                val services = fetchServices()

                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    banners = banners,
                    categories = categories,
                    services = services
                )
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    error = e.message ?: "Something went wrong"
                )
            }
        }
    }

    // ── Each function will be replaced with real repo call later ─────────────

    private suspend fun fetchBanners(): List<BannerItem> {
        // TODO: return repository.getBanners()
        return dummyBanners
    }

    private suspend fun fetchCategories(): List<CategoryItem> {
        // TODO: return repository.getCategories()
        return dummyCategories
    }

    private suspend fun fetchServices(): List<ServiceItem> {
        // TODO: return repository.getServices()
        return dummyServices
    }

    // ── Public actions ────────────────────────────────────────────────────────

    fun retry() {
        loadHomeData()
    }

    fun refreshServices() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(servicesLoading = true)
            try {
                val services = fetchServices()
                _uiState.value = _uiState.value.copy(
                    servicesLoading = false,
                    services = services
                )
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    servicesLoading = false,
                    error = e.message ?: "Failed to refresh services"
                )
            }
        }
    }
}