package com.example.offlinecache.ui

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.offlinecache.data.PostRepository
import kotlinx.coroutines.launch

class MainViewModel(
    private val repository: PostRepository
) : ViewModel() {

    private val _state = MutableLiveData<UiState>(UiState.Loading)
    val state: LiveData<UiState> = _state

    fun load() {
        _state.value = UiState.Loading
        viewModelScope.launch {
            try {
                val result = repository.loadPosts()
                _state.value = UiState.Success(result.posts, result.fromCache)
            } catch (e: Exception) {
                _state.value = UiState.Error(e.message ?: "Unknown error")
            }
        }
    }
}
