package com.example.offlinecache.ui

import com.example.offlinecache.data.local.PostEntity

sealed class UiState {
    data object Loading : UiState()
    data class Success(val posts: List<PostEntity>, val fromCache: Boolean) : UiState()
    data class Error(val message: String) : UiState()
}
