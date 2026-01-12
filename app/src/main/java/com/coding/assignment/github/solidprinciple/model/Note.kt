package com.coding.assignment.github.solidprinciple.model

data class Note(
    val id: String,
    val title: String,
    val content: String,
    val timestamp: Long = System.currentTimeMillis()
)


