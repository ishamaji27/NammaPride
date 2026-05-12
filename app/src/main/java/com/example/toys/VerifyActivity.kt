package com.example.toys

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.toys.databinding.ActivityVerifyBinding

class VerifyActivity : AppCompatActivity() {

    private lateinit var binding: ActivityVerifyBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // ViewBinding setup
        binding = ActivityVerifyBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // 🔙 Toolbar setup (back button)
        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        // 🔍 Verify button click
        binding.btnCheck.setOnClickListener {

            val id = binding.etId.text.toString().trim()

            val result = when (id) {
                "101000" -> "✅ Artisan: Ramesh\nToy: Wooden Horse"
                "102000" -> "✅ Artisan: Sita\nToy: Lac Doll"
                "103000" -> "✅ Artisan: Kumar\nToy: Puzzle Toy"
                "104000" -> "✅ Artisan: Ravi\nToy: Rattle Toy"
                "105000" -> "✅ Artisan: Lakshmi\nToy: Spinning Top"
                else -> "❌ Invalid Toy ID"
            }

            binding.tvResult.text = result
        }
    }

    // 🔙 Back button action
    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}