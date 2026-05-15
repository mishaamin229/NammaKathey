package com.example.nammakathey.ui.screens

import android.content.Intent
import android.net.Uri
import android.speech.tts.TextToSpeech
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.nammakathey.data.model.Hero

@Composable
fun StoryScreen(
    hero: Hero,
    onBackClick: () -> Unit,
    onStartQuiz: () -> Unit
) {

    var isEnglish by remember {
        mutableStateOf(true)
    }

    val context = LocalContext.current

    val imageResId = remember(hero.image) {

        context.resources.getIdentifier(
            hero.image,
            "drawable",
            context.packageName
        )
    }

    val textToSpeech = remember {

        TextToSpeech(context) {

        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),

        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Button(
            onClick = {
                onBackClick()
            }
        ) {

            Text("← Back")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Card(
            modifier = Modifier.fillMaxWidth()
        ) {

            Image(
                painter = painterResource(id = imageResId),

                contentDescription = hero.name,

                modifier = Modifier
                    .fillMaxWidth()
                    .height(300.dp),

                contentScale = ContentScale.Crop
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = hero.name,
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {
                isEnglish = !isEnglish
            }
        ) {

            Text(
                text = if (isEnglish)
                    "ಕನ್ನಡ"
                else
                    "English"
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {

                val storyText = if (isEnglish)
                    hero.storyEnglish
                else
                    hero.storyKannada

                textToSpeech.speak(
                    storyText,
                    TextToSpeech.QUEUE_FLUSH,
                    null,
                    null
                )
            }
        ) {

            Text("🔊 Listen Story")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {
                onStartQuiz()
            }
        ) {

            Text("Start Quiz")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {

                val gmmIntentUri = Uri.parse(
                    "geo:0,0?q=${hero.mapQuery}"
                )

                val mapIntent = Intent(
                    Intent.ACTION_VIEW,
                    gmmIntentUri
                )

                mapIntent.setPackage("com.google.android.apps.maps")

                context.startActivity(mapIntent)
            }
        ) {

            Text("📍 View Statue Location")
        }

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = if (isEnglish)
                hero.storyEnglish
            else
                hero.storyKannada,

            style = MaterialTheme.typography.bodyLarge
        )
    }
}