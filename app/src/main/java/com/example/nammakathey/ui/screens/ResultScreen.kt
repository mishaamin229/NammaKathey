package com.example.nammakathey.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.nammakathey.data.model.Badge
import com.example.nammakathey.data.repository.BadgeRepository

@Composable
fun ResultScreen(
    score: Int,
    heroName: String,
    district: String,
    onDoneClick: () -> Unit
) {

    // Save badge once
    BadgeRepository.addBadge(
        Badge(heroName, district)
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text("🎉 Quiz Completed!")
        Spacer(modifier = Modifier.height(10.dp))
        Text("Score: $score")
        Spacer(modifier = Modifier.height(10.dp))
        Text("🏅 Badge Earned!")

        Spacer(modifier = Modifier.height(20.dp))

        Button(onClick = {
            onDoneClick()
        }) {
            Text("Done")
        }
    }
}