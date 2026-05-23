package com.example.quotesapp.view

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.quotesapp.R
import com.example.quotesapp.viewmodel.QuotesViewModel
import com.google.android.material.appbar.MaterialToolbar

class ListActivity : AppCompatActivity() {

    private lateinit var quotesViewModel: QuotesViewModel

    private lateinit var adapter: QuotesAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_list)

        val recyclerView = findViewById<RecyclerView>(R.id.recyclerview)

        adapter = QuotesAdapter(emptyList())
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = adapter

        quotesViewModel = ViewModelProvider(this).get(QuotesViewModel::class.java)

        quotesViewModel.getQuotes()

        quotesViewModel.quotes.observe(this){quotes ->
            adapter.setQuotes(quotes)
            adapter.notifyDataSetChanged()
        }

        findViewById<MaterialToolbar>(R.id.toolbar).setNavigationOnClickListener {
            finish()
        }

    }
}