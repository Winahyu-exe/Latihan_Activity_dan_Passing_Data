package com.example.latihanactivitydanpassingdata

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.latihanactivitydanpassingdata.databinding.ActivitySecondBinding

class SecondActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySecondBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivitySecondBinding.inflate(layoutInflater)

        setContentView(binding.root)


        val nama = intent.getStringExtra("NAMA")
        binding.txtMessage.text = "Halo $nama !!"

        binding.btnBack.setOnClickListener {
            finish()
        }

    }
}