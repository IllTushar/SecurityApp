package com.example.securityapp

import android.os.Bundle
import android.util.Log
import androidx.appcompat.app.AppCompatActivity
import com.example.securityapp.databinding.ActivityMainBinding
import com.example.securityapp.shared_pref.SecuredPref


class MainActivity : AppCompatActivity() {
    lateinit var binding: ActivityMainBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        if (SecuredPref.getSaveToke().toString().isNotEmpty()) {
            Log.d("MainActivity", SecuredPref.getSaveToke().toString())
        }
        binding.click.setOnClickListener {
            if (binding.value.text!!.isNotEmpty()) {
                SecuredPref.save(binding.value.text.toString())
                binding.textValue.text = SecuredPref.getSaveToke()
            }
        }
    }
}