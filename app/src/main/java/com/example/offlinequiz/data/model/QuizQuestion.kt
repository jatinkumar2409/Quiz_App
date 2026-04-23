package com.example.offlinequiz.data.model

import kotlinx.serialization.Serializable

@Serializable
data class QuizQuestion(
    val answer: String,
    val answerIndex: Int,
    val id: Int,
    val options: List<String>,
    val question: String
)