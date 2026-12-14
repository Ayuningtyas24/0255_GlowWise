package com.example.a0255_glowwise.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.a0255_glowwise.modeldata.ReviewItem
import com.example.a0255_glowwise.modeldata.ReviewRequest
import com.example.a0255_glowwise.repositori.ReviewRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed class ReviewUiState {
    object Idle : ReviewUiState()
    object Loading : ReviewUiState()
    data class Success(val message: String) : ReviewUiState()
    data class Error(val message: String) : ReviewUiState()
}

class ReviewViewModel(private val repository: ReviewRepository) : ViewModel() {

    private val _reviews = MutableStateFlow<List<ReviewItem>>(emptyList())
    val reviews: StateFlow<List<ReviewItem>> = _reviews.asStateFlow()

    private val _avgRating = MutableStateFlow(0.0)
    val avgRating: StateFlow<Double> = _avgRating.asStateFlow()

    private val _totalReviews = MutableStateFlow(0)
    val totalReviews: StateFlow<Int> = _totalReviews.asStateFlow()

    private val _uiState = MutableStateFlow<ReviewUiState>(ReviewUiState.Idle)
    val uiState: StateFlow<ReviewUiState> = _uiState.asStateFlow()

    fun loadReviews(productId: Int, ratingFilter: Int? = null) {
        viewModelScope.launch {
            _uiState.value = ReviewUiState.Loading
            repository.getReviewsByProduct(productId, rating = ratingFilter).onSuccess { res ->
                _reviews.value = res.data
                _avgRating.value = res.avg_rating
                _totalReviews.value = res.total_reviews
                _uiState.value = ReviewUiState.Idle
            }.onFailure { error ->
                _uiState.value = ReviewUiState.Error(error.message ?: "Gagal memuat ulasan")
            }
        }
    }

    fun createReview(
        productId: Int,
        rating: Int,
        efekKulit: String,
        ulasan: String
    ) {
        if (rating !in 1..5 || ulasan.trim().length < 10) {
            _uiState.value = ReviewUiState.Error("Rating (1-5) dan ulasan minimal 10 karakter wajib diisi")
            return
        }

        viewModelScope.launch {
            _uiState.value = ReviewUiState.Loading
            val request = ReviewRequest(
                product_id = productId,
                rating = rating,
                efek_kulit = if (efekKulit.isBlank()) null else efekKulit.trim(),
                ulasan = ulasan.trim()
            )
            repository.createReview(request).onSuccess { msg ->
                _uiState.value = ReviewUiState.Success(msg)
                loadReviews(productId)
            }.onFailure { error ->
                _uiState.value = ReviewUiState.Error(error.message ?: "Gagal menambahkan ulasan")
            }
        }
    }

    fun deleteReview(id: Int, productId: Int) {
        viewModelScope.launch {
            _uiState.value = ReviewUiState.Loading
            repository.deleteReview(id).onSuccess { msg ->
                _uiState.value = ReviewUiState.Success(msg)
                loadReviews(productId)
            }.onFailure { error ->
                _uiState.value = ReviewUiState.Error(error.message ?: "Gagal menghapus ulasan")
            }
        }
    }
}
