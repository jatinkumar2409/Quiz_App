package com.example.offlinequiz.ui.screens

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.focusModifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.offlinequiz.data.model.QuizQuestion
import com.example.offlinequiz.ui.theme.Purple40

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun QuizScreen(viewModel: QuizViewModel) {
    val score by viewModel.score.collectAsStateWithLifecycle()
    val questions = viewModel.getQuizQuestions()
    val userSelections by viewModel.userSelections.collectAsStateWithLifecycle()
    var currentQuestionIndex by remember { mutableStateOf(0) }
    val backgroundColors = viewModel.backgroundColors
    val currentProgress by remember(score){
        derivedStateOf {
            score/(questions.size * 10f)
        }
    }

    Scaffold(
        modifier = Modifier.fillMaxSize() , topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Quiz App"
                    )
                }
            )
        }
    ) { ip ->
        if (currentQuestionIndex == questions.size) {
            ResultDialog(
                userSelections = userSelections , score = score
            )
        }
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(ip)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth() , horizontalArrangement = Arrangement.SpaceBetween , verticalAlignment = Alignment.CenterVertically
            ) {
                LinearProgressIndicator(
                    progress = { currentProgress },
                    modifier = Modifier.weight(1f).height(12.dp).padding(horizontal = 6.dp)
                )
                Text(text = score.toString(), modifier = Modifier.padding(horizontal = 6.dp))
            }
             QuizQuestionItem(
                 backgroundColors = backgroundColors,
                 question = if(currentQuestionIndex < questions.size) questions[currentQuestionIndex] else return@Scaffold, onCorrect = {
                     viewModel.updateScore(score + 10)
                 }  , changeColor = {i , color ->
                     viewModel.updateColor(i , color)
                 } , resetColors = {
                     viewModel.resetColors()
                 }, onClick = {
                         viewModel.addUserSelections(it)
                 }
             ){
                 currentQuestionIndex++

             }
        }
       if (currentQuestionIndex == questions.size) {
           ResultDialog(
               userSelections = userSelections , score = score
           )
       }
    }
}
@Composable
fun QuizQuestionItem(
    question: QuizQuestion = QuizQuestion(
        answer = "cat",
        id = 1,
        options = listOf("cat", "dog", "mice", "rabbit"),
        question = "Animal name ?" ,
        answerIndex = 1
    ) , backgroundColors : List<Color>,
        changeColor : (i : Int , color : Color) -> Unit = { _ , _ ->} ,
        resetColors : () -> Unit ,
    onCorrect: () -> Unit = {} , onClick : (selection : UserSelection) -> Unit = {} , onNext : () -> Unit = {}
) {
    var selectedOption by remember { mutableStateOf<String?>(null) }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        Text(
            text = question.question,
            style = MaterialTheme.typography.titleMedium
        )

        Spacer(modifier = Modifier.height(16.dp))
LazyColumn(modifier = Modifier.fillMaxWidth()) {
    itemsIndexed(items = question.options) {  i , option ->

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 6.dp)
                .clip(CircleShape)
                .background(backgroundColors[i], shape = MaterialTheme.shapes.medium)
                .border(width = 1.dp , color = Purple40 , shape = CircleShape)
                .clickable(
                    enabled = selectedOption == null
                ) {
                    changeColor(i, if (i == question.answerIndex) Color.Green else Color.Red)
                    changeColor(question.answerIndex, Color.Green)

                    selectedOption = option
                    if (option == question.answer) {
                        onCorrect()
                    }
                    onClick(
                        UserSelection(
                            answer = selectedOption!!,
                            isCorrect = selectedOption == question.answer
                        )
                    )
                }
                .padding(16.dp)
        ) {
            Text(text = option)
        }
    }
    item {
        Row(
            modifier = Modifier.fillMaxWidth()
        ) {
            Button(
                onClick =  {
                    selectedOption = null
                    resetColors()
                    onNext()
                }
            ) {
                Text(
                    text = "Next"
                )
            }
        }
    }
}
    }
}


@Composable
fun ResultDialog(userSelections : List<UserSelection> , score : Int , onDismiss : () -> Unit = {}) {
    Dialog(onDismissRequest = onDismiss) {
        Box(
            modifier = Modifier.fillMaxWidth()
        ){
            Card(
                modifier = Modifier.fillMaxWidth()
            ) {
                LazyColumn(
                    modifier = Modifier.fillMaxWidth()
                ){
                    item {
                        Spacer(modifier = Modifier.height(8.dp))
                    }
                    item {
                        Row(
                            modifier = Modifier.fillMaxWidth()  , verticalAlignment = Alignment.CenterVertically , horizontalArrangement = Arrangement.Center
                        ) {
                            Text(text = "Results")
                        }
                    }
                    items(items = userSelections){ selection ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(4.dp)
                        ){
                            Spacer(modifier = Modifier.width(8.dp))
                            Box(
                                modifier = Modifier
                                    .size(20.dp)
                                    .clip(CircleShape)
                                    .background(
                                        color = if (selection.isCorrect) Color.Green else Color.Red
                                    )
                            )
                            Spacer(modifier = Modifier.width(10.dp))
                            Text(
                                text = selection.answer
                            )
                        }
                    }
                    item {
                        Row(
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = "Score : $score"
                            )
                        }
                    }
                    item {
                        Spacer(modifier = Modifier.height(8.dp))
                    }
                }
            }
        }
    }
}