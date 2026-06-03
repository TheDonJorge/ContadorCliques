package com.example.contadorcliques

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.contadorcliques.databinding.ActivityMainBinding
import kotlin.properties.Delegates

private  lateinit var binding: ActivityMainBinding

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        var contador = 0
        binding.tvNumero.text = "0"


        binding.btnAdd.setOnClickListener {
            contador += 1
            binding.tvNumero.text = contador.toString()
        }

        binding.btnmMinus.setOnClickListener {
            if (contador > 0) {
                contador -= 1
                binding.tvNumero.text = contador.toString()
            }

        }

        binding.btnZerar.setOnClickListener {
            if (contador != 0) {
                contador = 0
                binding.tvNumero.text = contador.toString()
            }
        }



    }
}


