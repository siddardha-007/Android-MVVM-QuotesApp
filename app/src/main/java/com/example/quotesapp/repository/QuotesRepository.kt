package com.example.quotesapp.repository

import com.example.quotesapp.model.QuoteResponse
import com.example.quotesapp.network.RetrofitInstance
import retrofit2.Response

class QuotesRepository {
    suspend fun getQuotes(): Response<QuoteResponse> {
        return RetrofitInstance.api.getQuotes()
    }
}