package com.example.daftarmahasiswa

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.daftarmahasiswa.navigation.AppNavigation

/**
 * MainActivity - Entry point aplikasi.
 *
 * Perhatikan betapa sederhananya file ini!
 * Semua logika navigasi ada di AppNavigation.
 * Semua UI ada di masing-masing Screen.
 * MainActivity hanya menghubungkan semuanya.
 */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            // Logika tema dipindah ke AppNavigation untuk mendukung Dark Mode toggle
            AppNavigation()
        }
    }
}
