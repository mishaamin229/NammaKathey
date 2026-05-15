package com.example.nammakathey.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.nammakathey.data.model.QuizQuestion

@Composable
fun QuizScreen(

    questions: List<QuizQuestion>,

    onQuizFinished: (Int) -> Unit
) {

    var currentQuestionIndex by remember {
        mutableStateOf(0)
    }

    var score by remember {
        mutableStateOf(0)
    }

    val currentQuestion = questions[currentQuestionIndex]

    Column(
        modifier = Modifier.padding(16.dp)
    ) {

        Text(
            text = currentQuestion.question,

            style = MaterialTheme.typography.headlineSmall
        )

        Spacer(modifier = Modifier.height(20.dp))

        currentQuestion.options.forEach { option ->

            Button(
                onClick = {

                    if (option == currentQuestion.correctAnswer) {
                        score++
                    }

                    if (currentQuestionIndex < questions.size - 1) {

                        currentQuestionIndex++

                    } else {

                        onQuizFinished(score)
                    }
                },

                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp)
            ) {

                Text(option)
            }
        }
    }
}