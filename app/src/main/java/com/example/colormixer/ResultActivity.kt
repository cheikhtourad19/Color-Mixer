package com.example.colormixer

import android.os.Bundle

import androidx.appcompat.app.AppCompatActivity

import com.example.colormixer.databinding.ActivityResultBinding

class ResultActivity : AppCompatActivity() {
    lateinit var binding: ActivityResultBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityResultBinding.inflate(layoutInflater)
        setContentView(binding.root)
        val intent = getIntent()
        val answer = intent.getBooleanExtra("Answer",false)
        val name = intent.getStringExtra("name")
        if (answer){
            binding.txtResult.text=="Your answer is Correct"
            binding.txtName.text="Congratulation $name !"
            binding.rlBackground.setBackgroundColor(getColor(R.color.success))
            binding.imgResult.setImageResource(R.drawable.ic_success)
            binding.btnQuit.setBackgroundColor(getColor(R.color.success))

        }else{
            binding.txtResult.text=="Your answer is not correct"
            binding.txtName.text="Sorry $name !"
            binding.rlBackground.setBackgroundColor(getColor(R.color.error))
            binding.imgResult.setImageResource(R.drawable.ic_failure)
            binding.btnQuit.setBackgroundColor(getColor(R.color.error))

        }

        binding.btnQuit.setOnClickListener {

        }


    }
}