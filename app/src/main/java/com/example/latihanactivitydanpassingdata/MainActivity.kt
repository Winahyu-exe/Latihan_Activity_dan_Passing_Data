package com.example.latihanactivitydanpassingdata

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.latihanactivitydanpassingdata.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)


        binding.myButton.setOnClickListener{
            val intent = Intent(this, SecondActivity::class.java)
            intent.putExtra("NAMA","Winahyu Pandu Rizki")
            startActivity(intent)
        }

    }
}