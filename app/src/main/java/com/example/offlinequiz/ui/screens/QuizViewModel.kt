package com.example.offlinequiz.ui.screens

import androidx.compose.runtime.mutableStateListOf
import androidx.compose.ui.graphics.Color
import androidx.lifecycle.ViewModel
import com.example.offlinequiz.data.model.QuizQuestion
import com.example.offlinequiz.domain.repository.QuizRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class QuizViewModel(private val quizRepository: QuizRepository) : ViewModel() {
    private val score_ = MutableStateFlow(0)
    val score = score_.asStateFlow()

    private val userSelections_ = MutableStateFlow<List<UserSelection>>(emptyList())
    val userSelections = userSelections_.asStateFlow()
     val backgroundColors = mutableStateListOf(
         Color.Transparent , Color.Transparent , Color.Transparent , Color.Transparent
     )

    fun getQuizQuestions(): List<QuizQuestion> {
        return quizRepository.loadQuiz()
    }
    fun updateColor(idx : Int , color : Color){
        backgroundColors[idx] = color
    }
    fun resetColors(){
        backgroundColors.forEachIndexed{ i , _ ->
            backgroundColors[i] = Color.Transparent
        }
    }
    fun updateScore(score : Int){
        score_.value = score
    }
    fun addUserSelections(userSelection : UserSelection){
        userSelections_.value += userSelection
    }
    fun removeUserSelections(userSelection : UserSelection){
        userSelections_.value -= userSelection
    }
}
data class UserSelection(
    val answer : String , val isCorrect : Boolean
)