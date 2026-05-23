package com.example.quotesapp.view

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.quotesapp.R
import com.example.quotesapp.model.Quote

class QuotesAdapter(private var quotes: List<Quote>) : RecyclerView.Adapter<QuotesAdapter.QuoteViewHolder>() {

    inner class QuoteViewHolder(itemView: View): RecyclerView.ViewHolder(itemView){
        val id = itemView.findViewById<TextView>(R.id.tvNumber)
        val quote = itemView.findViewById<TextView>(R.id.tvQuote)
        val author = itemView.findViewById<TextView>(R.id.tvAuthor)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): QuoteViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.quote_item,parent,false)
        return QuoteViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: QuoteViewHolder,
        position: Int
    ) {
        val current = quotes[position]
        holder.id.text = "Quote #${current.id}"
        holder.quote.text = current.quote
        holder.author.text = "- ${current.author}"
    }

    override fun getItemCount(): Int {
        return quotes.size
    }

    fun setQuotes(quotes: List<Quote>) {
        this.quotes = quotes
    }
}