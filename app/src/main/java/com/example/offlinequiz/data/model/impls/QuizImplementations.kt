package com.example.offlinequiz.data.model.impls

import android.content.Context
import com.example.offlinequiz.data.model.Quiz
import com.example.offlinequiz.data.model.QuizQuestion
import com.example.offlinequiz.domain.repository.QuizRepository
import kotlinx.serialization.json.Json

class QuizImplementations(private val context: Context) : QuizRepository {
    override fun loadQuiz(): List<QuizQuestion> {
      val questions = loadJsonFromAssets()
      val quizQuestions = Json.decodeFromString<Quiz>(questions)
      return quizQuestions.quiz

    }
    private fun loadJsonFromAssets(): String {
        return context.assets.open("quiz.json")
            .bufferedReader()
            .use { it.readText() }
    }

}