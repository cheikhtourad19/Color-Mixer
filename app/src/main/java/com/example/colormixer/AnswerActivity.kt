package com.example.colormixer

import android.content.Intent
import android.os.Bundle

import androidx.appcompat.app.AppCompatActivity

import com.example.colormixer.databinding.ActivityAnswerBinding
import com.example.colormixer.databinding.ActivityQuestionBinding
import com.google.android.material.snackbar.Snackbar


class AnswerActivity : AppCompatActivity() {

    lateinit var binding : ActivityAnswerBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityAnswerBinding.inflate(layoutInflater)
        setContentView(binding.root)
        val intent: Intent = getIntent()
        val color1 = intent.getStringExtra("color1")
        val color2 = intent.getStringExtra("color2")
        val correctAnswer = correctAnswer(color1!!,color2!!)
        binding.txtChoosed.text = "You choosed $color1 AND $color2"
        binding.btnSubmit.setOnClickListener {
            treatAnswer(correctAnswer)
        }

    }


    fun treatAnswer(correctAnswer:String){
        val selectedColorRb = binding.radioGroup.checkedRadioButtonId
        var color =""
        if(selectedColorRb == -1) {
            Snackbar.make(binding.root,"choose an answer", Snackbar.LENGTH_SHORT).show()
            return
        }
        when(selectedColorRb) {
            R.id.rbPurple -> color="PURPLE"
            R.id.rbGreen -> color="GREEN"
            R.id.rbOrange->color="ORANGE"

        }
        val intent1 = android.content.Intent(this, ResultActivity::class.java)

        if (correctAnswer==color){
            intent1.putExtra("Answer",true)
        }else{
            intent1.putExtra("Answer",false)
        }
        intent1.putExtra("name",intent.getStringExtra("name"))
        startActivity(intent1)

    }

    fun correctAnswer(color1:String,color2:String) : String{
        if(color1 == "Blue" && color2 == "Red" || color1 == "Red" && color2 == "Blue"){
            return "PURPLE"
        }
        else if (color1 == "Blue" && color2 == "Yellow" || color1 == "Yellow" && color2 == "Blue"){
            return "GREEN"
        }
        else if (color1 == "Red" && color2 == "Yellow" || color1 == "Yellow" && color2 == "Red"){
            return "ORANGE"
        }
        return ""
    }
}