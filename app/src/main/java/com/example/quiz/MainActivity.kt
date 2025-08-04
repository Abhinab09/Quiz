package com.example.quiz

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.ComponentActivity
import com.example.quiz.uis.QuestionActivity
import com.example.quiz.uis.ResultActivity
import com.example.quiz.utils.Constants

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val statButton: Button = findViewById(R.id.startButton)
        val nameEditText: EditText = findViewById(R.id.name)

        statButton.setOnClickListener {
            if(!nameEditText.text.isEmpty()){
                Intent(this@MainActivity, QuestionActivity::class.java).also {
                    it.putExtra(Constants.USER_NAME,nameEditText.text.toString())
                    startActivity(it)
                    finish()
                }
            }
            else{
                Toast.makeText(this@MainActivity,"Please enter your name",Toast.LENGTH_LONG).show()
            }
        }
    }

}




