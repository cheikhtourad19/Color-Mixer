package com.example.colormixer

import android.os.Bundle
import android.widget.EditText
import com.example.colormixer.databinding.ActivityQuestionBinding
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.snackbar.Snackbar


class QuestionActivity : AppCompatActivity() {
    lateinit var binding : ActivityQuestionBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityQuestionBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnMix.setOnClickListener {
            mixColor();
        }

    }

    fun mixColor(){
        val fullName = binding.tfFullName.text.toString()

        if(fullName.isEmpty() || fullName.isBlank()){
            Snackbar.make(binding.root, "Please enter your name", Snackbar.LENGTH_LONG).show()
            return
        }

        val selectedColors = ArrayList<String>()
        if (binding.cbBlue.isChecked){
            selectedColors.add("Blue")
        }
        if (binding.cbRed.isChecked){
            selectedColors.add("Red")
        }
        if (binding.cbYellow.isChecked){
            selectedColors.add("Yellow")
        }

        if (selectedColors.size !=2 ){
            Snackbar.make(binding.root, "Please select 2 colors", Snackbar.LENGTH_LONG).show()
            return
        }

        val color1 =selectedColors[0]
        val color2 =selectedColors[1]


        val intent = android.content.Intent(this, AnswerActivity::class.java)

        intent.putExtra("color1", color1)
        intent.putExtra("color2", color2)
        intent.putExtra("name",fullName)
        startActivity(intent)

    }
}