package com.example.nammakathey.data.repository

import com.example.nammakathey.data.model.Badge

object BadgeRepository {

    private val badges = mutableListOf<Badge>()

    fun addBadge(badge: Badge) {
        if (!badges.contains(badge)) {
            badges.add(badge)
        }
    }

    fun getBadges(): List<Badge> {
        return badges
    }
}