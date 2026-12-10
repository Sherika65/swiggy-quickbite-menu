package com.example.swiggyquickbitemenu

import android.os.Bundle
import android.util.Log
import com.example.swiggyquickbitemenu.data.MenuRepository
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.swiggyquickbitemenu.screens.HomeFragment

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        supportFragmentManager.beginTransaction()
            .replace(R.id.main, HomeFragment())
            .commit()
        val menuJson = MenuRepository(this).loadMenuJson()

        Log.d("MENU_TEST", "JSON loaded: ${menuJson.contains("Biryani Junction")}")
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}