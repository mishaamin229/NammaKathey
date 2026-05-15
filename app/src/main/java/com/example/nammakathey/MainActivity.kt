package com.example.nammakathey

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.*
import androidx.compose.ui.platform.LocalContext
import com.example.nammakathey.data.model.Hero
import com.example.nammakathey.data.repository.HeroRepository
import com.example.nammakathey.ui.screens.*
import com.example.nammakathey.data.model.QuizQuestion

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {

            val context = LocalContext.current
            val repository = remember { HeroRepository() }

            val heroes = remember {
                repository.getHeroes(context)
            }

            // STATES
            var selectedDistrict by remember { mutableStateOf<String?>(null) }
            var selectedHero by remember { mutableStateOf<Hero?>(null) }
            var showQuiz by remember { mutableStateOf(false) }
            var quizScore by remember { mutableStateOf(0) }
            var showBadges by remember { mutableStateOf(false) }

            // SAMPLE QUIZ
            val quizQuestions = listOf(
                QuizQuestion(
                    question = "Who was Kittur Rani Chennamma?",
                    options = listOf("Queen", "Scientist", "Doctor", "Teacher"),
                    correctAnswer = "Queen"
                ),
                QuizQuestion(
                    question = "Sangolli Rayanna fought against?",
                    options = listOf("British", "Mughals", "Portuguese", "Dutch"),
                    correctAnswer = "British"
                )
            )

            when {

                // 🏅 BADGE SCREEN
                showBadges -> {
                    BadgeScreen()
                }

                // 🎮 QUIZ SCREEN
                showQuiz -> {
                    QuizScreen(
                        questions = quizQuestions,
                        onQuizFinished = { score ->
                            quizScore = score
                            showQuiz = false
                        }
                    )
                }

                // 🎉 RESULT SCREEN (FIXED DONE BUTTON)
                quizScore > 0 -> {
                    ResultScreen(
                        score = quizScore,
                        heroName = selectedHero?.name ?: "Unknown",
                        district = selectedHero?.district ?: "Unknown",
                        onDoneClick = {

                            // RESET EVERYTHING AFTER QUIZ
                            quizScore = 0
                            selectedHero = null
                            showQuiz = false
                        }
                    )
                }

                // 📖 STORY SCREEN
                selectedHero != null -> {
                    StoryScreen(
                        hero = selectedHero!!,
                        onBackClick = {
                            selectedHero = null
                        },
                        onStartQuiz = {
                            showQuiz = true
                        }
                    )
                }

                // 🧑‍🏫 HERO LIST SCREEN
                selectedDistrict != null -> {

                    val filteredHeroes = heroes.filter {
                        it.district == selectedDistrict
                    }

                    HeroListScreen(
                        heroes = filteredHeroes,
                        onHeroClick = {
                            selectedHero = it
                        },
                        onBackClick = {
                            selectedDistrict = null
                        }
                    )
                }

                // 🏠 HOME SCREEN
                else -> {

                    val districts = heroes.map {
                        it.district
                    }.distinct()

                    HomeScreen(
                        districts = districts,
                        onDistrictClick = {
                            selectedDistrict = it
                        }
                    )
                }
            }
        }
    }
}