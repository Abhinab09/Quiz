package com.example.quiz.utils

import com.example.quiz.R
import com.example.quiz.model.Question
object Constants {
    const val USER_NAME: String = "user_name"
    const val TOTAL_QUESTIONS: String = "total_questions"
    const val SCORE: String = "correct_answers"
    fun getQuestions(): MutableList<Question>{
        val questions = mutableListOf<Question>()

        val quest1 = Question(
            1,"What country does this flag belong to?",
            R.drawable.argentina,"Argentina","Portugal","Turkey",
            "Armenia",1

        )
        questions.add(quest1)

        val quest2 = Question(
            2,"What country does this flag belong to?",
            R.drawable.brazil,"Argentina","Uganda","Brazil",
            "Armenia",3

        )
        questions.add(quest2)

        val quest3 = Question(
            3,"What country does this flag belong to?",
            R.drawable.france,"Slovenia","Canada","Turkey",
            "France",4)

        questions.add(quest3)

        val quest4 = Question(
            4,"What country does this flag belong to?",
            R.drawable.germany,"Germany","India","Turkey",
            "Armenia",1)

        questions.add(quest4)

        val quest5 = Question(
            5,"What country does this flag belong to?",
            R.drawable.italy,"Norway","China","UAE",
            "Italy",4)

        questions.add(quest5)

        val quest6 = Question(
            6,"What country does this flag belong to?",
            R.drawable.india,"Pakistan","India","UAE",
            "Taiwan",2

        )
        questions.add(quest6)

        val quest7 = Question(
            7,"What country does this flag belong to?",
            R.drawable.spain,"Japan","South Korea","Maldives",
            "Spain",4
        )

        questions.add(quest7)

        val quest8 = Question(
            8,"What country does this flag belong to?",
            R.drawable.finland,"Sweden","Finland","Turkey",
            "Armenia",2
        )
        questions.add(quest8)

        val quest9 = Question(
            9,"What country does this flag belong to?",
            R.drawable.nigeria,"Nigeria","Finland","Saudi Arabia",
            "New Zealand",1
        )

        questions.add(quest9)

        val quest10 = Question(
            10,"What country does this flag belong to?",
            R.drawable.romania,"Sweden","Finland","Morocco",
            "Romania",4
        )

        questions.add(quest10)
        return questions


    }
}