package com.example.myapplication_david

import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.myapplication_david.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private var number = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // 1. Logika untuk Window Insets (Edge-to-Edge)
        // Dibiarkan terpisah untuk menangani padding secara dinamis
        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets -> // Menggunakan binding.root lebih aman
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        } // Listener ditutup dengan benar di sini

        // 2. Logika Inisialisasi UI dan Click Listener
        // Ditempatkan langsung di onCreate agar hanya dijalankan SEKALI.
        with(binding) {
            txtNumber.text = number.toString()

            btnCount.setOnClickListener {
                number++
                txtNumber.text = number.toString()
            }

            btnToast.setOnClickListener {
                Toast.makeText(this@MainActivity, "Count $number", Toast.LENGTH_SHORT).show()
            }
        }

        // 3. Logika Logging
        // Tetap berada di akhir onCreate
        Log.d("CLOG", "onCreate: log debug")
        Log.e("CLOG", "onCreate: log error")
        Log.i("CLOG", "onCreate: log info")
        Log.w("CLOG", "onCreate: log warning")
    }
}