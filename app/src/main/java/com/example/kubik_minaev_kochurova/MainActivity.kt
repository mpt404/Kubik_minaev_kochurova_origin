package com.example.kubik_minaev_kochurova

import android.app.Activity
import android.os.Bundle
import com.example.kubik_minaev_kochurova.databinding.ActivityMainBinding
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    private val diceImageArray=intArrayOf(
        R.drawable.img1,
        R.drawable.img2,
        R.drawable.img3,
        R.drawable.img4,
        R.drawable.img5,
        R.drawable.img6
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding=ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        binding.imageView.setImageResource(diceImageArray[0])
        binding.button.setOnClickListener{
            val randomIndex=(0 until diceImageArray.size).random()
            binding.imageView.setImageResource(diceImageArray[randomIndex])
        }

        }
    }
