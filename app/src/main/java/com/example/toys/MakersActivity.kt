package com.example.toys

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MakersActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_makers)

        // 🔙 Toolbar setup (Back button)
        val toolbar = findViewById<Toolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        // 📜 RecyclerView setup
        val recyclerView = findViewById<RecyclerView>(R.id.recyclerView)
        recyclerView.layoutManager = LinearLayoutManager(this)

        val list = listOf(
            Maker("Ramesh", "101000"),
            Maker("Sita", "102000"),
            Maker("Kumar", "103000"),
            Maker("Ravi", "104000"),
            Maker("Lakshmi", "105000")
        )

        recyclerView.adapter = MakerAdapter(list)
    }

    // 🔙 Handle back button click
    override fun onSupportNavigateUp(): Boolean {
        finish()   // goes back to dashboard
        return true
    }
}