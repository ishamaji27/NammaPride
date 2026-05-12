package com.example.toys

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.toys.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Verify
        binding.btnVerify.setOnClickListener {
            startActivity(Intent(this, VerifyActivity::class.java))
        }

        // How It's Made
        binding.btnHow.setOnClickListener {
            startActivity(Intent(this, HowActivity::class.java))
        }

        // Makers
        binding.btnMaker.setOnClickListener {
            startActivity(Intent(this, MakersActivity::class.java))
        }

        // Catalog
        binding.btnCatalog.setOnClickListener {
            startActivity(Intent(this, CatalogActivity::class.java))
        }
    }
}