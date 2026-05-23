package com.example.quotesapp.view

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import com.example.quotesapp.R

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_quotes)
        findViewById<Button>(R.id.btnLogin).setOnClickListener {
            val quotesIntent = Intent(this, ListActivity::class.java)
            startActivity(quotesIntent)
            findViewById<EditText>(R.id.etEmail).text.clear()
            findViewById<EditText>(R.id.etPassword).text.clear()
        }
    }
}