package com.example.quiz.uis


import android.content.Intent
import android.graphics.Color
import android.graphics.Typeface
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.ImageView
import android.widget.ProgressBar
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.graphics.toColorInt
import com.example.quiz.R
import com.example.quiz.model.Question
import com.example.quiz.utils.Constants

class QuestionActivity : AppCompatActivity(), View.OnClickListener {
    private lateinit var progressBar: ProgressBar
    private lateinit var textViewProgress: TextView
    private lateinit var textViewQuestion: TextView
    private lateinit var flagImage: ImageView
    private lateinit var textViewOptionOne: TextView
    private lateinit var textViewOptionTwo: TextView
    private lateinit var textViewOptionThree: TextView
    private lateinit var textViewOptionFour: TextView
    private var selectOptionPosition = 0
    private lateinit var checkButton: Button
    private var questionCounter = 0
    private lateinit var questionsList: MutableList<Question>
    private lateinit var currentQuestion: Question
    private lateinit var name:String
    private var answered = false
    private var score = 0
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_question)

        progressBar = findViewById(R.id.progress_bar)
        textViewProgress = findViewById(R.id.text_view_progress)
        textViewQuestion = findViewById(R.id.question_text_view)
        flagImage = findViewById(R.id.image_flag)
        textViewOptionOne = findViewById(R.id.text_view_option_one)
        textViewOptionTwo = findViewById(R.id.text_view_option_two)
        textViewOptionThree = findViewById(R.id.text_view_option_third)
        textViewOptionFour = findViewById(R.id.text_view_option_four)
        checkButton = findViewById(R.id.button_check)
        checkButton.setOnClickListener(this)

        questionsList = Constants.getQuestions()
        textViewOptionOne.setOnClickListener(this)
        textViewOptionTwo.setOnClickListener(this)
        textViewOptionThree.setOnClickListener(this)
        textViewOptionFour.setOnClickListener(this)

        showNextQuestion()
        if(intent.hasExtra(Constants.USER_NAME)){
            name = intent.getStringExtra(Constants.USER_NAME).toString()
        }

    }

    private fun showNextQuestion() {
        if (questionCounter < questionsList.size) {

            currentQuestion = questionsList[questionCounter]

            resetOption()
            val question = questionsList[questionCounter]
            flagImage.setImageResource(question.image)
            progressBar.progress = questionCounter
            textViewProgress.text = "${questionCounter + 1}/${progressBar.max}"
            textViewQuestion.text = question.question
            textViewOptionOne.text = question.optionOne
            textViewOptionTwo.text = question.optionTwo
            textViewOptionThree.text = question.optionThree
            textViewOptionFour.text = question.optionFour
            questionCounter++
            answered = false
            checkButton.text = getString(R.string.check)
        } else {
            checkButton.text = getString(R.string.finish)
            Intent(this, ResultActivity::class.java).also {
                it.putExtra(Constants.USER_NAME,name)
                it.putExtra(Constants.SCORE,score)
                it.putExtra(Constants.TOTAL_QUESTIONS,questionsList.size)
                startActivity(it) }


        }

    }

    private fun resetOption() {
        val options = mutableListOf<TextView>()
        options.add(textViewOptionOne)
        options.add(textViewOptionTwo)
        options.add(textViewOptionThree)
        options.add(textViewOptionFour)
        for (option in options) {
            option.setTextColor("#7A8089".toColorInt())
            option.typeface = Typeface.DEFAULT
            option.background = ContextCompat.getDrawable(
                this, R.drawable.default_option_border_bg
            )
        }
    }

    override fun onClick(view: View?) {
        when (view?.id) {
            R.id.text_view_option_one -> {
                selectedOption(textViewOptionOne, 1)
            }

            R.id.text_view_option_two -> {
                selectedOption(textViewOptionTwo, 2)
            }

            R.id.text_view_option_third -> {
                selectedOption(textViewOptionThree, 3)
            }

            R.id.text_view_option_four -> {
                selectedOption(textViewOptionFour, 4)
            }

            R.id.button_check -> {

                if (selectOptionPosition == 0) {
                    Toast.makeText(this, "Please select an option", Toast.LENGTH_SHORT).show()
                    return
                } else if (!answered) {
                    checkAnswer()
                } else {
                    showNextQuestion()
                    selectOptionPosition = 0

                }


            }
        }
    }

    private fun selectedOption(textView: TextView, selectedOptionNum: Int) {
        resetOption()
        selectOptionPosition = selectedOptionNum
        textView.setTextColor("#363A43".toColorInt())
        textView.setTypeface(textView.typeface, Typeface.BOLD)
        textView.background = ContextCompat.getDrawable(
            this, R.drawable.select_option_border_bg
        )
    }

    private fun checkAnswer() {
        answered = true


        if (selectOptionPosition == currentQuestion.correctAnswer) {
            score++
            when (selectOptionPosition) {
                1 -> {
                    textViewOptionOne.background = ContextCompat.getDrawable(
                        this, R.drawable.correct_option_border_bg
                    )

                }

                2 -> {
                    textViewOptionTwo.background = ContextCompat.getDrawable(
                        this, R.drawable.correct_option_border_bg
                    )

                }

                3 -> {
                    textViewOptionThree.background = ContextCompat.getDrawable(
                        this, R.drawable.correct_option_border_bg
                    )

                }

                4 -> {
                    textViewOptionFour.background = ContextCompat.getDrawable(
                        this, R.drawable.correct_option_border_bg
                    )

                }
            }
        } else {
            when (selectOptionPosition) {
                1 -> {
                    textViewOptionOne.background = ContextCompat.getDrawable(
                        this, R.drawable.wrong_option_border_bg
                    )

                }

                2 -> {
                    textViewOptionTwo.background = ContextCompat.getDrawable(
                        this, R.drawable.wrong_option_border_bg
                    )

                }

                3 -> {
                    textViewOptionThree.background = ContextCompat.getDrawable(
                        this, R.drawable.wrong_option_border_bg
                    )

                }

                4 -> {
                    textViewOptionFour.background = ContextCompat.getDrawable(
                        this, R.drawable.wrong_option_border_bg
                    )

                }

            }
        }
        if (questionCounter == questionsList.size) {
            checkButton.text = getString(R.string.finish)


        } else {
            checkButton.text = getString(R.string.next)
        }
        showSolution()
    }

    private fun showSolution() {
        selectOptionPosition = currentQuestion.correctAnswer
        when (selectOptionPosition) {
            1 -> {
                textViewOptionOne.background = ContextCompat.getDrawable(
                    this, R.drawable.correct_option_border_bg
                )

            }

            2 -> {
                textViewOptionTwo.background = ContextCompat.getDrawable(
                    this, R.drawable.correct_option_border_bg
                )

            }

            3 -> {
                textViewOptionThree.background = ContextCompat.getDrawable(
                    this, R.drawable.correct_option_border_bg
                )

            }

            4 -> {
                textViewOptionFour.background = ContextCompat.getDrawable(
                    this, R.drawable.correct_option_border_bg
                )

            }
        }
    }
}






