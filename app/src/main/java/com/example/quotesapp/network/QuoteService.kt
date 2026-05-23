package com.example.quotesapp.network

import com.example.quotesapp.model.Quote
import com.example.quotesapp.model.QuoteResponse
import retrofit2.Response
import retrofit2.http.GET

interface QuoteService {
    @GET("quotes")
    suspend fun getQuotes(): Response<QuoteResponse>
}