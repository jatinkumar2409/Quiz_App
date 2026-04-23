package com.example.offlinequiz.data.model

import kotlinx.serialization.Serializable

@Serializable
data class Quiz(
    val quiz: List<QuizQuestion>
)