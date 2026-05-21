package com.example.sampleproject

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.sampleproject.datamanager.ApiService
import com.example.sampleproject.datamanager.ContentModel
import kotlinx.coroutines.launch

class MainViewModel(private val apiService: ApiService) : ViewModel() {

    private val _quote = MutableLiveData<ContentModel?>()
    val quote: LiveData<ContentModel?> = _quote

    init {
        fetchQuote()
    }

    private fun fetchQuote() {
        viewModelScope.launch {
            try {
                val result = apiService.getRandomQuote()
                _quote.value = result.firstOrNull()
            } catch (e: Exception) {
                Log.e("MainViewModel", "Fetch failed: ${e.message}")
            }
        }
    }
}