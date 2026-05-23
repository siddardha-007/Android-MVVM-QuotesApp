package com.example.quotesapp.viewmodel

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.quotesapp.model.Quote
import com.example.quotesapp.repository.QuotesRepository
import kotlinx.coroutines.launch

class QuotesViewModel: ViewModel() {
    private val quotesRepository = QuotesRepository()

    private val quotesLiveData = MutableLiveData<List<Quote>>()

    val quotes: LiveData<List<Quote>> = quotesLiveData

    init {
        getQuotes()
    }

    fun getQuotes() {
        viewModelScope.launch {
            try {
                val response = quotesRepository.getQuotes()
                if (response.isSuccessful) {
                    quotesLiveData.postValue(response.body()?.quotes)
                }
            } catch (e: Exception) {
                Log.e("API_ERROR",e.message.toString())
            }
        }
    }




}