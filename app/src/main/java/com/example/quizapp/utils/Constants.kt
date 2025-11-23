package com.example.quizapp.utils

import com.example.quizapp.R
import com.example.quizapp.model.Question

object Constants {

    const val USER_NAME = "user_name"
    const val TOTAL_QUESTIONS = "total_questions"
    const val SCORE = "correct_answers"

    fun getQuestions(): MutableList<Question> {
        val questions = mutableListOf<Question>()

        val quest1 = Question(
            1,
            "What country does this flag belong to?",
            R.drawable.brazil,
            "India", "Iran", "Italy", "Brazil",
            4
        )
        questions.add(quest1)

        val quest2 = Question(
            2,
            "What country does this flag belong to?",
            R.drawable.china,
            "Norway", "Chile", "China", "Thailand",
            3
        )
        questions.add(quest2)

        val quest3 = Question(
            3,
            "What country does this flag belong to?",
            R.drawable.india,
            "Ghana", "India", "Japan", "Portugal",
            2
        )
        questions.add(quest3)

        val quest4 = Question(
            4,
            "What country does this flag belong to?",
            R.drawable.iran,
            "Iran", "Canada", "Morocco", "New Zealand",
            1
        )
        questions.add(quest4)

        val quest5 = Question(
            5,
            "What country does this flag belong to?",
            R.drawable.north_korea,
            "Italy", "South Korea", "Peru", "North Korea",
            4
        )
        questions.add(quest5)

        val quest6 = Question(
            6,
            "What country does this flag belong to?",
            R.drawable.palestine,
            "India", "Sweden", "Palestine", "Argentina",
            3
        )
        questions.add(quest6)

        val quest7 = Question(
            7,
            "What country does this flag belong to?",
            R.drawable.russia,
            "Kenya", "Russia", "France", "Vietnam",
            2
        )
        questions.add(quest7)

        val quest8 = Question(
            8,
            "What country does this flag belong to?",
            R.drawable.saudi_arabia,
            "Saudi Arabia", "Australia", "Egypt", "Mexico",
            1
        )
        questions.add(quest8)

        val quest9 = Question(
            9,
            "What country does this flag belong to?",
            R.drawable.south_africa,
            "Germany", "Indonesia", "Colombia", "South Africa",
            4
        )
        questions.add(quest9)

        val quest10 = Question(
            10,
            "What country does this flag belong to?",
            R.drawable.uae,
            "Brazil", "Poland", "UAE", "Philippines",
            3
        )
        questions.add(quest10)

        return questions
    }
}