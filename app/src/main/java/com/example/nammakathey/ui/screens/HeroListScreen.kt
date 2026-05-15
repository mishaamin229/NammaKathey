package com.example.nammakathey.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.nammakathey.data.model.Hero

@Composable
fun HeroListScreen(
    heroes: List<Hero>,
    onHeroClick: (Hero) -> Unit,
    onBackClick: () -> Unit
) {

    Column {

        Button(
            onClick = {
                onBackClick()
            },
            modifier = Modifier.padding(8.dp)
        ) {

            Text("← Back")
        }

        LazyColumn {

            items(heroes) { hero ->

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(8.dp)
                        .clickable {

                            onHeroClick(hero)
                        }
                ) {

                    Text(
                        text = hero.name,
                        modifier = Modifier.padding(20.dp)
                    )
                }
            }
        }
    }
}