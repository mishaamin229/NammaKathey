package com.example.nammakathey.data.repository

import android.content.Context
import com.example.nammakathey.data.model.Hero
import com.example.nammakathey.utils.loadJSONFromAsset
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

class HeroRepository {

    fun getHeroes(
        context: Context
    ): List<Hero> {

        val json = loadJSONFromAsset(
            context,
            "heroes.json"
        )

        val type = object : TypeToken<List<Hero>>() {}.type

        return Gson().fromJson(json, type)
    }
}