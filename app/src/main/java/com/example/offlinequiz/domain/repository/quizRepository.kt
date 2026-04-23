package com.example.offlinequiz.domain.repository

import android.content.Context
import com.example.offlinequiz.data.model.QuizQuestion

interface QuizRepository {
    fun loadQuiz(): List<QuizQuestion>
}

