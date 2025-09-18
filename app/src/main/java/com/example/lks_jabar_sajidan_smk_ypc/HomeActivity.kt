package com.example.lks_jabar_sajidan_smk_ypc

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.fragment.app.Fragment
import com.google.android.material.bottomnavigation.BottomNavigationView

class HomeActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_home)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        if (savedInstanceState == null)
        {
            replaceFragment(MenuFragment())
        }
        val btmNav = findViewById<BottomNavigationView>(R.id.btmNav)
        btmNav.setOnItemSelectedListener {
            item->
            when(item.itemId) {
                R.id.beranda -> {
                    replaceFragment(MenuFragment())
                    true
                }
                R.id.akun ->{
                    replaceFragment(AkunFragment())
                    true
                }
                else ->false
            }
        }
    }
    fun replaceFragment(fragment: Fragment){
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, fragment)
            .commit()
    }
}