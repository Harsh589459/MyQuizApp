package com.example.quizapp.data

data class Question(
    val id:Int,
    val questionText: String,
    val options: List<String>,
    val correctAnswerIndex: Int,
    val category: String,
    val difficulty: String
)